package com.br.josas.camel_infobip_sql_integration.service;

import com.br.josas.camel_infobip_sql_integration.config.InfobipConfiguration;
import com.br.josas.camel_infobip_sql_integration.model.dto.ConsentimentoDTO;
import com.infobip.ApiException;
import com.infobip.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WhatsAppMessaginService {

    @Autowired
    private InfobipConfiguration infobipConfiguration;

    public void sendConsentimentoThanksMessagesInBatch(List<ConsentimentoDTO> consentimentos) throws ApiException {
        WhatsAppBulkMessage bulkMessage = new WhatsAppBulkMessage();
        for (ConsentimentoDTO consentimento : consentimentos) {
            WhatsAppMessage message = new WhatsAppMessage()
                    .from("447860088970")
                    .to("55" + consentimento.getTelefone())
                    .content(new WhatsAppTemplateContent()
                            .language("en")
                            .templateName("first_purchase_thank_you")
                            .templateData(new WhatsAppTemplateDataContent()
                                    .body(new WhatsAppTemplateBodyContent()
                                            .addPlaceholdersItem(consentimento.getNome())
                                    )
                            )
                    );
            bulkMessage.addMessagesItem(message);
        }


        WhatsAppBulkMessageInfo messageInfo = infobipConfiguration.getInfobipWhatsAppApi()
                .sendWhatsAppTemplateMessage(bulkMessage)
                .execute();

        System.out.println(messageInfo.getMessages());
    }

}
