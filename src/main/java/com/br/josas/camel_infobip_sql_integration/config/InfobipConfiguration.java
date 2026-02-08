package com.br.josas.camel_infobip_sql_integration.config;

import com.infobip.ApiClient;
import com.infobip.ApiKey;
import com.infobip.BaseUrl;
import com.infobip.api.WhatsAppApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class InfobipConfiguration {

    @Value("${INFOBIP_API_KEY}")
    private String API_KEY;

    @Value("${INFOBIP_BASE_URL}")
    private String BASE_URL;

    @Bean
    public WhatsAppApi getInfobipWhatsAppApi(){
        ApiClient apiClient = ApiClient.forApiKey(ApiKey.from(API_KEY))
                .withBaseUrl(BaseUrl.from(BASE_URL))
                .build();

        return new WhatsAppApi(apiClient);
    }
}
