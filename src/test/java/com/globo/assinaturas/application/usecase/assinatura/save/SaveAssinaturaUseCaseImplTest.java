package com.globo.assinaturas.application.usecase.assinatura.save;


import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.domain.model.Usuario;
import com.globo.assinaturas.domain.model.Plano;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class SaveAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @InjectMocks
    private SaveAssinaturaUseCaseImpl useCase;

    @Test
    @DisplayName("Deve salvar assinatura com sucesso")
    void deveSalvarAssinaturaComSucesso() {

        // mocks da assinatura e seus relacionamentos
        Assinatura assinatura = mock(Assinatura.class);
        Usuario usuario = mock(Usuario.class);
        Plano plano = mock(Plano.class);

        UUID usuarioId = UUID.randomUUID();
        Long planoId = 1L;

        when(assinatura.getUsuario()).thenReturn(usuario);
        when(assinatura.getPlano()).thenReturn(plano);
        when(usuario.getId()).thenReturn(usuarioId);
        when(plano.getId()).thenReturn(planoId);

        when(assinaturaRepository.save(assinatura))
                .thenReturn(assinatura);

        Assinatura resultado = useCase.save(assinatura);

        assertNotNull(resultado);
        assertEquals(assinatura, resultado);

        verify(assinaturaRepository).save(assinatura);
    }
}
