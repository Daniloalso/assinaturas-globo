package com.globo.assinaturas.application.usecase.assinatura.findExpiring;

import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.application.mapper.AssinaturaMapper;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FindExpiringAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @Mock
    private AssinaturaMapper mapper;

    @InjectMocks
    private FindExpiringAssinaturaUseCaseImpl useCase;

    @Test
    @DisplayName("Deve retornar lista de assinaturas que expiram hoje")
    void deveRetornarListaDeAssinaturas() {

        Assinatura assinatura1 = mock(Assinatura.class);
        Assinatura assinatura2 = mock(Assinatura.class);

        List<Assinatura> listaMock = List.of(assinatura1, assinatura2);

        when(assinaturaRepository.findExpiringToday())
                .thenReturn(listaMock);

        List<Assinatura> resultado = useCase.findExpiringToday();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals(listaMock, resultado);

        verify(assinaturaRepository).findExpiringToday();
        verifyNoInteractions(mapper);
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não houver assinaturas expirando")
    void deveRetornarListaVazia() {

        when(assinaturaRepository.findExpiringToday())
                .thenReturn(List.of());

        List<Assinatura> resultado = useCase.findExpiringToday();

        assertNotNull(resultado);
        assertTrue(resultado.isEmpty());

        verify(assinaturaRepository).findExpiringToday();
        verifyNoInteractions(mapper);
    }
}