package com.designpatterns.flyweight;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Document {
    private final List<TextCharacter> characters = new ArrayList<>();

    public void addCharacter(TextCharacter character) {
        characters.add(character);
    }

    public void saveToFile(String filename) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (TextCharacter c : characters) {
                writer.write(c.toString());
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
