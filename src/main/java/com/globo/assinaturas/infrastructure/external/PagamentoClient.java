package com.globo.assinaturas.infrastructure.external;

import com.globo.assinaturas.infrastructure.config.BaseLogger;
import com.globo.assinaturas.infrastructure.dto.PagamentoResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PagamentoClient extends BaseLogger {

    private final RestTemplate restTemplate;

    @Value("${app.pagamento.url}")
    private String urlPagamento;

    public PagamentoClient(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public PagamentoResponse realizarPagamento() {

        log.info("Enviando requisição de pagamento para gateway");

        PagamentoResponse response =
                restTemplate.postForObject(
                        urlPagamento,
                        "",
                        PagamentoResponse.class
                );

        log.info("Resposta do gateway: {}",response != null ? response.status() : "null");

        return response;
    }
}
