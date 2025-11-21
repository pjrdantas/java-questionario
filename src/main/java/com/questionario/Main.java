package com.questionario;

import com.questionario.anagram.AnagramGenerator;
import com.questionario.equals.EqualsExample;
import com.questionario.design.ThirdPartyAdapterExample;
import com.questionario.sql.SQLExecutor;
import com.questionario.batch.BatchPerformanceExample;
import com.questionario.plant.PlantService;
import com.questionario.user.UserService;

import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args) throws SQLException {
        System.out.println("=== QUESTÃO 1: Anagramas ===");
        AnagramGenerator generator = new AnagramGenerator();
        List<String> anagrams = generator.generateAnagrams("abc");
        System.out.println("Anagramas de 'abc': " + anagrams);

        System.out.println("\n=== QUESTÃO 2: Equals Example ===");
        EqualsExample obj1 = new EqualsExample(1, "Teste");
        EqualsExample obj2 = new EqualsExample(1, "Teste");
        System.out.println("obj1 equals obj2? " + obj1.equals(obj2));

        System.out.println("\n=== QUESTÃO 3: Adapter Example ===");
        ThirdPartyAdapterExample.PaymentProcessor processor =
                new ThirdPartyAdapterExample.PaymentAdapter(
                        new ThirdPartyAdapterExample.ExternalPayment()
                );
        processor.pay(150.0);

        System.out.println("\n=== QUESTÃO 4: SQL Seguro (simulado) ===");
        // Apenas demonstração
        System.out.println("Simulação de busca segura de usuário (consulta parametrizada)");

        System.out.println("\n=== QUESTÃO 5: Performance Batch ===");
        BatchPerformanceExample batchExample = new BatchPerformanceExample();
        batchExample.analyzeBatchProcess();

        System.out.println("\n=== QUESTÃO 6: Executando SQL do questionário ===");
        SQLExecutor.main(args);  // Integra o executor SQL

        System.out.println("\n=== QUESTÃO 7: PlantService ===");
        PlantService plantService = new PlantService();
        PlantService.Plant p1 = new PlantService.Plant(1, "PlantaA");
        PlantService.Plant p2 = new PlantService.Plant(2, "PlantaB");
        plantService.createPlant(p1);
        plantService.createPlant(p2);
        System.out.println("Plantas criadas: " + plantService.readPlant(1).description + ", " + plantService.readPlant(2).description);
        plantService.deletePlant(1, true);
        System.out.println("Planta 1 deletada por admin.");

        System.out.println("\n=== QUESTÃO 8: UserService ===");
        UserService userService = new UserService();
        UserService.User u1 = new UserService.User("João", "joao@example.com", "Rua A", "1234");
        UserService.User u2 = new UserService.User("Maria", "maria@example.com", "Rua B", "5678");
        userService.createUser(u1);
        userService.createUser(u2);
        System.out.println("Usuários criados: João e Maria");
        userService.deleteUser("joao@example.com", true);
        System.out.println("Usuário João deletado por admin.");
    }
}
