# Roteiro de apresentação — 4 a 5 minutos
Apresentação prevista: 02/12/2026. Ensaiar somente após validar o aplicativo. Vídeo de 3 a 5 minutos é alternativa prevista na rúbrica em caso de problema técnico.

| Tempo | Demonstração e fala sugerida |
|---|---|
| 0:00–0:30 | Desenvolvi uma calculadora de IMC para Android em Kotlin e Jetpack Compose, com histórico local e lembrete opcional. |
| 0:30–1:10 | Mostrar pastas e explicar MVVM: telas exibem dados, ViewModel controla estado, Calculations isola a fórmula e Repository acessa Room. |
| 1:10–1:55 | Calcular 65 kg e 170 cm; mostrar 22,49 e classificação. Testar campo vazio ou zero e explicar toDoubleOrNull. |
| 1:55–2:50 | Salvar, abrir histórico, mostrar persistência após reabrir e excluir com confirmação. Mostrar BmiDatabase.kt, Entity e DAO. |
| 2:50–3:40 | Mostrar viewModelScope, Flow e funções suspend. Em Sobre, testar notificação e explicar WorkManager. Se houver atraso, mostrar estado do trabalho no inspector. |
| 3:40–4:20 | Mostrar testes JUnit, LazyColumn e limite de 10 pontos no gráfico. Concluir com README e GitHub. |

## Perguntas para estudar
**Por que MVVM?** Separa apresentação, estado e acesso a dados, facilitando manutenção e testes.

**Room é SQLite?** Room é uma biblioteca de abstração sobre SQLite. Entity define a tabela; DAO define operações; Database configura o banco.

**Por que StateFlow?** Mantém estado observável; Compose atualiza a interface quando os valores mudam.

**Por que Coroutines?** Permitem suspender operações sem bloquear a thread de interface. Room fornece suporte a funções suspend.

**Por que WorkManager?** Agenda trabalho persistente em segundo plano. Não garante execução em horário exato.

**Por que não usar API REST?** O app funciona localmente; a rúbrica permite serviços assíncronos/notificações como alternativa.

**Como evita entrada inválida?** parse converte vírgula, usa toDoubleOrNull e verifica se o número é positivo e finito. bmi também valida seus argumentos.

**O que acontece se fechar o app?** Os registros salvos permanecem no SQLite. O formulário em memória pode ser perdido após encerramento do processo.

**Onde está a alta performance?** Operações assíncronas, lista preguiçosa e gráfico limitado. Não alegar ganho percentual sem medição.

## Antes de apresentar
Confirmar build, emulador, testes, permissões, repositório acessível e README. Gravar demonstração real como contingência. Não afirmar que testes passaram antes de executá-los.
