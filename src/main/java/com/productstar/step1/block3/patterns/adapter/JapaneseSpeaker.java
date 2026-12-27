package com.productstar.step1.block3.patterns.adapter;

// Старый интерфейс: умеет только "говорить по-японски".
// Клиенты, которые уже написаны под него, не знают про EnglishTranslator.
public interface JapaneseSpeaker {
    void speakJapanese(String text);
}
