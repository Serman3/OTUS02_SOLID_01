package ru.otus.homework.solid_principle_01.model.spaceShip;
import ru.otus.homework.solid_principle_01.model.GameItem;

import java.util.HashMap;
import java.util.Map;

public class SpaceShip implements GameItem {

    private final Map<String, Object> properties = new HashMap<>();

    @Override
    public Object getProperty(String key) {
        if (properties.containsKey(key)) {
            return properties.get(key);
        }
        throw new RuntimeException("Свойство " + key + " не найдено");
    }

    @Override
    public void setProperty(String key, Object value) {
        if (key != null && value != null) {
            properties.put(key, value);
        } else {
            throw new RuntimeException("Ключ и значение не могут быть null");
        }
    }
}
