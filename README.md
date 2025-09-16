# 📍 Consulta de CEP — Spring Boot + Thymeleaf

Aplicação web simples que permite consultar endereços a partir de um CEP, 
utilizando a API pública do [ViaCEP](https://viacep.com.br). 
O sistema consome os dados via HTTP e exibe as informações de forma dinâmica na interface.
Optou por escrever manualmente classe, anotações, construtores, métodos e injeção de dependencia, 
para reforçar o domínio da linguagem e aplicar boas práticas de encapsulamento.
Tratamento de erros com try-catch: utilizado para capturar falhas na comunicação com a API ViaCEP 
e garantir uma resposta amigável ao usuário.

---

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot **
- **Thymeleaf**
- **RestTemplate**
- **Maven**
- **HTML5**
- **CSS**
- **ViaCEP API**


## 🧠 Funcionalidades

- Consultar endereço via CEP
- Validação de CEP e exibição de mensagens de erro
- Interface responsiva com rodapé fixo
- Integração com API externa (ViaCEP)
- Ano atual exibido dinamicamente
- Tratamento de exceções com `try-catch` para garantir robustez
- Implementação manual de getters, setters e construtores para consolidar boas práticas em Java

---




