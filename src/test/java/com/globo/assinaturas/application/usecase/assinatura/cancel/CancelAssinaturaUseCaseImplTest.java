package com.globo.assinaturas.application.usecase.assinatura.cancel;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.web.exception.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CancelAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @InjectMocks
    private CancelAssinaturaUseCaseImpl useCase;

    private UUID id;

    @BeforeEach
    void setup() {
        id = UUID.randomUUID();
    }

    @Test
    @DisplayName("Deve cancelar assinatura com sucesso")
    void deveCancelarAssinaturaComSucesso() {
        Assinatura assinatura = mock(Assinatura.class);

        when(assinaturaRepository.findById(id))
                .thenReturn(Optional.of(assinatura));

        useCase.cancel(id);

        verify(assinatura).registrarCancelamento();
        verify(assinaturaRepository).save(assinatura);
        verify(assinaturaRepository).findById(id);
    }

    @Test
    @DisplayName("Deve lançar exceção quando assinatura não for encontrada")
    void deveLancarExcecaoQuandoNaoEncontrada() {

        when(assinaturaRepository.findById(id))
                .thenReturn(Optional.empty());

        ValidationException exception =
                assertThrows(ValidationException.class,
                        () -> useCase.cancel(id));

        assertEquals("ASSINATURA_NAO_ENCONTRADA", exception.getCode());
        assertEquals("Assinatura não encontrada", exception.getMessage());

        verify(assinaturaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Deve propagar exceção se registrarCancelamento falhar")
    void devePropagarExcecaoSeFalharAoCancelar() {
        Assinatura assinatura = mock(Assinatura.class);

        when(assinaturaRepository.findById(id))
                .thenReturn(Optional.of(assinatura));

        doThrow(new IllegalStateException("Erro de domínio"))
                .when(assinatura).registrarCancelamento();

        assertThrows(IllegalStateException.class,
                () -> useCase.cancel(id));

        verify(assinaturaRepository, never()).save(any());
    }
}
