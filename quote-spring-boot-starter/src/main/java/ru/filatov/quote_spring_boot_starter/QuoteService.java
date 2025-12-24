package ru.filatov.quote_spring_boot_starter;

import java.util.List;
import java.util.Random;


public class QuoteService {
    private final List<String> quotes;

    public QuoteService(List<String> quotes) {
        this.quotes = quotes;
    }

    public String getQuote() {
        int index = new Random().nextInt(quotes.size());
        return quotes.get(index);
    }
}