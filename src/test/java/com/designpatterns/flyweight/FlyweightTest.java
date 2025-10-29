package com.designpatterns.flyweight;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FlyweightTest {
    @Test
    void testPropertyReuse() {
        CharacterPropertyFactory factory = new CharacterPropertyFactory();
        CharacterProperty p1 = factory.getProperty("Arial", "Red", 12);
        CharacterProperty p2 = factory.getProperty("Arial", "Red", 12);
        assertSame(p1, p2, "Flyweight should reuse the same property instance");
    }
}
