package com.designpatterns.flyweight;

public class FlyweightDemo {
    public static void run() {
        System.out.println("\n=== Flyweight Pattern Demo ===");
        CharacterPropertyFactory factory = new CharacterPropertyFactory();
        Document document = new Document();

        String text = "HelloWorldCS5800";

        CharacterProperty arialRed12 = factory.getProperty("Arial", "Red", 12);
        CharacterProperty calibriBlue14 = factory.getProperty("Calibri", "Blue", 14);
        CharacterProperty verdanaBlack16 = factory.getProperty("Verdana", "Black", 16);
        CharacterProperty timesGreen18 = factory.getProperty("Times New Roman", "Green", 18);

        for (int i = 0; i < text.length(); i++) {
            CharacterProperty property;
            if (i < 4) {
                property = arialRed12;
            } else if (i < 8) {
                property = calibriBlue14;
            } else if (i < 12) {
                property = verdanaBlack16;
            } else {
                property = timesGreen18;
            }
            document.addCharacter(new TextCharacter(text.charAt(i), property));
        }

        document.saveToFile("document.txt");
        System.out.println("Document saved successfully with 4 variations of character properties.");
    }
}
