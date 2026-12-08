# Sistema de Gerenciamento de Biblioteca — Padrões de Projeto em Java

Projeto em Java desenvolvido para consolidar conceitos de Programação Orientada a Objetos (POO), princípios **SOLID** (com foco em Inversão de Dependência e Princípio Aberto/Fechado) e a aplicação prática dos padrões de projeto **Mediator**, **Decorator** e **Strategy**.

## Arquitetura e Padrões Aplicados

O sistema simula o fluxo de empréstimo, renovação e devolução de itens de acervo (livros, revistas e enciclopédias) para diferentes perfis de usuários, desacoplando regras de negócio, comunicação e canais de notificação:

* **Mediator (`BibliotecaMediator` / `SistemaBibliotecaMediator`):** Centraliza toda a lógica de validação e coordenação entre `Usuario`, `ItemEmprestavel` e `Emprestimo`. Evita que os objetos precisem conhecer o estado interno uns dos outros para realizar operações de aluguel, renovação ou devolução.
* **Decorator (`NotificacaoDecorator`):** Permite compor canais de notificação dinamicamente em tempo de execução sobre uma interface base (`ServicoNotificacao`). É possível combinar envios via Console ou E-mail com decoradores de **SMS**, **WhatsApp** e **Log de Auditoria** sem criar subclasses rígidas para cada combinação.
* **Strategy (`EstrategiaPrazo`):** Encapsula as políticas de cálculo de dias de devolução (`PrazoPadraoAluno`, `PrazoPadraoProfessor`, `PrazoFeriasOuPesquisa`) em classes intercambiáveis. Permite alterar o prazo de um usuário em tempo de execução sem modificar sua hierarquia de herança.
* **Polimorfismo e Segregação de Interfaces:** Uso das interfaces `ItemAcervo`, `ItemEmprestavel` e `Imprimivel` para garantir que itens de consulta local (como `Enciclopedia`) não exponham métodos de empréstimo indevidamente.

## Estrutura do Projeto

```text
src/biblioteca/
├── Principal.java                        # Ponto de entrada e simulação dos fluxos
├── BibliotecaMediator.java               # Interface do Mediador
├── SistemaBibliotecaMediator.java        # Coordenação central de empréstimos e devoluções
├── Usuario.java                          # Classe base abstrata (Contexto do Strategy)
├── Aluno.java                            # Subclasse de usuário (matrícula)
├── Professor.java                        # Subclasse de usuário (departamento)
├── EstrategiaPrazo.java                  # Interface Strategy para cálculo de prazos
├── PrazoPadraoAluno.java                 # Estratégia concreta (7 dias)
├── PrazoPadraoProfessor.java             # Estratégia concreta (15 dias)
├── PrazoFeriasOuPesquisa.java            # Estratégia concreta estendida (30 dias)
├── Emprestimo.java                       # Entidade de vínculo entre usuário e item
├── ItemAcervo.java                       # Interface base de itens da biblioteca
├── ItemEmprestavel.java                  # Contrato para itens disponíveis para aluguel
├── Imprimivel.java                       # Contrato para exibição formatada no console
├── Livro.java                            # Item emprestável
├── Revista.java                          # Item emprestável
├── Enciclopedia.java                     # Item apenas para consulta local
├── ServicoNotificacao.java               # Interface base de notificação (DIP)
├── NotificacaoConsole.java               # Implementação concreta via console
├── NotificacaoEmail.java                 # Implementação concreta via e-mail
├── NotificacaoDecorator.java             # Classe base abstrata do padrão Decorator
├── NotificacaoSMSDecorator.java          # Decorador de envio de SMS
├── NotificacaoWhatsAppDecorator.java     # Decorador de envio de WhatsApp
└── NotificacaoLogDecorator.java          # Decorador de auditoria com timestamp