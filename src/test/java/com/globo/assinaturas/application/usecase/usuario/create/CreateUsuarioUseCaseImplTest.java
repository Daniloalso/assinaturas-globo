package com.globo.assinaturas.application.usecase.usuario.create;


import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.infrastructure.repository.UsuarioRepository;
import com.globo.assinaturas.web.exception.ValidationException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CreateUsuarioUseCaseImplTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private CreateUsuarioUseCaseImpl useCase;

    private CreateUsuarioCommand command;

    @BeforeEach
    void setup() {
        command = new CreateUsuarioCommand(
                "Danilo Sousa",
                "danilo@email.com",
                "senha",
                LocalDate.now()
        );
    }

    @Test
    @DisplayName("Deve criar usuário com sucesso")
    void deveCriarUsuarioComSucesso() {

        Usuario usuarioMock = mock(Usuario.class);

        when(usuarioRepository.existsByEmail(command.email()))
                .thenReturn(false);

        try (MockedStatic<Usuario> mockedStatic = mockStatic(Usuario.class)) {

            mockedStatic.when(() ->
                    Usuario.criar(command.nome(), command.email(), command.senha(), command.dataNascimento())
            ).thenReturn(usuarioMock);

            when(usuarioRepository.save(usuarioMock))
                    .thenReturn(usuarioMock);

            Usuario resultado = useCase.execute(command);

            assertNotNull(resultado);
            assertEquals(usuarioMock, resultado);

            verify(usuarioRepository).existsByEmail(command.email());
            verify(usuarioRepository).save(usuarioMock);
        }
    }

    @Test
    @DisplayName("Deve lançar ValidationException quando e-mail já existir")
    void deveLancarExcecaoQuandoEmailJaExistir() {

        when(usuarioRepository.existsByEmail(command.email()))
                .thenReturn(true);

        assertThrows(ValidationException.class,
                () -> useCase.execute(command));

        verify(usuarioRepository).existsByEmail(command.email());
        verify(usuarioRepository, never()).save(any());
    }

    @Test
    @DisplayName("Não deve salvar usuário quando factory lançar exceção")
    void naoDeveSalvarQuandoFactoryFalhar() {

        when(usuarioRepository.existsByEmail(command.email()))
                .thenReturn(false);

        try (MockedStatic<Usuario> mockedStatic = mockStatic(Usuario.class)) {

            mockedStatic.when(() ->
                    Usuario.criar(command.nome(), command.email(), command.senha(), command.dataNascimento())
            ).thenThrow(new IllegalArgumentException("Email inválido"));

            assertThrows(IllegalArgumentException.class,
                    () -> useCase.execute(command));

            verify(usuarioRepository, never()).save(any());
        }
    }
}
