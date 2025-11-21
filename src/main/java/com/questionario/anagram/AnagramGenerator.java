package com.questionario.anagram;

import java.util.ArrayList;
import java.util.List;

/**
 * Questão 1: Gerador de Anagramas
 * Esta classe gera todos os anagramas possíveis de um conjunto de letras distintas.
 * Inclui validação básica da entrada.
 */
public class AnagramGenerator {

    public List<String> generateAnagrams(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("Entrada não pode ser vazia");
        }
        if (!input.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("Entrada deve conter apenas letras");
        }
        List<String> result = new ArrayList<>();
        permute("", input, result);
        return result;
    }

    private void permute(String prefix, String remaining, List<String> result) {
        if (remaining.isEmpty()) {
            result.add(prefix);
        } else {
            for (int i = 0; i < remaining.length(); i++) {
                permute(prefix + remaining.charAt(i),
                        remaining.substring(0, i) + remaining.substring(i + 1),
                        result);
            }
        }
    }
}
