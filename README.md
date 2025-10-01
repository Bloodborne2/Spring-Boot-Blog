# Dados Pessoais - Spring Boot + Frontend

Projeto completo com backend em Spring Boot 3.2.2 (Java 17) e frontend em HTML/Bootstrap. Permite cadastrar publicações com validações e visualização em página web.

## Funcionalidades
CRUD básico de publicações (GET, POST, DELETE). Validação de campos no backend (@NotBlank, @Size, @FutureOrPresent). Armazenamento em memória thread-safe. Frontend consumindo API via fetch. Endpoint DELETE /publicacoes/limpar para desenvolvimento.

## Como rodar
Descompacte o projeto e abra no IntelliJ ou VSCode com suporte a Maven. Certifique-se de ter Java 17 instalado. Rode `mvn clean package` (opcional) e depois `mvn spring-boot:run`, ou execute a classe `DadosPessoaisApplication.java` pelo IDE. Abra no navegador: http://localhost:8080

## Observações
O backend valida novamente os dados enviados. `dataPostagem` é um LocalDate no formato yyyy-MM-dd. Endpoint de limpeza (/publicacoes/limpar) é apenas para desenvolvimento.
