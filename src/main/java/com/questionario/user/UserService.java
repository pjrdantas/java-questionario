package com.questionario.user;

import java.util.*;

/**
 * Questão 8: Cadastro de usuários
 */
public class UserService {
    private Map<String, User> users = new HashMap<>();

    public static class User {
        public String name;
        public String email;
        public String address;
        public String phone;

        public User(String name, String email, String address, String phone) {
            this.name = name;
            this.email = email;
            this.address = address;
            this.phone = phone;
        }
    }

    public void createUser(User user) {
        if (user.name == null || user.name.isEmpty() || user.email == null || user.email.isEmpty())
            throw new IllegalArgumentException("Nome e email obrigatórios");
        if (users.containsKey(user.email)) throw new IllegalArgumentException("Email duplicado");
        users.put(user.email, user);
    }

    public void deleteUser(String email, boolean isAdmin) {
        if (!isAdmin) throw new SecurityException("Somente admin pode excluir");
        users.remove(email);
    }
}
