package com.designpatterns.flyweight;

public class CharacterProperty {
    private final String font;
    private final String color;
    private final int size;

    public CharacterProperty(String font, String color, int size) {
        this.font = font;
        this.color = color;
        this.size = size;
    }

    @Override
    public String toString() {
        return String.format("[Font=%s, Color=%s, Size=%d]", font, color, size);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof CharacterProperty)) return false;
        CharacterProperty other = (CharacterProperty) obj;
        return font.equals(other.font) && color.equals(other.color) && size == other.size;
    }

    @Override
    public int hashCode() {
        return font.hashCode() + color.hashCode() + size;
    }
}
