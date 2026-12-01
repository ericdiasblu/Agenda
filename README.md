# Agenda

Aplicação desktop Java Swing para cadastrar, consultar, alterar e excluir contatos, locais e compromissos. Cada compromisso associa um contato a um local e guarda data, hora e uma observação opcional. A interface foi criada no editor visual do NetBeans, e a persistência usa JDBC com PostgreSQL.

## Como executar

1. Use o JDK 23 ou superior, o NetBeans e um servidor PostgreSQL.
2. Crie o banco e as tabelas com [banco.sql](banco.sql). Conecte-se ao banco administrativo `postgres` com um usuário autorizado a criar bancos e execute:

   ```sh
   psql -h localhost -U seu_usuario -d postgres -f banco.sql
   ```

   Se usar o pgAdmin, execute `CREATE DATABASE db_agenda;` sozinho no banco `postgres`. Depois abra o Query Tool no banco `db_agenda` e execute o trecho de `BEGIN;` até `COMMIT;`.
3. Ajuste usuário, senha e, se necessário, endereço do PostgreSQL em [ConectaDB.java](src/utils/ConectaDB.java). No NetBeans, abra as propriedades do projeto e aponte a biblioteca JDBC do PostgreSQL para o arquivo JAR da sua máquina.
4. Execute o projeto pelo NetBeans. A classe principal é `agenda.Agenda`.

## Atualizar um banco existente

Se `db_agenda` já tem as três tabelas, execute somente este comando, conectado ao próprio `db_agenda`:

```sql
ALTER TABLE tb_compromissos ADD COLUMN IF NOT EXISTS hora TIME(0) WITHOUT TIME ZONE;
```

Compromissos anteriores aparecem com a hora em branco. Preencha a hora ao editar esses registros. Se você só tem as tabelas de contatos e locais, use [compromisso.sql](compromisso.sql) para criar a terceira.

## Uso

- A busca aceita o ID do registro. Deixe o campo vazio para listar todos.
- Para editar, dê duplo clique na linha, altere os campos e clique em **Cadastrar** para confirmar.
- Em Compromisso, informe a data em `dd/MM/aaaa` e a hora em `HH:mm`, no formato de 24 horas. As barras e os dois-pontos são preenchidos automaticamente.
