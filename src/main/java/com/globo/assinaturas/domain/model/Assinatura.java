package com.globo.assinaturas.domain.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(
    name = "assinaturas",
    uniqueConstraints = {
            @UniqueConstraint(
                    name = "uk_usuario_ativa",
                    columnNames = {"usuario_id", "status"}
            )
    }
)
public class Assinatura {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "plano_id", nullable = false)
    private Plano plano;

    @Column(nullable = false)
    private LocalDate dataInicio;

    @Column(nullable = false)
    private LocalDate dataExpiracao;

    @Column(nullable = false)
    private LocalDate dataCancelamento;

    @Enumerated(EnumType.STRING)
    @Column()
    private StatusAssinatura status;

    @Column(nullable = false)
    private int tentativasRenovacao;

    @Column(nullable = false)
    private BigDecimal valorContratado;

    @Version
    private Long version;

    protected Assinatura() {}

    private Assinatura(Usuario usuario, Plano plano) {
        this.usuario = usuario;
        this.plano = plano;
        this.valorContratado = plano.getValor();
        this.dataInicio = LocalDate.now();
        this.dataExpiracao = dataInicio.plusMonths(1);
        this.status = StatusAssinatura.ATIVA;
        this.tentativasRenovacao = 0;
    }

    public static Assinatura criar(Usuario usuario, Plano plano) {
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário é obrigatório para criar uma assinatura");
        }

        if (plano == null) {
            throw new IllegalArgumentException("Plano é obrigatório para criar uma assinatura");
        }

        return new Assinatura(usuario, plano);
    }

    public void renovarComSucesso() {
        validarSePodeRenovar();

        this.dataCancelamento = null;
        this.dataInicio = LocalDate.now();
        this.dataExpiracao = this.dataExpiracao.plusDays(1).plusMonths(1);
        this.tentativasRenovacao = 0;
        this.status = StatusAssinatura.ATIVA;
    }

    public void registrarFalhaRenovacao() {
        this.tentativasRenovacao++;

        if (this.tentativasRenovacao >= 3) {
            this.dataCancelamento = LocalDate.now();
        }
    }

    public void registrarCancelamento() {


        if (this.dataCancelamento != null) {
            throw new IllegalStateException("Assinatura já foi cancelada");
        }

        this.dataCancelamento = LocalDate.now();
    }

    private void validarSePodeRenovar() {
        if (this.status != StatusAssinatura.ATIVA) {
            throw new IllegalStateException("Assinatura não está ativa para renovação");
        }
    }

    public UUID getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Plano getPlano() {
        return plano;
    }

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public LocalDate getDataExpiracao() {
        return dataExpiracao;
    }

    public StatusAssinatura getStatus() {
        return status;
    }

    public int getTentativasRenovacao() {
        return tentativasRenovacao;
    }

    public BigDecimal getValorContratado() {
        return valorContratado;
    }

    public Long getVersion() {
        return version;
    }

    public LocalDate getDataCancelamento() { return dataCancelamento; }


}
