# SoftControl - Sistema de Gestão Comercial

## Status do Projeto
🚧 Em desenvolvimento (Versão 1.0 - Integração Desktop e Banco de Dados concluída)

## Tecnologias Aplicadas
* **Linguagem de Programação:** Java (JDK)
* **Interface Gráfica:** Java Swing (`JFrame Form`)
* **IDE de Desenvolvimento:** Apache NetBeans
* **Banco de Dados:** MySQL e MySQL Workbench
* **Conexão com Banco:** JDBC (`mysql-connector-j`)
* **Prototipagem UI/UX:** Figma
* **Modelagem UML:** Diagrams.net (Draw.io)
* **Versionamento:** Git e GitHub

## Time de Desenvolvedores
* **Gleidson Luciano** – Desenvolvedor Full Stack Desktop e Modelagem de Banco de Dados

## Objetivo do Software
O **SoftControl** é uma aplicação desktop desenvolvida para automatizar e organizar a rotina operacional de pequenas e médias empresas. O sistema substitui controles manuais em cadernos por um ambiente digital seguro, centralizando o cadastro de fornecedores, produtos e clientes, além de agilizar o registro de vendas com baixa automática de estoque e consultas rápidas.

## Funcionalidades do Sistema (Requisitos)
* **RF01 – Autenticação de Usuário:** Controle de acesso restrito ao administrador por meio de login e senha validados no banco de dados.
* **RF02 – Cadastro de Produtos:** Registro, listagem e gerenciamento de mercadorias com código, categoria, preço e saldo inicial.
* **RF03 – Cadastro de Fornecedores:** Gerenciamento completo de empresas parceiras (razão social, CNPJ, contato e endereço).
* **RF04 – Cadastro de Clientes:** Registro e manutenção da base de clientes (pessoa física ou jurídica).
* **RF05 – Registro de Pedidos:** Associação de clientes a pedidos com inclusão dinâmica de múltiplos itens e cálculo automático do valor total.
* **RF06 – Controle Automático de Estoque:** Atualização imediata do saldo de produtos no banco de dados após a finalização de vendas, bloqueando pedidos com estoque insuficiente.
* **RF07 – Sistema de Busca:** Filtros dinâmicos por nome, código ou documento (CPF/CNPJ) nas telas de listagem.
* **RF08 – Visão Geral (Dashboard):** Painel inicial com indicadores quantitativos em tempo real de produtos, clientes e pedidos registrados.
