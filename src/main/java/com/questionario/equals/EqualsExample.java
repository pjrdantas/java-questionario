package com.questionario.equals;

import java.util.Objects;

/**
 * Questão 2: Exemplo de sobrescrita de equals() e hashCode()
 */
public class EqualsExample {
    private int id;
    private String nome;

    public EqualsExample(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof EqualsExample)) return false;
        EqualsExample that = (EqualsExample) o;
        return id == that.id && Objects.equals(nome, that.nome);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nome);
    }
}
