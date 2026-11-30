# Meu IMC

**Aplicativo Android para cálculo e acompanhamento do Índice de Massa Corporal**

Centro Universitário 7 de Setembro — UNI7
Curso: Sistemas de Informação
Disciplina: Códigos de Alta Performance
Avaliação: AV2 — 2026.2

---

## 1. Sobre o projeto

O **Meu IMC** é uma aplicação mobile desenvolvida nativamente para Android, utilizando Kotlin e Jetpack Compose, destinada ao cálculo e acompanhamento do Índice de Massa Corporal (IMC) em adultos.

A aplicação permite calcular o IMC, identificar sua classificação, armazenar registros localmente e acompanhar a evolução dos resultados por meio de uma representação gráfica. Também disponibiliza notificações periódicas de bem-estar, executadas em segundo plano.

O projeto foi desenvolvido com foco na separação de responsabilidades, persistência de dados, processamento assíncrono, usabilidade e organização do código-fonte, aplicando os conceitos abordados na disciplina de Códigos de Alta Performance.

## 2. Equipe e responsabilidades

| Integrante                   | Matrícula | Responsabilidade                                 |
| ---------------------------- | --------- | ------------------------------------------------ |
| Ana Karolina Braúna da Silva | 56054616  | Quality Assurance (QA)                           |
| Julia Carvalho Duran         | 56054513  | Desenvolvimento Mobile e Arquitetura de Software |
| Marina Carneiro Pontes       | 56054264  | Documentação Técnica e Gestão de Requisitos      |

### Ana Karolina Braúna da Silva

**E-mail:** [56054616@sempreuni7.com.br](mailto:56054616@sempreuni7.com.br)

Responsabilidades:

- Validação dos requisitos funcionais.
- Execução e revisão dos cenários de testes.
- Identificação e registro de inconsistências.
- Validação da usabilidade da aplicação.

### Julia Carvalho Duran

**E-mail:** [56054513@sempreuni7.com.br](mailto:56054513@sempreuni7.com.br)

Responsabilidades:

- Desenvolvimento e implementação integral da aplicação.
- Definição da arquitetura de software.
- Implementação das regras de negócio.
- Desenvolvimento das interfaces e identidade visual.
- Implementação da persistência de dados.
- Configuração das tarefas em segundo plano.
- Implementação dos testes unitários.
- Versionamento e manutenção do código-fonte.

### Marina Carneiro Pontes

**E-mail:** [56054264@sempreuni7.com.br](mailto:56054264@sempreuni7.com.br)

Responsabilidades:

- Organização da documentação técnica.
- Levantamento e acompanhamento dos requisitos acadêmicos.
- Organização das evidências de validação.
- Conferência dos critérios de avaliação.
- Organização e conferência dos materiais para entrega acadêmica.
## 3. Funcionalidades

### Calculadora de IMC

- Entrada de peso em quilogramas.
- Entrada de altura em metros.
- Suporte a valores decimais com vírgula ou ponto.
- Cálculo automático do Índice de Massa Corporal.
- Classificação do resultado.
- Indicador visual da faixa de IMC.
- Validação das informações inseridas.
- Salvamento do resultado no histórico.

### Histórico e evolução

- Armazenamento local dos registros.
- Consulta do último IMC registrado.
- Gráfico de evolução dos resultados.
- Exibição de peso, altura, IMC, classificação, data e horário.
- Ordenação cronológica dos registros.
- Exclusão individual com confirmação.
- Persistência das informações após o encerramento da aplicação.

### Notificações e processamento em segundo plano

- Lembretes periódicos de bem-estar.
- Agendamento com intervalo de sete dias.
- Ativação e desativação pelo usuário.
- Execução de notificação demonstrativa.
- Gerenciamento das permissões de notificação.
- Controle de duplicidade das tarefas periódicas.
- Processamento independente da interface.

## 4. Tecnologias utilizadas

| Tecnologia         | Finalidade                                 |
| ------------------ | ------------------------------------------ |
| Kotlin             | Linguagem de programação                   |
| Jetpack Compose    | Desenvolvimento da interface               |
| Material Design 3  | Componentes visuais e usabilidade          |
| MVVM               | Arquitetura de software                    |
| Room               | Camada de persistência de dados            |
| SQLite             | Banco de dados local                       |
| WorkManager        | Gerenciamento de tarefas em segundo plano  |
| Kotlin Coroutines  | Processamento assíncrono                   |
| StateFlow          | Gerenciamento reativo de estados           |
| Navigation Compose | Navegação entre telas                      |
| JUnit              | Testes unitários                           |
| Gradle             | Gerenciamento de dependências e compilação |
| Android Studio     | Ambiente de desenvolvimento                |
| Git e GitHub       | Controle de versão                         |

## 5. Arquitetura de software

A aplicação utiliza o padrão arquitetural **MVVM (Model-View-ViewModel)**, associado à separação das responsabilidades em camadas.

| Camada     | Responsabilidade                                           |
| ---------- | ---------------------------------------------------------- |
| UI         | Apresentação das informações e interação com o usuário     |
| ViewModel  | Gerenciamento de estados e coordenação das operações       |
| Domain     | Regras de negócio, cálculo e classificação do IMC          |
| Data       | Persistência e acesso aos dados                            |
| Repository | Intermediação entre o ViewModel e a camada de persistência |
| Worker     | Execução de tarefas em segundo plano                       |

A comunicação entre as camadas reduz o acoplamento, facilita a manutenção e permite a realização de testes independentes da interface.

### Fluxo de comunicação

```text
Interface — Jetpack Compose
            |
            v
        ViewModel
         /     \
        v       v
     Domain   Repository
                 |
                 v
                DAO
                 |
                 v
           Room / SQLite
```

O gerenciamento das notificações é realizado pelo WorkManager, independentemente do fluxo principal de cálculo e persistência.

## 6. Estrutura do projeto

```text
CalculadoraAV2/
├── app/
│   └── src/
│       ├── main/
│       │   ├── java/com/juliaduran/calculadoraav2/
│       │   │   ├── data/
│       │   │   │   ├── local/
│       │   │   │   └── repository/
│       │   │   ├── domain/
│       │   │   ├── ui/
│       │   │   │   ├── screens/
│       │   │   │   └── theme/
│       │   │   ├── viewmodel/
│       │   │   ├── worker/
│       │   │   └── MainActivity.kt
│       │   ├── res/
│       │   └── AndroidManifest.xml
│       └── test/
├── docs/
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## 7. Persistência de dados

A persistência é implementada utilizando a biblioteca Room, responsável pela comunicação com o banco de dados SQLite.

**Banco de dados:** `bmi.db`

**Tabela principal:** `measurements`

A estrutura armazena as seguintes informações:

| Atributo  | Descrição                          |
| --------- | ---------------------------------- |
| id        | Identificador do registro          |
| weight    | Peso informado                     |
| height    | Altura armazenada                  |
| bmi       | Índice de Massa Corporal calculado |
| createdAt | Data e horário de criação          |

### Operações implementadas

- **DDL:** definição da estrutura do banco por meio das entidades Room.
- **INSERT:** inserção de novos registros.
- **SELECT:** consulta e listagem do histórico.
- **DELETE:** exclusão individual de registros.

As operações de acesso aos dados são organizadas por meio de DAO e Repository, utilizando recursos assíncronos para evitar o bloqueio da interface.

## 8. Processamento assíncrono e desempenho

O projeto aplica estratégias de organização e execução de código voltadas à responsividade da aplicação.

### Kotlin Coroutines

Utilizadas para operações assíncronas, incluindo o armazenamento e a exclusão de registros, evitando o bloqueio da thread principal.

### StateFlow

Responsável pela comunicação reativa entre o ViewModel e a interface, permitindo que as telas sejam atualizadas de acordo com as alterações de estado.

### LazyColumn

Utilizada na apresentação do histórico, permitindo a composição sob demanda dos elementos da listagem.

### WorkManager

Responsável pelo agendamento e gerenciamento das notificações periódicas.

A implementação utiliza:

- `CoroutineWorker`;
- `PeriodicWorkRequestBuilder`;
- `OneTimeWorkRequestBuilder`;
- `ExistingPeriodicWorkPolicy.KEEP`;
- `cancelUniqueWork`.

O lembrete possui intervalo configurado de sete dias, respeitando as políticas de execução em segundo plano do sistema Android.

A aplicação não depende de uma API externa ou conexão com a internet para realizar suas funcionalidades principais.

## 9. Interface e identidade visual

A interface foi desenvolvida utilizando Jetpack Compose e Material Design 3, com foco em clareza, consistência visual e facilidade de navegação.

### Identidade visual

- Nome: Meu IMC.
- Tipografia: Inter.
- Paleta de cores: vinho, rosé, creme e verde suave.
- Ícone personalizado inspirado em uma balança.
- Componentes com cantos arredondados.
- Navegação inferior entre as telas principais.

### Telas da aplicação

| Tela      | Descrição                                                |
| --------- | -------------------------------------------------------- |
| Calcular  | Entrada de dados, cálculo e classificação do IMC         |
| Histórico | Consulta dos registros e gráfico de evolução             |
| Sobre     | Informações sobre o IMC e gerenciamento das notificações |

## 10. Testes e garantia de qualidade

A aplicação foi submetida a testes funcionais, testes unitários e inspeções técnicas realizadas no Android Studio.

| ID   | Cenário de validação                        | Resultado |
| ---- | ------------------------------------------- | --------- |
| CT01 | Cálculo e classificação do IMC              | Aprovado  |
| CT02 | Validação dos campos e altura em metros     | Aprovado  |
| CT03 | Salvamento no histórico                     | Aprovado  |
| CT04 | Persistência após reiniciar a aplicação     | Aprovado  |
| CT05 | Atualização do gráfico de evolução          | Aprovado  |
| CT06 | Exclusão de registros                       | Aprovado  |
| CT07 | Execução dos testes unitários               | Aprovado  |
| CT08 | Execução da notificação demonstrativa       | Aprovado  |
| CT09 | Agendamento de tarefa periódica             | Aprovado  |
| CT10 | Cancelamento da tarefa periódica            | Aprovado  |
| CT11 | Configuração do intervalo semanal no código | Aprovado  |
| CT12 | Exibição do nome e ícone personalizados     | Aprovado  |

### Ferramentas de validação

- Android Emulator.
- Database Inspector.
- Background Task Inspector.
- Gradle.
- JUnit.

O agendamento e o cancelamento das tarefas foram verificados por meio dos estados apresentados pelo Background Task Inspector.

O intervalo semanal foi validado mediante inspeção do código-fonte, sem aguardar a execução real após sete dias.

## 11. Atendimento aos critérios de avaliação

Checklist elaborado com base na rubrica oficial da disciplina de Códigos de Alta Performance.

### 11.1 Arquitetura e estruturação de código — 2,0 pontos

- [x] Separação das responsabilidades em camadas.
- [x] Implementação da arquitetura MVVM.
- [x] Interface isolada das regras de negócio.
- [x] Organização da camada de persistência.
- [x] Utilização de ViewModel e Repository.

### 11.2 Persistência de dados (SQLite) — 2,5 pontos

- [x] Implementação do banco de dados SQLite.
- [x] Definição do esquema de dados (DDL).
- [x] Implementação das operações de manipulação de dados (DML).
- [x] Inserção de registros.
- [x] Consulta e listagem dos registros.
- [x] Exclusão de registros.
- [x] Validação da persistência local.

### 11.3 Integração de rede / segundo plano — 2,5 pontos

- [x] Implementação de processamento assíncrono.
- [x] Utilização de Kotlin Coroutines.
- [x] Implementação de notificações.
- [x] Utilização do WorkManager.
- [x] Agendamento periódico de tarefas.
- [x] Cancelamento de tarefas agendadas.
- [x] Execução demonstrativa de tarefa em segundo plano.

O atendimento a este critério ocorre por meio da implementação de serviços assíncronos e notificações em segundo plano, alternativa prevista na rubrica de avaliação.

### 11.4 Interface, usabilidade e validações — 1,5 pontos

- [x] Telas principais operacionais.
- [x] Fluxo de navegação funcional.
- [x] Validação de entradas vazias.
- [x] Validação de entradas inválidas.
- [x] Tratamento de valores decimais.
- [x] Identidade visual consistente.
- [x] Feedback das operações realizadas.
- [x] Ausência de encerramentos inesperados nos cenários testados.

### 11.5 Apresentação e domínio do código — 1,5 pontos

- [x] Organização do código-fonte.
- [x] Identificação das decisões arquiteturais.
- [x] Identificação dos recursos de processamento assíncrono.
- [x] Validação prática das funcionalidades.



## 12. Requisitos e execução

### Requisitos

- Android Studio.
- JDK 17 ou versão compatível com o Gradle utilizado.
- Android SDK 35.
- Dispositivo físico ou emulador com Android 8.0 (API 26) ou superior.

### Execução

O projeto deve ser aberto no Android Studio a partir do diretório raiz do repositório. Após a sincronização das dependências pelo Gradle, a aplicação pode ser executada em um dispositivo Android ou emulador.

### Compilação

```bash
./gradlew :app:assembleDebug
```

### Testes unitários

```bash
./gradlew :app:testDebugUnitTest
```

As dependências são gerenciadas pelo Gradle e declaradas nos arquivos `build.gradle.kts` do projeto.

## 13. Entrega acadêmica
A entrega do projeto será realizada por meio do Google Classroom, conforme as orientações da disciplina de Códigos de Alta Performance.
- Repositório GitHub contendo o código-fonte.
- Documentação técnica do projeto (README.md).
- Código-fonte organizado e versionado.
- Checklist de atendimento aos critérios de avaliação.
- Registro dos testes e validações realizados.
---

**Meu IMC | Sistemas de Informação — UNI7**

Códigos de Alta Performance — AV2 | 2026.2
