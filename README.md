# Documentação do Site de Remédios

Bem-vindo à documentação do projeto!  
Este site tem como objetivo **gerenciar a marcação de remédios**, permitindo que o usuário registre quando tomou um remédio, agende lembretes por e-mail e acompanhe relatórios de consumo.

---

## 📌 Funcionalidades

### 1. Remédios
- Deve existir um **endpoint GET** que retorna o nome de todos os remédios cadastrados.  
- Permite que o front-end sempre consiga obter a lista atual de remédios disponíveis.

---

### 2. Relatórios
- Quando o usuário marcar que **tomou um remédio**, o nome do remédio deve ser enviado para o **endpoint POST**.  
- A **data e hora** do registro devem ser capturadas no **service** e enviadas para o banco de dados automaticamente.  
- O relatório deve armazenar:
  - Nome do remédio
  - Data
  - Hora do registro

---

### 3. Datas de envio para Email
- O usuário pode escolher um ou mais remédios cadastrados e definir datas e horários para receber **e-mails de lembrete**.  
- Funcionalidades:
  - Visualizar os lembretes agendados (datas e remédios)
  - Deletar lembretes caso não queira receber ou tenha cadastrado incorretamente

---

### 4. Usuário
- Cadastro de usuário com **e-mail** e **senha**.  
- Regras de senha:
  - Deve conter pelo menos **uma letra maiúscula**
  - Ter no mínimo **10 caracteres**

---

### 5. Tratamento de Exceptions
- Implementação de um **GlobalExceptionHandler** para centralizar o tratamento de exceptions personalizadas.  
- Possíveis erros:
  - **EmailJáExisteException** → quando o usuário tentar cadastrar um e-mail que já está registrado no sistema.

---

## 🎯 Objetivo do Sistema
O sistema permite que o usuário:  
1. Escolha um remédio da lista.  
2. Marque uma ou mais datas e horários para tomar o remédio.  
3. Receba **e-mails de lembrete** nos horários agendados.  
4. Registre no relatório quando tomou o remédio, incluindo:
   - Nome do remédio
   - Data
   - Hora  

O objetivo é facilitar o controle de medicação do usuário, garantindo que ele receba lembretes e consiga acompanhar seu histórico de forma organizada.

---

## 🔧 Tecnologias e Boas Práticas
- Backend em **Java / Spring Boot**
- Banco de dados para armazenar usuários, remédios, datas de lembrete e relatórios
- Uso de **GlobalExceptionHandler** para tratamento centralizado de erros
- **Validação de senha e e-mail**
- Endpoints RESTful para integração com front-end

---

## 📬 Funcionalidades Futuras (opcional)
- Dashboard visual dos remédios tomados
- Notificações via aplicativo móvel
- Relatórios exportáveis em PDF ou Excel
