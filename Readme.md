# 🏋️‍♂️ API de Gerenciamento de Academia (Gym API)

## 💡 Sobre o Projeto

O projeto é uma API RESTful desenvolvida com o ecossistema Spring Boot para automatizar e gerenciar as operações fundamentais de uma academia. A ideia central da aplicação é fornecer um sistema de backend robusto para controlar o ciclo de vida dos clientes, englobando o cadastro de alunos (Students), o gerenciamento de suas matrículas (Registers) e o acompanhamento de sua evolução através do registro histórico de avaliações físicas (Physical Assessments). A API garante a integridade dos dados através de validações rigorosas e centraliza o tratamento de erros para facilitar o consumo e a integração com aplicações front-end ou mobile.

---

## 🛠 Tecnologias Utilizadas

- **Linguagem:** Java
- **Framework:** Spring Boot
- **Persistência de Dados:** Spring Data JPA / Hibernate
- **Validação:** Jakarta Bean Validation
- **Utilitários:** Lombok (para redução de código boilerplate, como getters/setters e construtores)

---

## ⚙️ Funcionalidades e Estrutura

A arquitetura foi construída seguindo padrões de mercado com separação clara de responsabilidades entre _Controllers_, _Services_, _Repositories_ e _DTOs_:

### 🧍 Gestão de Alunos (Students)

- **Cadastro e Atualização:** Permite salvar e atualizar dados pessoais dos clientes, exigindo validações rígidas de formato e tamanho para nome, CPF, bairro e data de nascimento.
- **Consultas:** Busca de alunos gerais com a possibilidade de filtragem específica por data de nascimento (`birthDate`).
- **Integração de Dados:** Rota dedicada para buscar um aluno e exibir todo o seu histórico de avaliações físicas atreladas em uma única requisição.

### 📝 Matrículas (Registers)

- **Controle de Acesso:** Criação de uma matrícula vinculando diretamente o ID de um aluno previamente cadastrado.
- **Busca Customizada:** Listagem das matrículas ativas, permitindo um filtro por parâmetro para agrupar matrículas com base no bairro (`neighborhood`) do aluno.

### 📏 Avaliações Físicas (Physical Assessments)

- **Acompanhamento de Métricas:** Inserção de novas medições de peso e altura. O sistema possui travas de segurança que impedem a inserção de valores negativos e exigem uma altura mínima formatada.
- **Relacionamento:** Toda avaliação é obrigatoriamente atrelada ao perfil de um aluno existente através do seu ID.

### 🛡️ Tratamento Global de Exceções

A aplicação é resiliente e conta com um interceptador global para tratar falhas e devolver mensagens padronizadas e limpas para quem consome a API:

- **Erro 422 (Unprocessable Entity):** Mapeia e detalha os campos exatos que falharam nas regras de validação dos DTOs (ex: campos em branco, CPF inválido).
- **Erro 404 (Not Found):** Retorna uma mensagem amigável quando um ID buscado não existe no banco de dados, evitando o vazamento de informações sensíveis do servidor.
- **Erro 500 (Internal Server Error):** Interceptador genérico para falhas inesperadas no servidor.

Adicionei a seção com o Diagrama Entidade-Relacionamento (ERD) para mapear visualmente as tabelas e suas conexões. O diagrama abaixo utiliza a sintaxe Mermaid (suportada nativamente pelo GitHub no arquivo README) com as descrições traduzidas para o português, facilitando o entendimento.

Aqui está o trecho pronto para ser inserido no seu README:

---

## 📊 Diagrama de Banco de Dados (ERD)

O banco de dados relacional foi estruturado para garantir a integridade das informações do aluno e seu histórico na academia. Abaixo está a representação visual das entidades e seus relacionamentos:

```mermaid
erDiagram
    STUDENTS ||--o| REGISTERS : "possui (1:1)"
    STUDENTS ||--o{ PHYSICAL_ASSESSMENTS : "realiza (1:N)"

    STUDENTS {
        Long id PK "Identificador único"
        String name "Nome completo"
        String cpf "CPF (Valor Único)"
        String neighborhood "Bairro"
        Date birthDate "Data de nascimento"
    }

    REGISTERS {
        Long id PK "Identificador da matrícula"
        DateTime dataDaMatricula "Data e hora do registro"
        Long student_id FK "Referência ao Aluno"
    }

    PHYSICAL_ASSESSMENTS {
        Long id PK "Identificador da avaliação"
        DateTime dataDaAvaliacao "Data e hora da medição"
        Double weight "Peso do aluno"
        Double height "Altura do aluno"
        Long student_id FK "Referência ao Aluno"
    }

```

### 🔗 Relacionamentos (Cardinalidade)

- **Alunos (Student) e Matrícula (Registers):** Relacionamento de **Um-para-Um (1:1)**. Cada aluno cadastrado no sistema pode possuir apenas uma matrícula ativa, e cada matrícula pertence exclusivamente a um único aluno. A tabela de matrícula armazena a chave estrangeira (`student_id`).
- **Alunos (Students) e Avaliação Físicas (Physical Assessments):** Relacionamento de **Um-para-Muitos (1:N)**. Um único aluno pode realizar várias avaliações físicas ao longo do tempo (criando um histórico de evolução), mas cada avaliação física registrada pertence obrigatoriamente a apenas um aluno. A tabela de avaliação armazena a chave estrangeira (`student_id`).

---

# Foram feito ajustes

#### As mensagens de validação são apresentadas

![alt text](<Captura de tela 2026-07-13 190831.png>)

#### Quando pega uma avaliação física de um estudente pega ele e não fica reptindo o mesmo estudante várias vezes

![alt text](<Captura de tela 2026-07-13 190355.png>)
