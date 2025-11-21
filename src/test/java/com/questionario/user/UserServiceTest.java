package com.questionario.user;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserServiceTest {

    @Test
    void testCreateUserWithoutEmail() {
        UserService service = new UserService();
        UserService.User user = new UserService.User("João", "", "Rua A", "1234");
        assertThrows(IllegalArgumentException.class, () -> service.createUser(user));
    }

    @Test
    void testDeleteUserByNonAdmin() {
        UserService service = new UserService();
        UserService.User user = new UserService.User("João", "joao@example.com", "Rua A", "1234");
        service.createUser(user);
        assertThrows(SecurityException.class, () -> service.deleteUser("joao@example.com", false));
    }
}
