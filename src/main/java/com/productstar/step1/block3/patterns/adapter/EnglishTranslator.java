package com.productstar.step1.block3.patterns.adapter;

// Новая система перевода с другим интерфейсом — несовместимым с JapaneseSpeaker.
// В реальном проекте тут был бы вызов внешнего API/библиотеки.
public class EnglishTranslator {
    public String translate(String text, String sourceLang, String targetLang) {
        // Заглушка: реальный переводчик вернул бы переведённую строку.
        // Формат "[en] Перевод: <text>" — как требует задание.
        return "[" + targetLang + "] Перевод: " + text;
    }
}