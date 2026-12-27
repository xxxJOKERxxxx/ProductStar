package com.productstar.step1.block3.patterns.adapter;

// Адаптер: реализует старый интерфейс JapaneseSpeaker,
// а внутри делегирует работу новому EnglishTranslator.
// Так старый клиентский код продолжает работать без изменений.
public class TranslatorAdapter implements JapaneseSpeaker {

    // Композиция: адаптер хранит ссылку на адаптируемый объект
    private final EnglishTranslator englishTranslator;

    public TranslatorAdapter(EnglishTranslator englishTranslator) {
        this.englishTranslator = englishTranslator;
    }

    @Override
    public void speakJapanese(String text) {
        // Сначала проверяем null, потом пустоту — иначе на null будет NullPointerException
        if (text == null || text.isEmpty()) {
            System.out.println("Вы ввели пустой текст");
            // return обязателен: иначе код пойдёт дальше и напечатает перевод пустой строки
            return;
        }
        // Приводим вызов к новому интерфейсу: "говорим по-японски" → переводим ja → en
        String translatedText = englishTranslator.translate(text, "ja", "en");
        System.out.println(translatedText);
    }
}
