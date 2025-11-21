# Java Questionário - Resultados e Explicações

Este projeto contém soluções para o questionário de Java, abrangendo desde anagramas até integração com banco de dados e regras de negócio. Todas as soluções estão organizadas em classes separadas, com uma classe principal (`Main`) para execução de todas as questões.

---

## **Resumo das Classes e Questões**

| Classe | Questão | Função / Explicação |
|--------|---------|-------------------|
| `AnagramGenerator` | 1 | Gera todos os anagramas possíveis de um conjunto de letras distintas, validando entrada. |
| `EqualsExample` | 2 | Demonstra sobrescrita de `equals()` e `hashCode()` para comparação baseada em conteúdo. |
| `PaymentAdapter`, `ExternalPayment` | 3 | Implementa o padrão Adapter para desacoplamento de biblioteca externa de pagamento. |
| `SQLSafeExample` | 4 | Demonstra o uso de consultas parametrizadas para prevenir injeção de SQL. |
| `BatchPerformanceExample` | 5 | Explica técnicas de otimização de processos em lote com banco de dados e FTP. |
| `SQLExecutor` | 6 | Executa queries SQL do questionário (6a, 6b, 6c, 6d) e exibe resultados. |
| `PlantService` | 7 | Gerencia plantas: criar, atualizar, excluir e pesquisar, com restrição de administrador. |
| `UserService` | 8 | Gerencia cadastro de usuários, validando campos obrigatórios, unicidade de e-mail e exclusão por administrador. |
| `Main` | Todas | Classe principal para execução de todas as soluções e exibição de resultados. |

---

## **Instruções de Execução**

1. Certifique-se de ter o **Java 17** instalado.  
2. Execute o comando Maven para compilar o projeto:

```bash
mvn clean package
```

3. O Maven criará um **fat JAR** na pasta `target/` chamado `java-questionario-1.0-SNAPSHOT.jar`.  
4. Execute o projeto com:

```bash
java -jar target/java-questionario-1.0-SNAPSHOT.jar
```

5. O programa imprimirá os resultados de todas as questões no console.

---

## **Resultados de Execução**

### **QUESTÃO 1: Anagramas**

```
Anagramas de 'abc': [abc, acb, bac, bca, cab, cba]
```

### **QUESTÃO 2: Equals Example**

```
obj1 equals obj2? true
```

### **QUESTÃO 3: Adapter Example**

```
Pagamento realizado: 150.0
```

### **QUESTÃO 4: SQL Seguro (simulado)**

```
Simulação de busca segura de usuário (consulta parametrizada)
```

### **QUESTÃO 5: Performance Batch**

1. Identificar gargalos: logs, profiler, monitoramento.  
2. Otimizar consultas SQL.  
3. Paralelizar processamento e transferência FTP.  
4. Utilizar batch insert/update quando possível.

### **QUESTÃO 6: Executando SQL do questionário**

**6a. Vendedores sem pedidos com Samsonic**

```
Abe
Chris
Dan
Joe
```

**6b. Atualiza nomes de vendedores com 2 ou mais pedidos**

```
Abe
Prumo*
Chris
Dan*
Ken
Joe
```

**6c. Exclui vendedores que fizeram pedidos para Jackson**

```
Vendedores restantes:
Abe
Prumo*
Chris
Dan*
Ken
Joe
```

**6d. Valor total de vendas por vendedor**

```
Abe - Total: 0.0
Chris - Total: 0.0
Dan* - Total: 1320.0
Joe - Total: 0.0
Ken - Total: 1800.0
Prumo* - Total: 540.0
```

### **QUESTÃO 7: PlantService**

```
Plantas criadas: PlantaA, PlantaB
Planta 1 deletada por admin.
```

### **QUESTÃO 8: UserService**

```
Usuários criados: João e Maria
Usuário João deletado por admin.
```

---

## **Observações**

- O projeto utiliza **H2 Database** em memória para execução de queries SQL.  
- O **maven-shade-plugin** foi configurado para gerar um **fat JAR** que inclui todas as dependências.  
- Todas as validações, regras de negócio e medidas de segurança estão documentadas dentro das classes correspondentes.