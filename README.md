# Calculadora AV2
Aplicativo Android em Kotlin, Compose, MVVM, Room/SQLite, StateFlow, Navigation Compose e WorkManager.

## Executar
1. Extraia o ZIP e abra a pasta CalculadoraAV2 no Android Studio.
2. Use Gradle JDK 17 e instale Android SDK 35 pelo SDK Manager. Aguarde o Gradle Sync (internet necessária para dependências).
3. Se necessário no Mac: `chmod +x gradlew`.
4. Execute `./gradlew :app:assembleDebug :app:testDebugUnitTest` e depois Run no emulador ou Android físico API 26+.

## Demonstração
Calcule 65 kg / 170 cm (22,49), salve, abra histórico, feche e reabra o app, exclua o registro. Teste campos vazios, zero, texto e vírgula decimal. Em Sobre, habilite o lembrete e autorize notificações. O WorkManager agenda trabalho periódico semanal, sem horário exato; para demonstrar rapidamente, use Background Task Inspector para executar o worker quando disponível. Não é uma API REST.

## Arquitetura
MainActivity e telas Compose observam StateFlow do ViewModel. Calculations isola cálculo e classificação. Repository acessa DAO Room, que usa SQLite e operações suspend. WorkManager executa lembrete em segundo plano. Histórico é local e não é enviado a servidores.

## Limitações
Build Android ainda não validado. Tipografia usa serif/sans do sistema provisoriamente; Playfair Display/Poppins ainda não incluídas. Ícone padrão provisório. Não há API REST; validar aceitação do WorkManager na rubrica. Notificações dependem de permissão e políticas do Android. O gráfico usa os últimos 10 registros, sem escala temporal proporcional. IMC é indicador de triagem para adultos.

## Versão 2.0
- Telas separadas em CalculatorScreen, HistoryScreen e AboutScreen; componentes compartilhados em ScreenComponents.
- Ícones Material na navegação; régua de seis categorias no resultado; linhas de referência no gráfico.
- Em Sobre, use **Testar notificação** para enfileirar uma tarefa única WorkManager. O Android decide quando executá-la; não altera o agendamento semanal. Autorize notificações quando solicitado.
- Tipografia serifada e sans-serif refinada, ainda provisória. Para incorporar Playfair Display e Poppins, obtenha os arquivos licenciados diretamente dos respectivos projetos oficiais e configure FontFamily no Theme.kt.
- Compilação e testes de interface ainda pendentes no Android Studio.

## Documentação complementar
- [Arquitetura e critérios da AV2](docs/DOCUMENTACAO_TECNICA.md)
- [Plano de testes](docs/PLANO_DE_TESTES.md)
- [Roteiro de apresentação](docs/ROTEIRO_APRESENTACAO.md)

Dependências principais: Compose BOM 2024.10.01, Lifecycle 2.8.7, Navigation 2.8.4, Room 2.6.1, WorkManager 2.10.0 e JUnit 4.13.2. No Windows, use `gradlew.bat :app:assembleDebug :app:testDebugUnitTest`.

## Versão 4.0
- Tipografia centralizada em Type.kt, com suporte a fontes locais e fallback do sistema.
- Proteção contra novo salvamento ao recalcular sem alterar os campos; tratamento de falha na consulta do histórico; estado do pedido de notificação preservado na recriação da Activity.
- Fontes oficiais ainda não incluídas: veja [instruções de instalação](docs/FONTES.md).
- Build Android e testes JUnit ainda pendentes.
