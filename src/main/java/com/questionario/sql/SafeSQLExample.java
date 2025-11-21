package com.questionario.sql;

/**
 * Questão 4: Exemplo de prevenção de SQL Injection
 * Uso de consultas parametrizadas.
 */
import java.sql.*;

public class SafeSQLExample {

    public void findUserByEmail(String email) throws SQLException {
        Connection conn = DriverManager.getConnection("jdbc:h2:mem:test", "sa", "");
        String sql = "SELECT * FROM users WHERE email = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println("Usuário: " + rs.getString("name"));
            }
        }
    }
}
