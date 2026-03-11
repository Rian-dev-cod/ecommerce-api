# E-commerce API --- Spring Boot

## Visão Geral

Este projeto é uma API REST completa para um sistema de **E-commerce**,
desenvolvida utilizando **Java e Spring Boot**.\
A aplicação foi projetada para simular um ambiente real de comércio
eletrônico, contendo gerenciamento de usuários, autenticação, produtos,
categorias, carrinho de compras, pedidos, clientes, empresas e
configuração do site.

O objetivo principal do projeto é demonstrar **arquitetura de backend
profissional**, boas práticas de desenvolvimento e integração com
serviços externos como **AWS S3**.

------------------------------------------------------------------------

# Objetivo do Projeto

Este projeto foi criado com alguns objetivos principais:

-   Construir uma **API de e-commerce realista**
-   Demonstrar domínio de **Spring Boot**
-   Implementar **segurança robusta com JWT**
-   Aplicar conceitos de **arquitetura limpa**
-   Criar um projeto que possa ser usado como **portfólio profissional**

O sistema simula o funcionamento de uma loja online completa.

Funcionalidades principais:

-   Cadastro e autenticação de usuários
-   Sistema de permissões e roles
-   Cadastro de produtos
-   Upload de imagens de produtos
-   Carrinho de compras
-   Checkout
-   Sistema de pedidos
-   Cadastro de clientes
-   Configuração do site
-   Controle de empresa

------------------------------------------------------------------------

# Tecnologias Utilizadas

## Backend

-   Java 17
-   Spring Boot
-   Spring Security
-   Spring Data JPA
-   Hibernate
-   Maven

## Segurança

-   JWT (JSON Web Token)
-   BCrypt Password Encoder
-   Controle de permissões com Roles e Permissions

## Banco de Dados

-   PostgreSQL
-   JPA / Hibernate

## Armazenamento de Imagens

-   AWS S3

## Outras Bibliotecas

-   Lombok
-   Jakarta Persistence
-   AWS SDK

------------------------------------------------------------------------

# Arquitetura do Projeto

O projeto segue uma arquitetura baseada em camadas:

    Controller → Service → Repository → Database

### Controller

Responsável por receber requisições HTTP.

### Service

Contém a lógica de negócio da aplicação.

### Repository

Responsável pela comunicação com o banco de dados.

### DTO

Objetos utilizados para transporte de dados entre camadas.

### Model

Entidades que representam as tabelas do banco.

------------------------------------------------------------------------

# Estrutura do Projeto

Principais módulos:

## Usuários

Gerenciamento de usuários do sistema.

-   criação de usuário
-   autenticação
-   controle de permissões
-   roles

## Clientes

Representa clientes da loja.

-   cadastro
-   login
-   atualização
-   desativação

## Produtos

Gerenciamento completo de produtos.

-   cadastro
-   atualização
-   remoção
-   busca
-   controle de estoque

## Categorias

Organização de produtos em categorias.

## Carrinho

Sistema de carrinho de compras.

-   adicionar itens
-   remover itens
-   visualizar carrinho

## Checkout

Validação final antes da criação do pedido.

## Pedidos

Sistema de pedidos da loja.

-   criação de pedido
-   atualização de status
-   cancelamento

## Empresa

Dados da empresa que utiliza o sistema.

## Site

Configuração visual e institucional do site.

------------------------------------------------------------------------

# Segurança

A aplicação utiliza **Spring Security + JWT**.

Fluxo de autenticação:

1.  Usuário faz login
2.  API gera token JWT
3.  Token é enviado nas próximas requisições
4.  Filtro JWT valida o token

Controle de acesso feito com:

    @PreAuthorize

Exemplo:

    @PreAuthorize("hasAuthority('CREATE_PRODUCT')")

------------------------------------------------------------------------

# Sistema de Permissões

Estrutura:

    User
     └── Role
          └── Permissions

Exemplo:

    ADMIN
     ├── CREATE_PRODUCT
     ├── UPDATE_PRODUCT
     ├── DELETE_PRODUCT
     └── VIEW_USERS

------------------------------------------------------------------------

# Upload de Imagens

O sistema integra com **AWS S3** para armazenamento de imagens.

Funcionalidades:

-   upload
-   atualização
-   exclusão
-   listagem

Isso permite escalar a aplicação para produção.

------------------------------------------------------------------------

# Sistema de Carrinho

O carrinho permite:

-   adicionar produtos
-   alterar quantidade
-   remover itens
-   calcular total

Estrutura:

    Cart
     └── CartItem
           └── Product

------------------------------------------------------------------------

# Sistema de Pedidos

Quando o pedido é criado:

1.  O carrinho é validado
2.  O estoque é atualizado
3.  O pedido é salvo
4.  O carrinho é desativado

Status possíveis:

    CREATED
    CONFIRMED
    SHIPPED
    DELIVERED
    CANCELLED

------------------------------------------------------------------------

# Principais Desafios do Projeto

Durante o desenvolvimento alguns desafios importantes surgiram:

## Segurança

Implementar autenticação com JWT e controle de permissões foi uma parte
complexa.

## Estrutura de permissões

Criar um sistema flexível de:

-   roles
-   permissions

## Upload de arquivos

Integração com AWS S3 exigiu configuração correta de:

-   bucket
-   permissões
-   URLs públicas

## Organização da arquitetura

Garantir separação correta entre:

-   DTO
-   entidade
-   service

## Fluxo de pedidos

Controlar:

-   carrinho
-   estoque
-   criação de pedido

de forma consistente.

------------------------------------------------------------------------

# Melhorias Futuras

Algumas melhorias planejadas:

-   integração com gateway de pagamento
-   sistema de frete
-   sistema de avaliações de produtos
-   sistema de cupons
-   painel administrativo
-   frontend com React ou Next.js

------------------------------------------------------------------------

# Aprendizados

Este projeto ajudou a consolidar conhecimentos importantes:

-   arquitetura de APIs REST
-   Spring Security
-   JWT
-   modelagem de banco de dados
-   boas práticas de backend
-   integração com serviços externos

------------------------------------------------------------------------
# Backend Developer

GitHub:

https://github.com/Rian-dev-cod

Docker Hub:

https://hub.docker.com/r/riancostajava/ecommerce-api

