# SCOA — Sistema de Controle Acadêmico

Protótipo acadêmico em **Java e MySQL**, desenvolvido para Engenharia de Software. O recorte desta entrega é o **Módulo Acadêmico**.

**Versão atual: 0.14.1 — preparada em 06/12/2026.** Mantém o módulo acadêmico da v0.14.0 e acrescenta a seleção explícita de banco oficial ou de teste no portal. A regressão da revisão aprovou **212 unitários e 436 integrações**, sem falhas, erros ou ignorados. O aceite dos 12 casos funcionais no Chrome pertence à linha de base v0.14.0, com as ressalvas registradas.

[Documentação](docs/README.md) · [Entrega v0.14](docs/SCOA_Entrega_v0_14.md) · [Matriz acadêmica](docs/SCOA_Matriz_Academica_v0_14.md) · [Evidências reais](docs/testes/publicados/execucao_autor_v0_14/CAPTURAS.md) · [Plano até a entrega de 07/12](docs/SCOA_Plano_Entrega_2026_12_06.md)

[Revisão para a apresentação: execução oficial e arquitetura atual](docs/SCOA_Entrega_Apresentacao_2026_12_07.md) · [Regressão da v0.14.1](docs/testes/publicados/execucao_codex_v0_14_1/RESULTADOS.md)

## Percursos disponíveis

| Frente | Comportamento do protótipo |
| --- | --- |
| Identidade e acesso | Uma conta por pessoa, múltiplos vínculos acadêmicos legítimos e concessões técnicas separadas; perfis, revogação, atividade e proteção do último administrador. |
| Base acadêmica | Alunos, professores, cursos, disciplinas, pré-requisitos, currículos, períodos, turmas, salas e horários. |
| Matrícula e planejamento | Ingresso, histórico, duas fases de inscrição, elegibilidade, vagas, plano institucional versionado e rematrícula em lote. Inscrição exige confirmação separada. |
| Diário e resultados | Tempos de 50 minutos, pauta/conteúdo, P1/P2/PF, notas e chamadas, chegada simulada deduplicada, fechamento e retificação com decisão da coordenação. |
| Transferências e reconhecimentos | Mudança efetiva de vínculo, preservação da origem e da conta, cancelamento no prazo, biblioteca impeditiva e equivalências com histórico. |
| Gestão | Coordenador por curso; gestor em todos os cursos. Metas, prazos, avaliações, auditoria do diário e acompanhamento discente. |
| Atendimento e relatórios | Documentos solicitados/atendidos, manifestações, histórico e plano próprios, Censo/ENADE demonstrativos e arquivos PDF/XLSX arquivados. |
| Regras acadêmicas | Versões imutáveis e seleção explícita somente para períodos futuros, sem recalcular resultados anteriores. |

A [documentação das evidências](docs/testes/publicados/execucao_autor_v0_14/CAPTURAS.md) registra a seleção revisada; os originais e as imagens desta rodada permanecem no acervo privado.

## Validação

| Evidência | Resultado |
| --- | --- |
| Regressão final Codex, 06/12/2026 | 206 unitários + 436 integrações; BUILD SUCCESS; zero falhas, erros ou ignorados. |
| Revisão v0.14.1, 06/12/2026 | 212 unitários + 436 integrações; BUILD SUCCESS em 02:52 min; seis novos testes da seleção de ambiente. |
| Rodada funcional do autor | 12 casos declarados concluídos, somente Chrome. B ficou MANUAL por plano ausente; o caso de plano válido sem oferta passou automaticamente. |
| Exportações e recuperação | Oito downloads conferem com os arquivos arquivados; snapshot final restaurado em cópia e conferido. |

[Regressão por classe](docs/testes/publicados/execucao_codex_v0_14/RESULTADOS.md) · [Relatório do autor e ressalvas](docs/testes/publicados/execucao_autor_v0_14/RELATORIO.md) · [Evolução por versão](CHANGELOG.md)

## Executar e desenvolver

Requisitos verificados: **JDK 25.0.1**, **Maven 3.9.11** pelo wrapper e **MySQL 8.0.46**. O portal escuta em `127.0.0.1` e não aplica migrações ao iniciar. O padrão continua sendo `SCOA_AMBIENTE=TESTE`, com URL explícita para `scoa_java_teste`. O banco `scoa` exige `SCOA_AMBIENTE=OFICIAL` e URL correspondente; o catálogo real da conexão é conferido antes de autenticar. [Configuração e preparação oficial](docs/SCOA_Entrega_Apresentacao_2026_12_07.md). Credenciais permanecem locais.

Abra o projeto Maven no IntelliJ e siga a configuração documentada do portal ou do console. O POM produz `target/scoa-0.14.1.jar`, com dependências externas declaradas; ele não é apresentado como executável autocontido. Para a conferência automatizada, utilize o wrapper e o perfil `mysql-it` em uma instância de teste própria, conforme [a documentação](docs/README.md). Os testes de integração continuam separados do banco oficial.

## Alcance e próximos passos

O fechamento é do recorte acadêmico do protótipo, com 28 requisitos funcionais e 30 casos de uso rastreados. Equipamento de presença é fictício; documentos e relatórios MEC não têm assinatura, formato ou envio oficial. Outros módulos, implantação institucional, carga máxima e disponibilidade não estão concluídos por esta entrega. O aceite do autor não cobre outro navegador nem tela estreita.

A próxima iteração prioriza o pacote da entrega de **07/12/2026**, demonstração reproduzível, cobertura complementar e ajustes de usabilidade. Word editável, guias, configurações, credenciais e evidências brutas permanecem privados.
