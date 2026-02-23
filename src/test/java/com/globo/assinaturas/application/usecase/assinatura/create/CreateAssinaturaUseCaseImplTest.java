package com.globo.assinaturas.application.usecase.assinatura.create;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.domain.model.Plano;
import com.globo.assinaturas.domain.model.StatusAssinatura;
import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.infrastructure.repository.PlanoRepository;
import com.globo.assinaturas.infrastructure.repository.UsuarioRepository;
import com.globo.assinaturas.web.exception.NotFoundException;
import com.globo.assinaturas.web.exception.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class CreateAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @Mock
    private PlanoRepository planoRepository;

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private CreateAssinaturaUseCaseImpl useCase;

    private UUID usuarioId;
    private Long planoId;
    private CreateAssinaturaCommand command;

    @BeforeEach
    void setup() {
        usuarioId = UUID.randomUUID();
        planoId = 1L;
        command = new CreateAssinaturaCommand(usuarioId, planoId);
    }

    @Test
    @DisplayName("Deve criar assinatura com sucesso")
    void deveCriarAssinaturaComSucesso() {

        Usuario usuarioMock = mock(Usuario.class);
        Plano planoMock = mock(Plano.class);
        Assinatura assinaturaMock = mock(Assinatura.class);

        when(assinaturaRepository.existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA))
                .thenReturn(false);

        when(usuarioRepository.findById(usuarioId))
                .thenReturn(Optional.of(usuarioMock));

        when(planoRepository.findByIdAndAtivoTrue(planoId))
                .thenReturn(Optional.of(planoMock));

        try (MockedStatic<Assinatura> mockedStatic = mockStatic(Assinatura.class)) {

            mockedStatic.when(() -> Assinatura.criar(usuarioMock, planoMock))
                    .thenReturn(assinaturaMock);

            when(assinaturaRepository.save(assinaturaMock))
                    .thenReturn(assinaturaMock);

            Assinatura resultado = useCase.execute(command);

            assertNotNull(resultado);
            assertEquals(assinaturaMock, resultado);

            verify(assinaturaRepository)
                    .existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA);

            verify(usuarioRepository).findById(usuarioId);
            verify(planoRepository).findByIdAndAtivoTrue(planoId);
            verify(assinaturaRepository).save(assinaturaMock);
        }
    }

    @Test
    @DisplayName("Deve lançar ValidationException quando usuário já possui assinatura ativa")
    void deveLancarExcecaoQuandoUsuarioPossuiAssinaturaAtiva() {

        when(assinaturaRepository.existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA))
                .thenReturn(true);

        assertThrows(ValidationException.class, () -> useCase.execute(command));

        verify(assinaturaRepository)
                .existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA);

        verifyNoMoreInteractions(planoRepository, usuarioRepository);
    }

    @Test
    @DisplayName("Deve lançar NotFoundException quando plano não for encontrado")
    void deveLancarExcecaoQuandoPlanoNaoEncontrado() {

        Usuario usuarioMock = mock(Usuario.class);

        when(assinaturaRepository.existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA))
                .thenReturn(false);

        when(usuarioRepository.findById(usuarioId))
                .thenReturn(Optional.of(usuarioMock));

        when(planoRepository.findByIdAndAtivoTrue(planoId))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> useCase.execute(command));

        verify(planoRepository).findByIdAndAtivoTrue(planoId);
        verify(assinaturaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve lançar NotFoundException quando usuário não for encontrado")
    void deveLancarExcecaoQuandoUsuarioNaoEncontrado() {

        when(assinaturaRepository.existsByUsuarioIdAndStatus(usuarioId, StatusAssinatura.ATIVA))
                .thenReturn(false);

        when(usuarioRepository.findById(usuarioId))
                .thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> useCase.execute(command));

        verify(usuarioRepository).findById(usuarioId);
        verifyNoInteractions(planoRepository);
    }
}