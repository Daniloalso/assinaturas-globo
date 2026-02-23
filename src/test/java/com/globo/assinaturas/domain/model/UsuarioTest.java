package com.globo.assinaturas.domain.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes completos da entidade Usuario")
class UsuarioTest {

    private static final String NOME_VALIDO = "Danilo Sousa";
    private static final String EMAIL_VALIDO = "danilo@email.com";
    private static final String SENHA_VALIDA = "senha123";
    private static final LocalDate DATA_NASCIMENTO_VALIDA =
            LocalDate.of(1995, 5, 10);

    // ==============================
    // SUCESSO
    // ==============================

    @Test
    @DisplayName("Deve criar usuário válido com sucesso")
    void deveCriarUsuarioValido() {

        Usuario usuario = Usuario.criar(
                NOME_VALIDO,
                EMAIL_VALIDO,
                SENHA_VALIDA,
                DATA_NASCIMENTO_VALIDA
        );

        assertNotNull(usuario);
        assertNotNull(usuario.getId());
        assertEquals(NOME_VALIDO, usuario.getNome());
        assertEquals(EMAIL_VALIDO, usuario.getEmail());
        assertEquals(SENHA_VALIDA, usuario.getSenha());
        assertEquals(DATA_NASCIMENTO_VALIDA, usuario.getDataNascimento());
        assertNotNull(usuario.getDataCadastro());
    }

    @Test
    @DisplayName("Deve converter email para lowercase")
    void deveConverterEmailParaLowercase() {

        Usuario usuario = Usuario.criar(
                NOME_VALIDO,
                "DANILO@EMAIL.COM",
                SENHA_VALIDA,
                DATA_NASCIMENTO_VALIDA
        );

        assertEquals("danilo@email.com", usuario.getEmail());
    }

    // ==============================
    // NOME
    // ==============================

    @Test
    @DisplayName("Não deve permitir nome nulo")
    void naoDevePermitirNomeNulo() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        null,
                        EMAIL_VALIDO,
                        SENHA_VALIDA,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    @Test
    @DisplayName("Não deve permitir nome em branco")
    void naoDevePermitirNomeEmBranco() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        "   ",
                        EMAIL_VALIDO,
                        SENHA_VALIDA,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    // ==============================
    // EMAIL
    // ==============================

    @Test
    @DisplayName("Não deve permitir email nulo")
    void naoDevePermitirEmailNulo() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        null,
                        SENHA_VALIDA,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    @Test
    @DisplayName("Não deve permitir email em branco")
    void naoDevePermitirEmailEmBranco() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        " ",
                        SENHA_VALIDA,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    @Test
    @DisplayName("Não deve permitir email inválido")
    void naoDevePermitirEmailInvalido() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        "email-invalido",
                        SENHA_VALIDA,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    // ==============================
    // SENHA
    // ==============================

    @Test
    @DisplayName("Não deve permitir senha nula")
    void naoDevePermitirSenhaNula() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        EMAIL_VALIDO,
                        null,
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    @Test
    @DisplayName("Não deve permitir senha com menos de 8 caracteres")
    void naoDevePermitirSenhaCurta() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        EMAIL_VALIDO,
                        "1234567",
                        DATA_NASCIMENTO_VALIDA
                ));
    }

    // ==============================
    // DATA NASCIMENTO
    // ==============================

    @Test
    @DisplayName("Não deve permitir data de nascimento nula")
    void naoDevePermitirDataNascimentoNula() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        EMAIL_VALIDO,
                        SENHA_VALIDA,
                        null
                ));
    }

    @Test
    @DisplayName("Não deve permitir data de nascimento futura")
    void naoDevePermitirDataNascimentoFutura() {

        assertThrows(IllegalArgumentException.class,
                () -> Usuario.criar(
                        NOME_VALIDO,
                        EMAIL_VALIDO,
                        SENHA_VALIDA,
                        LocalDate.now().plusDays(1)
                ));
    }

    // ==============================
    // COBERTURA EXTRA
    // ==============================

    @Test
    @DisplayName("IDs gerados devem ser diferentes")
    void idsDevemSerUnicos() {

        Usuario u1 = Usuario.criar(
                NOME_VALIDO,
                EMAIL_VALIDO,
                SENHA_VALIDA,
                DATA_NASCIMENTO_VALIDA
        );

        Usuario u2 = Usuario.criar(
                NOME_VALIDO,
                "outro@email.com",
                SENHA_VALIDA,
                DATA_NASCIMENTO_VALIDA
        );

        assertNotEquals(u1.getId(), u2.getId());
    }

}