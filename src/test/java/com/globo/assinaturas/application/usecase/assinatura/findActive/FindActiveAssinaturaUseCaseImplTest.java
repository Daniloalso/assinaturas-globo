package com.globo.assinaturas.application.usecase.assinatura.findActive;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.application.mapper.AssinaturaMapper;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class FindActiveAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @Mock
    private AssinaturaMapper mapper;

    @InjectMocks
    private FindActiveAssinaturaUseCaseImpl useCase;

    @Test
    @DisplayName("Deve retornar assinatura ativa com sucesso")
    void deveRetornarAssinaturaAtiva() {

        Assinatura assinatura = mock(Assinatura.class);

        when(assinaturaRepository.findActiveToday())
                .thenReturn(List.of(assinatura));

        List<AssinaturaDTO> resultado = useCase.findByActive();

        assertEquals(resultado.size(), List.of(assinatura).size());

        verify(assinaturaRepository).findActiveToday();
    }

}