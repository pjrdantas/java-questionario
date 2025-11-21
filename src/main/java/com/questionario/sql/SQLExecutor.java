package com.questionario.sql;

import java.sql.*;

public class SQLExecutor {

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(
                "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1", "sa", "")) {

            Statement stmt = conn.createStatement();

            // Criação das tabelas
            stmt.execute("CREATE TABLE Vendedor (" +
                    "id INT PRIMARY KEY, nome VARCHAR(50), idade INT, salario DOUBLE)");

            stmt.execute("CREATE TABLE Cliente (" +
                    "id INT PRIMARY KEY, nome VARCHAR(50), cidade VARCHAR(50), industria_tipo CHAR(1))");

            stmt.execute("CREATE TABLE Pedidos (" +
                    "id INT PRIMARY KEY, data_pedido DATE, id_do_cliente INT, id_do_vendedor INT, quantia DOUBLE, " +
                    "FOREIGN KEY (id_do_cliente) REFERENCES Cliente(id), " +
                    "FOREIGN KEY (id_do_vendedor) REFERENCES Vendedor(id))");

            // Inserindo dados
            stmt.execute("INSERT INTO Vendedor VALUES (1,'Abe',61,140000)");
            stmt.execute("INSERT INTO Vendedor VALUES (2,'Prumo',34,44000)");
            stmt.execute("INSERT INTO Vendedor VALUES (5,'Chris',34,40000)");
            stmt.execute("INSERT INTO Vendedor VALUES (7,'Dan',41,52000)");
            stmt.execute("INSERT INTO Vendedor VALUES (8,'Ken',57,115000)");
            stmt.execute("INSERT INTO Vendedor VALUES (11,'Joe',38,38000)");

            stmt.execute("INSERT INTO Cliente VALUES (4,'Samsonic','Prazeroso','J')");
            stmt.execute("INSERT INTO Cliente VALUES (6,'Panasung','Oaktown','J')");
            stmt.execute("INSERT INTO Cliente VALUES (7,'Samony','Jackson','B')");
            stmt.execute("INSERT INTO Cliente VALUES (9,'Laranja','Jackson','B')");

            stmt.execute("INSERT INTO Pedidos VALUES (10, DATE '1996-02-08',4,2,540)");
            stmt.execute("INSERT INTO Pedidos VALUES (20, DATE '1999-01-30',4,8,1800)");
            stmt.execute("INSERT INTO Pedidos VALUES (30, DATE '1995-07-14',9,1,460)");
            stmt.execute("INSERT INTO Pedidos VALUES (40, DATE '1998-01-29',7,2,2400)");
            stmt.execute("INSERT INTO Pedidos VALUES (50, DATE '1998-03-02',6,7,600)");
            stmt.execute("INSERT INTO Pedidos VALUES (60, DATE '1998-02-03',6,7,720)");
            stmt.execute("INSERT INTO Pedidos VALUES (70, DATE '1998-06-05',9,7,150)");

            System.out.println("=== QUESTÃO 6: Executando SQL do questionário ===");

            // 6a. Vendedores que não possuem pedidos com Samsonic
            System.out.println("\n--- Questão 6a: Vendedores que não possuem pedidos com Samsonic ---");
            ResultSet rs = stmt.executeQuery(
                    "SELECT nome FROM Vendedor " +
                    "WHERE id NOT IN (" +
                    "SELECT id_do_vendedor FROM Pedidos WHERE id_do_cliente = 4)");
            while (rs.next()) {
                System.out.println(rs.getString("nome"));
            }

            // 6b. Atualiza nomes dos vendedores com 2 ou mais pedidos
            System.out.println("\n--- Questão 6b: Atualiza nomes de vendedores com 2 ou mais pedidos ---");
            stmt.executeUpdate(
                    "UPDATE Vendedor SET nome = CONCAT(nome, '*') " +
                    "WHERE id IN (" +
                    "SELECT id_do_vendedor FROM Pedidos GROUP BY id_do_vendedor HAVING COUNT(*) >= 2)");
            rs = stmt.executeQuery("SELECT nome FROM Vendedor");
            while (rs.next()) {
                System.out.println(rs.getString("nome"));
            }

            // 6c. Exclui vendedores que fizeram pedidos para Jackson
            System.out.println("\n--- Questão 6c: Exclui vendedores que fizeram pedidos para Jackson ---");
            // Primeiro deletar os pedidos associados
            stmt.executeUpdate(
                    "DELETE FROM Pedidos WHERE id_do_cliente IN (SELECT id FROM Cliente WHERE cidade='Jackson')");
            // Depois deletar os vendedores
            stmt.executeUpdate(
                    "DELETE FROM Vendedor WHERE id IN (" +
                    "SELECT id_do_vendedor FROM Pedidos JOIN Cliente c ON Pedidos.id_do_cliente = c.id WHERE c.cidade='Jackson'" +
                    ")");

            // Mostrar vendedores restantes
            rs = stmt.executeQuery("SELECT nome FROM Vendedor");
            System.out.println("Vendedores restantes:");
            while (rs.next()) {
                System.out.println(rs.getString("nome"));
            }

            // 6d. Valor total de vendas por vendedor
            System.out.println("\n--- Questão 6d: Valor total de vendas por vendedor ---");
            rs = stmt.executeQuery(
                    "SELECT v.nome, COALESCE(SUM(p.quantia),0) AS total_vendas " +
                    "FROM Vendedor v LEFT JOIN Pedidos p ON v.id = p.id_do_vendedor " +
                    "GROUP BY v.nome");
            while (rs.next()) {
                System.out.println(rs.getString("nome") + " - Total: " + rs.getDouble("total_vendas"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
