package com.globo.assinaturas.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@DisplayName("Testes da entidade Assinatura")
class AssinaturaTest {

    private Usuario usuario = mock(Usuario.class);

    private Plano criarPlano(BigDecimal valor) {
        Plano plano = mock(Plano.class);
        when(plano.getValor()).thenReturn(valor);
        return plano;
    }

    @Test
    @DisplayName("Deve criar assinatura com sucesso")
    void deveCriarAssinaturaComSucesso() {
        Plano plano = criarPlano(BigDecimal.TEN);

        Assinatura assinatura = Assinatura.criar(usuario, plano);

        assertNotNull(assinatura);
        assertEquals(StatusAssinatura.ATIVA, assinatura.getStatus());
        assertEquals(BigDecimal.TEN, assinatura.getValorContratado());
        assertEquals(0, assinatura.getTentativasRenovacao());
        assertEquals(LocalDate.now(), assinatura.getDataInicio());
        assertEquals(LocalDate.now().plusMonths(1), assinatura.getDataExpiracao());
        assertEquals(usuario, assinatura.getUsuario());
        assertEquals(plano, assinatura.getPlano());
        assertNull(assinatura.getId());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar sem usuário")
    void deveLancarExcecaoQuandoUsuarioForNull() {
        Plano plano = criarPlano(BigDecimal.TEN);

        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> Assinatura.criar(null, plano));

        assertEquals("Usuário é obrigatório para criar uma assinatura", ex.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção ao criar sem plano")
    void deveLancarExcecaoQuandoPlanoForNull() {
        IllegalArgumentException ex =
                assertThrows(IllegalArgumentException.class,
                        () -> Assinatura.criar(usuario, null));

        assertEquals("Plano é obrigatório para criar uma assinatura", ex.getMessage());
    }

    @Test
    @DisplayName("Deve renovar assinatura com sucesso")
    void deveRenovarComSucesso() {
        Plano plano = criarPlano(BigDecimal.TEN);
        Assinatura assinatura = Assinatura.criar(usuario, plano);

        LocalDate dataExpiracaoAnterior = assinatura.getDataExpiracao();

        assinatura.renovarComSucesso();

        assertEquals(StatusAssinatura.ATIVA, assinatura.getStatus());
        assertEquals(0, assinatura.getTentativasRenovacao());
        assertTrue(assinatura.getDataExpiracao()
                .isAfter(dataExpiracaoAnterior));
    }

    @Test
    @DisplayName("Deve registrar cancelamento com sucesso")
    void deveCancelarComSucesso() {
        Plano plano = criarPlano(BigDecimal.TEN);
        Assinatura assinatura = Assinatura.criar(usuario, plano);

        assinatura.registrarCancelamento();

        assertNotNull(assinatura.getDataCancelamento());
    }

    @Test
    @DisplayName("Não deve permitir cancelar duas vezes")
    void naoDeveCancelarDuasVezes() {
        Plano plano = criarPlano(BigDecimal.TEN);
        Assinatura assinatura = Assinatura.criar(usuario, plano);

        assinatura.registrarCancelamento();

        IllegalStateException ex =
                assertThrows(IllegalStateException.class,
                        assinatura::registrarCancelamento);

        assertEquals("Assinatura já foi cancelada", ex.getMessage());
    }
}