package com.br.josas.camel_infobip_sql_integration.route;

import com.br.josas.camel_infobip_sql_integration.processor.ConsentimentoProcessor;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Component
public class SqlAndInfobipRoute extends RouteBuilder {

    @Autowired
    private ConsentimentoProcessor consentimentoProcessor;

    @Value("${CRON_EXPRESSION}")
    private String cronExpression;

    @Override
    public void configure() throws Exception {
            from("quartz://timerName?cron=" + cronExpression)
                    .to("sql:classpath:sql/sql-busca-consentimento-data-atual.sql")
                    .process(consentimentoProcessor).end();

    }
}
