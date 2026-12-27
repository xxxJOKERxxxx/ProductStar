package com.productstar.step1.block3.patterns.adapter;

// Демонстрация работы адаптера.
// ВАЖНО: public-класс должен лежать в файле с тем же именем (Adapter.java).
public class Adapter {
    public static void main(String[] args) {
        // Клиент видит только интерфейс JapaneseSpeaker, но внутри работает EnglishTranslator
        JapaneseSpeaker translator = new TranslatorAdapter(new EnglishTranslator());

        // Нормальный ввод
        translator.speakJapanese("こんにちは、世界！");

        // Проверка обработки ошибок
        translator.speakJapanese("");
        translator.speakJapanese(null);
    }
}
