# Plano de testes — Calculadora AV2
Todos os cenários estão pendentes de execução Android. Registrar dispositivo, API, versão do app, data e evidências. Usar dados fictícios.

| ID | Procedimento | Resultado esperado | Status |
|---|---|---|---|
| CT01 | Calcular 65 kg / 170 cm | 22,49; Faixa adequada | Pendente |
| CT02 | 45 / 170 | 15,57; Abaixo do peso | Pendente |
| CT03 | 80 / 170 | 27,68; Sobrepeso | Pendente |
| CT04 | 100 / 170 | 34,60; Obesidade grau I | Pendente |
| CT05 | Calcular com campos vazios | Mensagem de validação; sem crash | Pendente |
| CT06 | Altura zero | Cálculo rejeitado | Pendente |
| CT07 | Peso negativo | Cálculo rejeitado | Pendente |
| CT08 | 65,5 / 170 | 22,66; aceita vírgula | Pendente |
| CT09 | Colar texto inválido | Cálculo rejeitado | Pendente |
| CT10 | Salvar resultado e abrir histórico | Registro exibido com peso, altura, IMC e data | Pendente |
| CT11 | Tentar salvar novamente sem recalcular | Botão desabilitado | Pendente |
| CT12 | Fechar e reabrir app | Histórico preservado | Pendente |
| CT13 | Excluir e cancelar confirmação | Registro preservado | Pendente |
| CT14 | Excluir e confirmar | Registro removido; permanece removido após reabrir | Pendente |
| CT15 | Salvar três resultados diferentes | Gráfico e último registro atualizados | Pendente |
| CT16 | Navegar entre as três telas | Sem crash | Pendente |
| CT17 | Ativar lembrete e conceder permissão | Trabalho periódico agendado | Pendente |
| CT18 | Desativar lembrete | Trabalho periódico cancelado | Pendente |
| CT19 | Testar notificação com permissão | Trabalho único executa e notificação aparece quando Android permitir | Pendente |
| CT20 | Negar permissão em API 33+ | App continua funcional | Pendente |
| CT21 | Usar tela pequena e teclado aberto | Campos e botão acessíveis por rolagem | Pendente |
| CT22 | Editar peso após calcular | Resultado anterior invalidado | Pendente |
| CT23 | Executar testes JUnit | Quatro métodos de teste aprovados | Pendente |

## Evidências
Capturar resultado, histórico após reabertura, exclusão, notificação, Background Task Inspector e relatório JUnit. Não publicar dados pessoais.

## Registro de defeito
ID / cenário / ambiente / passos / esperado / obtido / evidência / severidade / situação.

## Critério de saída
Build bem-sucedido, testes essenciais aprovados, nenhum crash bloqueante e demonstração de persistência e segundo plano. Notificação pode sofrer atraso do sistema; verificar estado do worker antes de concluir falha.
