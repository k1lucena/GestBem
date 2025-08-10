
# GestBem - Sistema de Gestão de Controle de Bens

O **GestBem** é um sistema web desenvolvido para gerenciar os bens de uma organização, permitindo o cadastro, consulta, atualização e exclusão de informações, além de realizar o cálculo de depreciação anual utilizando o método linear.

---

## Índice

- [Funcionalidades](#-funcionalidades)  
- [Tecnologias Utilizadas](#-tecnologias-utilizadas)  
- [Arquitetura do Sistema](#-arquitetura-do-sistema)  
- [Configuração e Execução](#-configuração-e-execução)  
- [Estrutura do Projeto](#-estrutura-do-projeto)  
- [Cálculo de Depreciação](#-cálculo-de-depreciação)  
- [Telas do Sistema](#-telas-do-sistema)  

---

## Funcionalidades

- **Cadastro de Bens**: Permite registrar um novo bem com os seguintes atributos:
  - Nome do produto
  - Tipo do produto
  - Preço de compra
  - Data da compra
  - Vida útil estimada (em anos)
  - Valor residual (se aplicável)

- **Cadastro de Tipos de Produtos**: Para classificar e organizar os bens.

- **CRUD Completo**: Todas as operações de Criar, Ler, Atualizar e Excluir para Bens e Tipos de Produtos.

- **Cálculo de Depreciação Linear**: Exibe a depreciação anual na tela de detalhes do bem.

- **Telas de Pesquisa**: Interfaces para busca rápida e filtragem de registros.

---

## Tecnologias Utilizadas

| Tecnologia       | Versão / Padrão       | Propósito                          |
|------------------|----------------------|----------------------------------|
| Java             | 21                   | Linguagem principal do backend   |
| Jakarta EE       | 9.1                 | Plataforma de desenvolvimento    |
| JSF              | 4.0                  | Framework para a interface web   |
| PrimeFaces       | 15.0                 | Biblioteca de componentes UI     |
| GlassFish        | 8.0                  | Servidor de Aplicação            |
| PostgreSQL       | 15+                  | Banco de Dados Relacional        |
| Git              | -                    | Sistema de controle de versionamento |

---

## Estrutura do Projeto

```
/src
└── main
    ├── java
    │   └── com.k1lucena.gestbem
    │       ├── manager     # Managed Beans (JSF Controllers)
    │       ├── model       # Entidades JPA
    │       ├── repository  # Acesso a dados (Padrão Repositório)
    │       ├── service     # Regras de Negócio
    │       └── utils       # Classes Utilitárias
    └── resources
        └── META-INF
            └── persistence.xml  # Unidade de persistência
/src/main/webapp
├── css
├── assets
│   
├── views           # Páginas JSF (.xhtml)
└── WEB-INF
    └── web.xml     # Deployment Descriptor
```

---

## Configuração e Execução

### Pré-requisitos

- Java JDK 21
- GlassFish 8 instalado e configurado
- PostgreSQL 15+ instalado e rodando
- IDE com suporte a Jakarta EE (NetBeans 12+)
- Git instalado

### Passo a Passo

1. **Clonar o repositório**
   ```bash
   git clone https://github.com/k1lucena/GestBem.git
   cd GestBem
   ```

2. **Criar o Banco de Dados no PostgreSQL**
   ```sql
   CREATE DATABASE GestBem;
   ```

3. **Configurar o DataSource no GlassFish**

   a. **Adicionar o Driver JDBC do PostgreSQL**

   - Baixe o driver JDBC do PostgreSQL (arquivo `.jar`).
   - Copie o `.jar` para o diretório `glassfish/domains/domain1/lib/`.
   - Reinicie o GlassFish.

   b. **Acessar o Admin Console**
   ```
   http://localhost:4848
   ```

   c. **Criar o Connection Pool**

   - Vá em: *Resources* → *JDBC* → *JDBC Connection Pools* → *New*
   - Configurações:
     - Pool Name: `GestBemPool`
     - Resource Type: `javax.sql.DataSource`
     - Database Vendor: `PostgreSQL`
   - Clique em Next e preencha as propriedades:
     - user: `postgres` (ou seu usuário)
     - password: `sua_senha`
     - DatabaseName: `GestBem`
     - ServerName: `localhost`
     - PortNumber: `5432`
   - Finalize e clique em **Ping** para testar conexão.

   d. **Criar o Recurso JDBC**

   - Vá em: *Resources* → *JDBC* → *JDBC Resources* → *New*
   - Preencha:
     - JNDI Name: `jdbc/GestBem`
     - Pool Name: `GestBemPool`
   - Salve.

4. **Configurar o `persistence.xml`**

Certifique-se que está apontando para o JNDI correto:

```xml
<persistence-unit name="com.k1lucena_GestBem_war_1.0-SNAPSHOTPU">
    <jta-data-source>jdbc/GestBem</jta-data-source>
    <!-- outras configurações -->
</persistence-unit>
```

5. **Deploy e Acesso**

- Importe o projeto na IDE.
- Configure o servidor GlassFish.
- Faça o deploy da aplicação.
- Acesse no navegador:
  ```
  http://localhost:8080/GestBem
  ```

---

## Cálculo de Depreciação
O sistema utiliza o método Linear, que distribui uniformemente o custo depreciável ao longo da vida útil do ativo.

**Fórmula:**

```
Depreciação Anual = (Preço de Compra - Valor Residual) / Vida Útil
```
### Novas definições importantes:
- Depreciação Acumulada: soma das depreciações já contabilizadas até o momento.

- Valor Atual: valor contábil atual do bem, calculado subtraindo a depreciação acumulada do preço de compra.

**Cálculos:**
```
Depreciação Anual = (Preço de Compra - Valor Residual) / Vida Útil

Depreciação Acumulada = Depreciação Anual × Anos Decorridos

Valor Atual = Preço de Compra - Depreciação Acumulada
```

### Exemplo Prático:
- Preço de compra: R$ 10.000,00

- Valor residual: R$ 2.000,00

- Vida útil: 4 anos

- Anos decorridos: 2

#### Passo 1: Depreciação Anual
```
(10.000 - 2.000) / 4 = 8.000 / 4 = R$ 2.000,00
```
#### Passo 2: Depreciação Acumulada (2 anos)
```
2.000 × 2 = R$ 4.000,00
```
#### Passo 3: Valor Atual
```
10.000 - 4.000 = R$ 6.000,00
```
O sistema vai calcular a depreciação anual, e também dar o controle em tempo real do valor que o ativo ainda tem.


