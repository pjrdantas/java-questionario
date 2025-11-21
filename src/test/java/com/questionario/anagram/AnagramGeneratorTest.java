package com.questionario.anagram;

import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class AnagramGeneratorTest {

    @Test
    void testGenerateAnagramsNormal() {
        AnagramGenerator generator = new AnagramGenerator();
        List<String> result = generator.generateAnagrams("abc");
        assertEquals(6, result.size());
        assertTrue(result.contains("abc"));
        assertTrue(result.contains("cba"));
    }

    @Test
    void testGenerateAnagramsSingleLetter() {
        AnagramGenerator generator = new AnagramGenerator();
        List<String> result = generator.generateAnagrams("x");
        assertEquals(1, result.size());
        assertEquals("x", result.get(0));
    }

    @Test
    void testGenerateAnagramsEmptyInput() {
        AnagramGenerator generator = new AnagramGenerator();
        assertThrows(IllegalArgumentException.class, () -> generator.generateAnagrams(""));
    }

    @Test
    void testGenerateAnagramsInvalidCharacters() {
        AnagramGenerator generator = new AnagramGenerator();
        assertThrows(IllegalArgumentException.class, () -> generator.generateAnagrams("a1b"));
    }
}
