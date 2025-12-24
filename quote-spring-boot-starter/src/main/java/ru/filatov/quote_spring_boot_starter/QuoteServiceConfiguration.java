package ru.filatov.quote_spring_boot_starter;

import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@EnableConfigurationProperties(QuoteProperties.class)
public class QuoteServiceConfiguration {
    @Bean
    @ConditionalOnMissingBean // создать бин если такого нет
    public QuoteService quoteService(QuoteProperties quoteProperties) {
        //properties передаем в сервис
        return new QuoteService(quoteProperties.getList());
    }
}
