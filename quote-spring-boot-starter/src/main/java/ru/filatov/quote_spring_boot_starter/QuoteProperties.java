package ru.filatov.quote_spring_boot_starter;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "quote")
public class QuoteProperties {
    // Список с цитатами
    private List<String> list = List.of(
            "«Любой дурак может написать код, который поймет компьютер. Хорошие программисты пишут код, который понимают люди.» — Мартин Фаулер",
            "«Разговоры ничего не стоят. Покажите мне код.» — Линус Торвальдс",
            "«Преждевременная оптимизация — корень всех зол.» — Дональд Кнут",
            "«Измерять продуктивность программиста количеством строк кода — это как измерять скорость постройки самолета его весом.» — Билл Гейтс",
            "«Сначала решите проблему. Затем пишите код.» — Джон Джонсон",
            "«Ошибки — это знаки препинания в программировании.» — Чарли Гебхарт"
    );

    public List<String> getList() {
        return list;
    }

    public void setList(List<String> list) {
        this.list = list;
    }
}