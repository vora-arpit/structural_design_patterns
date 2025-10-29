package com.designpatterns.flyweight;

import java.util.HashMap;
import java.util.Map;

public class CharacterPropertyFactory {
    private final Map<String, CharacterProperty> properties = new HashMap<>();

    public CharacterProperty getProperty(String font, String color, int size) {
        String key = font + color + size;
        return properties.computeIfAbsent(key, k -> new CharacterProperty(font, color, size));
    }
}
