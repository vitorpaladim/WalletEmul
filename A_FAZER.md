# Wallet Emu: tarefas de estudo (passo a passo)

Marque `[x]` quando terminar cada item. Uma tarefa por vez, sem pular.

---

## Fase 1: API sem banco de dados

### A FAZER
- [X] **1. Desligar o banco no `pom.xml`**
  - Comentar `spring-boot-starter-data-jpa`, `spring-boot-starter-flyway`, `flyway-database-postgresql` e `postgresql`.
  - Recarregar o Maven no IntelliJ.
  - ✅ Pronto quando: a aplicação roda e aparece `Started WalletEmuApplication`.

- [X] **2. Primeiro endpoint: `GET /hello`**
  - Criar a classe `HelloController` com `@RestController` e `@GetMapping`.
  - ✅ Pronto quando: `http://localhost:8080/hello` mostra um texto no navegador.

- [X] **3. Organizar em pacotes**
  - Criar o pacote `com.walletemu.hello` e mover o `HelloController` para ele.
  - ✅ Pronto quando: a aplicação continua funcionando depois da mudança.

- [X] **4. Criar o DTO de saída: `HelloResponse`**
  - Um `record` com `id` (UUID) e `nome` (String).
  - Fazer o `GET /hello` devolver um `HelloResponse` em vez de texto.
  - ✅ Pronto quando: o navegador mostra um JSON `{"id": "...", "nome": "..."}`.

- [X] **5. Criar o DTO de entrada: `HelloRequest`**
  - Um `record` com o campo `nome`.
  - ✅ Pronto quando: o projeto compila sem erro.

- [x] **6. Criar `POST /api/v1/hello` guardando numa lista**
  - Usar `@PostMapping` e `@RequestBody`.
  - Gerar o id com `UUID.randomUUID()` e guardar numa `List` dentro do Controller.
  - ✅ Pronto quando: o `Invoke-RestMethod` com POST devolve o registro criado.

- [x] **7. Criar `GET /api/v1/hello/{id}`**
  - Usar `@GetMapping("/{id}")` e `@PathVariable`.
  - Procurar o registro na lista.
  - ✅ Pronto quando: buscar o id criado no passo 6 devolve o registro.

- [x] **8. Devolver os status certos**
  - POST responde `201 Created` (usar `ResponseEntity`).
  - GET de id inexistente responde `404`.
  - ✅ Pronto quando: os dois status aparecem no teste.

- [x] **9. Validar o nome**
  - `@NotBlank` e `@Size(max = 50)` no `HelloRequest`, e `@Valid` no Controller.
  - ✅ Pronto quando: um nome vazio devolve `400`.

- [x] **10. Separar em camadas: criar o `HelloService`**
  - Tirar a lista e a lógica do Controller e passar para um `@Service`.
  - O Controller só chama o Service.
  - ✅ Pronto quando: tudo continua funcionando igual.

---

## Fase 2: trocar a memória pelo banco de dados

### A FAZER
- [x] **11. Ligar o PostgreSQL** (Serviços do Windows) e criar o usuário e o banco pelo DBeaver.
- [x] **12. Religar as dependências de banco no `pom.xml`** e configurar o `application.properties`.
- [ ] **13. Criar a tabela com o Flyway** (`V1__create_hello_table.sql`) e vê-la no DBeaver.
- [ ] **14. Criar a Entity `Hello`.**
- [ ] **15. Criar o `HelloRepository`.**
- [ ] **16. Trocar a lista do Service pelo Repository.**
  - ✅ Pronto quando: o registro criado pelo POST aparece no DBeaver.
- [ ] **17. Reiniciar a aplicação e ver que os dados continuam lá.**

---

## Fase 3: qualidade

### A FAZER
- [ ] **18. Tratamento de erros padronizado** (`GlobalExceptionHandler`).
- [ ] **19. Primeiro teste de unidade** (`HelloServiceTest`).
- [ ] **20. Teste do Controller** (`HelloControllerTest`).
  - Usar `@WebMvcTest` e um Service de mentira (`@MockitoBean`).
  - Testar: POST válido devolve 201, nome vazio devolve 400, id inexistente devolve 404.
  - ✅ Pronto quando: os testes ficam verdes sem ligar a aplicação nem o banco.

---

## Fase 4: fechar a versão 0.1

### A FAZER
- [ ] **21. Mensagens de validação em português**
  - `@NotBlank(message = "...")` e `@Size(max = 50, message = "...")` no `HelloRequest`.
  - ✅ Pronto quando: o 400 mostra `"nome é obrigatório"`.

- [ ] **22. Resolver o teste que precisa de Docker**
  - O `WalletEmuApplicationTests` usa Testcontainers e falha sem Docker.
  - Decidir: ligar o Docker Desktop ou ajustar/remover esse teste.
  - ✅ Pronto quando: `.\mvnw.cmd test` termina com `BUILD SUCCESS`.

- [ ] **23. Teste de integração com o banco de verdade**
  - Um teste que sobe a aplicação inteira e faz POST + GET de ponta a ponta.
  - ✅ Pronto quando: o teste cadastra, busca e encontra o registro.

- [ ] **24. Limpeza do código**
  - Apagar o código antigo comentado, o endpoint de teste `/hello` e imports sem uso.
  - Arrumar a formatação (Ctrl + Alt + L em cada arquivo).
  - ✅ Pronto quando: nenhum aviso amarelo/cinza no IntelliJ.

- [ ] **25. README**
  - O que é o projeto, a stack, como ligar o PostgreSQL, a variável `DB_PASSWORD`, como rodar e testar.
  - ✅ Pronto quando: alguém consegue rodar o projeto só lendo o README.

- [ ] **26. Commit e tag da versão 0.1**
  - `git tag v0.1.0` e `git push --tags`.
  - ✅ Pronto quando: a versão aparece em "Releases/Tags" no GitHub.

---

## Fase 5: versão 0.2, usuários e login

### A FAZER
- [ ] **27. Tabela de usuários** (migration `V3`: id, nome, username, e-mail, senha, data de criação).
- [ ] **28. Entity `Usuario` e `UsuarioRepository`.**
- [ ] **29. Cadastro de usuário: `POST /api/v1/usuarios`**
  - Validar e-mail, username e senha. Não deixar repetir username/e-mail (409).
- [ ] **30. Senha com hash (BCrypt)**
  - Nunca guardar a senha em texto puro. Nunca devolver a senha na API.
  - ✅ Pronto quando: no DBeaver a senha aparece embaralhada (`$2a$10$...`).
- [ ] **31. Login: `POST /api/v1/auth/login`**
  - Confere username e senha e devolve um token (JWT).
- [ ] **32. Proteger os endpoints com Spring Security**
  - Sem token, a API responde 401.
  - ✅ Pronto quando: o `/api/v1/hello` só funciona com o token.
- [ ] **33. Testes do cadastro e do login.**
- [ ] **34. Atualizar o README e fechar a versão 0.2.**

---

## FEITO
_(mova para cá o que você terminar, se quiser acompanhar o progresso)_
