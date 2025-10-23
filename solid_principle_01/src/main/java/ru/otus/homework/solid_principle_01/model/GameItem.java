package ru.otus.homework.solid_principle_01.model;

public interface GameItem {

    Object getProperty(String key);

    void setProperty(String key, Object value);
}
