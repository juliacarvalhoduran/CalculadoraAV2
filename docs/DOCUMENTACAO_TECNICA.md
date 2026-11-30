# Calculadora AV2 — documentação técnica
Versão do código: 2.0. Compilação Android ainda não validada.

## Objetivo
Calcular IMC de adultos, guardar registros localmente e oferecer lembretes opcionais. O IMC não substitui avaliação profissional.

## Arquitetura MVVM
```mermaid
flowchart TD
 A[Telas Compose] --> B[BmiViewModel]
 B --> C[Calculations]
 B --> D[BmiRepository]
 D --> E[BmiDao]
 E --> F[(SQLite)]
 F --> E --> D --> B --> A
 G[Sobre / MainActivity] --> H[WorkManager] --> I[ReminderWorker]
```
A interface envia eventos ao ViewModel e observa StateFlow com collectAsStateWithLifecycle. O ViewModel instancia Room e Repository; não há injeção de dependências. O cálculo fica isolado em Kotlin puro.

## Arquivos Kotlin
| Arquivo | Responsabilidade |
|---|---|
| MainActivity.kt | Inicialização, tema, NavHost, permissões e preferência do lembrete |
| CalculatorScreen.kt | Entrada de peso e altura, resultado e ação de salvar |
| HistoryScreen.kt | LazyColumn, confirmação de exclusão e gráfico Canvas dos últimos 10 registros |
| AboutScreen.kt | Fórmula, classificação e controles de lembrete |
| ScreenComponents.kt | Painel, formatação decimal e régua de classificação |
| Theme.kt | Material 3, paleta e fontes provisórias |
| Calculations.kt | parse, bmi e category; validação de números positivos e finitos |
| BmiViewModel.kt | BmiState, StateFlow, cálculo, salvamento e exclusão |
| BmiRepository.kt | Intermedia acesso ao DAO |
| BmiDatabase.kt | Entity, DAO e definição Room no mesmo arquivo |
| ReminderWorker.kt | CoroutineWorker, canal de notificação, agendamento semanal e tarefa única |
| CalculationsTest.kt | Quatro testes JUnit de cálculo, limites e entradas inválidas |

## Persistência
Banco `bmi.db`, versão 1. A entidade gera o esquema SQLite via Room/KSP. Representação conceitual do DDL (não é um script executado manualmente):
```sql
CREATE TABLE measurements (id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, weight REAL NOT NULL, height REAL NOT NULL, bmi REAL NOT NULL, createdAt INTEGER NOT NULL);
```
Peso em kg, altura em cm, createdAt em milissegundos. @Insert e @Delete geram operações DML; @Query usa `SELECT * FROM measurements ORDER BY createdAt DESC, id DESC`. A consulta retorna Flow. Não existe edição de registro nem sincronização remota.

## Cálculo e desempenho
IMC = peso / (altura em metros)². Exemplo: 65 / 1,70² = 22,49. A classificação usa o valor não arredondado. `parse` aceita vírgula decimal, rejeita zero, negativos, texto e valores não finitos. Operações suspend do Room e viewModelScope evitam bloquear a interface; LazyColumn compõe itens conforme necessário; o gráfico limita a série a 10 pontos. Essas são decisões de eficiência, não resultados de benchmark.

## Segundo plano
WorkManager agenda tarefa periódica de 7 dias com atraso inicial de 7 dias; o botão de teste agenda trabalho único independente. Android determina o momento da execução. API 33+ exige permissão de notificações. O estado do lembrete é salvo em SharedPreferences. Não há API REST.

## Rúbrica do professor
| Critério | Pontos máximos | Evidência planejada |
|---|---:|---|
| Arquitetura e Estruturação de Código | 2,0 | Telas, ViewModel, domínio, Repository e DAO |
| Persistência de Dados (SQLite) | 2,5 | Entity/DDL, inserção e listagem após reabrir |
| Integração de Rede / Segundo Plano | 2,5 | Coroutines e WorkManager; a rúbrica admite serviços assíncronos como alternativa à API REST |
| Interface, Usabilidade e Validações | 1,5 | Navegação, campos inválidos e ausência de crashes nos testes |
| Apresentação e Domínio do Código | 1,5 | Demonstração e explicação das decisões |

Fonte: Rúbrica de Avaliação da disciplina Códigos de Alta Performance, fornecida pelo professor. Pontuação não atribuída antecipadamente.

## Pendências
Validar build e testes no Android Studio; incorporar fontes definitivas; verificar contraste, teclado e telas pequenas; testar notificações; publicar GitHub. O gráfico não tem escala temporal proporcional. Não foram definidos limites fisiológicos de entrada além de números positivos e finitos.
