package com.br.josas.camel_infobip_sql_integration.processor;

import com.br.josas.camel_infobip_sql_integration.model.dto.ConsentimentoDTO;
import com.br.josas.camel_infobip_sql_integration.service.WhatsAppMessaginService;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class ConsentimentoProcessor implements Processor {

    @Autowired
    private WhatsAppMessaginService whatsAppMessaginService;

    @Override
    public void process(Exchange exchange) throws Exception {
        List<Map<String, Object>> result = (List<Map<String, Object>>)exchange.getIn().getBody();
        List<ConsentimentoDTO> consentimentos = mapQueryResultToConsentimento(result);

        whatsAppMessaginService.sendConsentimentoThanksMessagesInBatch(consentimentos);
    }


    private List<ConsentimentoDTO> mapQueryResultToConsentimento(List<Map<String, Object>> result){
        List<ConsentimentoDTO> consentimentos = new ArrayList<>();

        for (Map<String, Object> row  : result){
            ConsentimentoDTO consentimento = new ConsentimentoDTO();

            consentimento.setNome((String) row.get("nome"));
            consentimento.setTelefone((String) row.get("numero"));
            consentimentos.add(consentimento);
        }

        return consentimentos;
    }
;}
