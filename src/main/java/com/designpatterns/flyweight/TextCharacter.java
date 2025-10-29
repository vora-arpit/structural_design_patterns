package com.designpatterns.flyweight;

public class TextCharacter {
    private final char character;
    private final CharacterProperty property;

    public TextCharacter(char character, CharacterProperty property) {
        this.character = character;
        this.property = property;
    }

    @Override
    public String toString() {
        return character + " " + property;
    }
}
