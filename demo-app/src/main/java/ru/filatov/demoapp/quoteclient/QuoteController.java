package ru.filatov.demoapp.quoteclient;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

//Сервис из стартера
import ru.filatov.quote_spring_boot_starter.QuoteService;

@RestController
public class QuoteController {

    private final QuoteService quoteService;

    // Спринг подставит сюда бин из стартера
    public QuoteController(QuoteService quoteService) {
        this.quoteService = quoteService;
    }

    @GetMapping("/random-quote")
    public String getQuote() {
        return quoteService.getQuote();
    }
}