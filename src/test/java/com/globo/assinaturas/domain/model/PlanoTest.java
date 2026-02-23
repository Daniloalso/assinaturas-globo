package com.globo.assinaturas.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes completos da entidade Plano")
class PlanoTest {

    private static final String NOME_VALIDO = "Premium";
    private static final BigDecimal PRECO_VALIDO = new BigDecimal("99.90");

    // ==========================================
    // SUCESSO
    // ==========================================

    @Test
    @DisplayName("Deve criar plano válido com sucesso")
    void deveCriarPlanoValido() {

        Plano plano = Plano.criar(NOME_VALIDO, PRECO_VALIDO);

        assertNotNull(plano);
        assertEquals(NOME_VALIDO, plano.getNome());
        assertEquals(PRECO_VALIDO, plano.getValor());
        assertTrue(plano.isAtivo());
        assertNull(plano.getId());
    }

    @Nested
    @DisplayName("Validação de nome")
    class ValidacaoNome {

        @Test
        @DisplayName("Não deve permitir nome nulo")
        void naoDevePermitirNomeNulo() {

            assertThrows(IllegalArgumentException.class,
                    () -> Plano.criar(null, PRECO_VALIDO));
        }

        @Test
        @DisplayName("Não deve permitir nome em branco")
        void naoDevePermitirNomeEmBranco() {

            assertThrows(IllegalArgumentException.class,
                    () -> Plano.criar("   ", PRECO_VALIDO));
        }
    }

    // ==========================================
    // VALIDAÇÕES DE PREÇO
    // ==========================================

    @Nested
    @DisplayName("Validação de preço")
    class ValidacaoPreco {

        @Test
        @DisplayName("Não deve permitir preço nulo")
        void naoDevePermitirPrecoNulo() {

            assertThrows(IllegalArgumentException.class,
                    () -> Plano.criar(NOME_VALIDO, null));
        }

        @Test
        @DisplayName("Não deve permitir valor zero")
        void naoDevePermitirPrecoZero() {

            assertThrows(IllegalArgumentException.class,
                    () -> Plano.criar(NOME_VALIDO, BigDecimal.ZERO));
        }

        @Test
        @DisplayName("Não deve permitir valor negativo")
        void naoDevePermitirPrecoNegativo() {

            assertThrows(IllegalArgumentException.class,
                    () -> Plano.criar(NOME_VALIDO, new BigDecimal("-10.00")));
        }
    }
}