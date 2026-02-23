package com.globo.assinaturas.infrastructure.schedule;

import com.globo.assinaturas.application.usecase.assinatura.findExpiring.FindExpiringAssinaturaUseCase;
import com.globo.assinaturas.application.usecase.assinatura.save.SaveAssinaturaUseCase;
import com.globo.assinaturas.domain.model.Assinatura;
import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.dto.PagamentoResponse;
import com.globo.assinaturas.infrastructure.external.PagamentoClient;
import org.apache.juli.logging.Log;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class RenewSchedule extends BaseLogger {

    private final FindExpiringAssinaturaUseCase findExpiringAssinaturaUseCase;
    private final PagamentoClient pagamentoClient;
    private final SaveAssinaturaUseCase saveAssinaturaUseCase ;

    public RenewSchedule(FindExpiringAssinaturaUseCase findExpiringAssinaturaUseCase,
                         PagamentoClient pagamentoClient,
                         SaveAssinaturaUseCase saveAssinaturaUseCase) {
        this.findExpiringAssinaturaUseCase = findExpiringAssinaturaUseCase;
        this.pagamentoClient = pagamentoClient;
        this.saveAssinaturaUseCase = saveAssinaturaUseCase;
    }

    @Scheduled(cron = "0 */5 * * * ?") //
    public void processRenewSubscriptions(){

        log.info("Processando renovação assinaturas");

        List<Assinatura> lstAssinaturas = findExpiringAssinaturaUseCase.findExpiringToday();

        if(lstAssinaturas != null)
            log.info("Assinaturas encontradas: {}", lstAssinaturas.size());

        for(Assinatura assinatura : lstAssinaturas){

            log.info("Renovação do usuario {} iniciada", assinatura.getUsuario().getId());

            PagamentoResponse response = pagamentoClient.realizarPagamento();

            if (response != null && response.status().equals("APROVADO")) {
                assinatura.renovarComSucesso();

                saveAssinaturaUseCase.save(assinatura);

                log.info("Assinatura renovida com sucesso");
            }else{
                //registra falha
                assinatura.registrarFalhaRenovacao();

                log.info("Falha na renovação do usuario {}",assinatura.getUsuario().getId());
                saveAssinaturaUseCase.save(assinatura);
            }
        }

    }
}
