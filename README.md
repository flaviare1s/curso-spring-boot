# 🍦 Ice Cream Java: Explorando Injeção de Dependências com Spring Boot

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5.6-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Java](https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

Este projeto foi desenvolvido com fins educacionais para demonstrar a transição entre o Java puro e o ecossistema **Spring Boot**, utilizando como analogia uma máquina de sorvetes. O foco principal é exemplificar os conceitos de **Inversão de Controle (IoC)** e **Injeção de Dependência (DI)**.

---

## 🚀 Sobre o Projeto

O repositório está dividido em duas abordagens principais que facilitam o aprendizado lógico do framework:

1.  **Versão Java Puro (`sorvete`):** Implementação manual de objetos e dependências, mostrando a complexidade de gerenciar o ciclo de vida das instâncias manualmente.
2.  **Versão Spring Boot (`sorvete_spring`):** Utilização de `@Component`, `@Autowired` e o container do Spring para gerenciar de forma automática e elegante as dependências do sistema.

---

## 🛠 Tecnologias e Dependências

As seguintes ferramentas foram utilizadas na construção deste projeto:

*   **Linguagem:** Java 21 (JDK 21)
*   **Framework:** Spring Boot 3.5.6
*   **Gerenciador de Dependências:** Maven
*   **Principais Starters:**
    *   `spring-boot-starter-web`: Para construção de aplicações web RESTful.
    *   `spring-boot-starter-test`: Conjunto de ferramentas para testes unitários e de integração.

---

## 📂 Estrutura de Pastas

```text
src/main/java/com/example/demo/
├── sorvete/           # Implementação sem uso de frameworks (Java Vanilla)
│   ├── IceCream.java
│   ├── IceCreamMachine.java
│   └── Main.java      # Execução manual
├── sorvete_spring/    # Implementação moderna com Spring Boot
│   ├── SorveteApplication.java
│   └── ...            # Beans gerenciados pelo Spring
├── DemoApplication.java # Classe principal do projeto Spring Boot
```

---

## 🔧 Como Instalar e Rodar

### Pré-requisitos
*   [JDK 21](https://www.oracle.com/java/technologies/downloads/) ou superior.
*   [Maven](https://maven.apache.org/download.cgi) instalado (opcional, pois o projeto inclui o `mvnwWrapper`).

### Passo a Passo

1.  **Clone o repositório:**
    ```bash
    git clone https://github.com/flaviare1s/curso-spring-boot.git
    cd curso-spring-boot
    ```

2.  **Instale as dependências:**
    ```bash
    ./mvnw clean install
    ```

3.  **Execute a aplicação Spring Boot:**
    ```bash
    ./mvnw spring-boot:run
    ```

---

## 💡 Como Usar

### Testando o conceito de Sorvete (Injeção de Dependência)
Você pode explorar o arquivo `src/main/java/com/example/demo/sorvete/Main.java` para ver como os objetos eram instanciados manualmente. 

Em seguida, compare com a classe `IceCreamMachine.java` dentro de `sorvete_spring`, onde você verá o Spring assumindo o controle:

```java
@Component
public class IceCreamMachine {
    @Autowired
    private IceCream iceCream; // O Spring decide qual sabor injetar!
}
```


---
*Este documento faz parte de um portfólio de estudos técnicos sobre o ecossistema Spring.*
