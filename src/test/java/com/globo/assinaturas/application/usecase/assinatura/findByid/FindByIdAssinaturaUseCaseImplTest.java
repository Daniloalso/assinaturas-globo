package com.globo.assinaturas.application.usecase.assinatura.findByid;

import com.globo.assinaturas.application.dto.AssinaturaDTO;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.repository.AssinaturaRepository;
import com.globo.assinaturas.application.mapper.AssinaturaMapper;
import com.globo.assinaturas.web.exception.ValidationException;
import com.globo.assinaturas.web.exception.ErrorCode;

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
class FindByIdAssinaturaUseCaseImplTest {

    @Mock
    private AssinaturaRepository assinaturaRepository;

    @Mock
    private AssinaturaMapper mapper;

    @InjectMocks
    private FindByIdAssinaturaUseCaseImpl useCase;

    @Test
    @DisplayName("Deve retornar DTO quando assinatura for encontrada")
    void deveRetornarDtoQuandoEncontrada() {

        UUID id = UUID.randomUUID();
        Assinatura assinatura = mock(Assinatura.class);
        AssinaturaDTO dto = mock(AssinaturaDTO.class);

        when(assinaturaRepository.findById(id))
                .thenReturn(Optional.of(assinatura));

        when(mapper.toDTO(assinatura))
                .thenReturn(dto);

        AssinaturaDTO resultado = useCase.findById(id);

        assertNotNull(resultado);
        assertEquals(dto, resultado);

        verify(assinaturaRepository).findById(id);
        verify(mapper).toDTO(assinatura);
    }

    @Test
    @DisplayName("Deve lançar exceção quando assinatura não for encontrada")
    void deveLancarExcecaoQuandoNaoEncontrar() {

        UUID id = UUID.randomUUID();

        when(assinaturaRepository.findById(id))
                .thenReturn(Optional.empty());

        ValidationException exception =
                assertThrows(ValidationException.class,
                        () -> useCase.findById(id));

        assertEquals(ErrorCode.ASSINATURA_NAO_ENCONTRADA.name(), exception.getCode());
        assertTrue(exception.getMessage().contains(id.toString()));

        verify(assinaturaRepository).findById(id);
        verify(mapper, never()).toDTO(any());
    }
}