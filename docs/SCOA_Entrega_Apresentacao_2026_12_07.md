# SCOA 0.14.1 — arquitetura atual e preparação da apresentação

Esta revisão mantém as funcionalidades acadêmicas da v0.14.0 e permite selecionar explicitamente o banco do portal. Não amplia as regras de negócio nem implementa outros módulos. A preparação local oficial foi solicitada pelo autor para a apresentação de 07/12/2026.

## Configuração do portal

| Variável | Ambiente de teste | Ambiente oficial |
| --- | --- | --- |
| `SCOA_AMBIENTE` | `TESTE` (padrão quando ausente) | `OFICIAL` (obrigatório) |
| `SCOA_DB_URL` | URL JDBC explícita para `scoa_java_teste` | URL JDBC explícita para `scoa` |
| `SCOA_DB_USUARIO` | Usuário local da instância de teste | Usuário local autorizado no banco oficial |
| `SCOA_DB_SENHA` | Credencial local, fora do Git | Credencial local, fora do Git |
| `SCOA_HTTP_PORT` | Porta local; padrão 8080 | Porta local; padrão 8080 |

Exemplo de URL oficial: `jdbc:mysql://127.0.0.1:3306/scoa`. Iniciar `ScoaAplicacao --web` ou `br.edu.cefetmg.scoa.web.PortalAcademico` com o classpath das dependências Maven. O JAR não reúne as dependências num único executável.

Uma URL para `scoa` com ambiente ausente/TESTE é recusada. Uma URL de teste com OFICIAL também é recusada. Além da configuração, o portal verifica `Connection.getCatalog()` antes de autenticar, mantendo cada sessão no banco selecionado. A autorização acadêmica e as regras permanecem as mesmas.

## Preparar um banco existente

1. Inventariar versão, tabelas, colunas e registros, preservando backup completo.
2. Conferir qual evolução já foi aplicada; não executar o DDL de criação sobre tabelas existentes.
3. Restaurar o backup em cópia isolada e validar as migrações necessárias, em ordem.
4. Aplicar somente as migrações conferidas ao destino autorizado e confirmar a preservação dos registros anteriores.
5. Preparar os dados fictícios de demonstração em etapa identificada, conferir acesso e consultas e preservar novo backup.

O DDL original está em `database/SCOA_MySQL8_schema_v7_5.sql`; as migrações estão em `database/migrations/V006__...` a `V024__...`. Nesta preparação, o banco local oficial tinha 71 tabelas-base e passou a 104. Os registros existentes foram preservados. A aplicação não faz esse procedimento automaticamente ao iniciar.

Os roteiros de testes e seus snapshots são próprios da instância de teste. A carga de apresentação do autor, seus logins, credenciais, referências e backups permanecem privados. A integração Maven `mysql-it` continua em `scoa_java_teste`.

## Arquitetura implementada

O SCOA é uma aplicação Java monolítica organizada em apresentação, aplicação, domínio e persistência. Console e portal usam os mesmos comportamentos acadêmicos. No portal, MVC descreve a interação HTTP; as camadas descrevem responsabilidades internas.

| Parte | Responsabilidade e componentes |
| --- | --- |
| Controlador | `PortalAcademico`: rotas HTTP, sessão, autorização, preparação e confirmação. |
| Ações | `AcoesAcademicasWeb` e grupos de ações: formulários e encaminhamento dos casos de uso. |
| Visão | `HtmlAcademico`, `DadosAcademicosWeb` e apresentação dos resultados em HTML. |
| Modelo/operações | Objetos de domínio, regras e serviços de aplicação. Algumas ações/fachadas usam componentes JDBC diretamente. |
| Persistência | Repositórios JDBC, consultas, transações e bloqueios; MySQL com chaves, restrições e índices. |

Os diagramas e textos históricos de versões anteriores devem ser lidos junto da implementação atual. O MVC web não é apenas uma evolução futura na v0.14.1. Não há migração para microserviços nem adoção de um framework MVC.

## Verificação desta revisão

Regressão completa em 06/12/2026, fim 19:52:20 UTC−03, duração 02:52 min: **212 testes unitários e 436 integrações**, sem falhas, erros ou ignorados. Seis unitários adicionais verificam seleção de ambiente e correspondência entre URL e catálogo. [Resultados por classe](testes/publicados/execucao_codex_v0_14_1/RESULTADOS.md).

O ensaio em cópia do oficial conferiu migrações, preservação, seis acessos HTTP, lançamento de nota pelo portal, reflexo no boletim e histórico PDF/XLSX. A conferência operacional no oficial verificou seis contas, boletim aberto com 250/300 minutos e exportações, preservando P1 pendente para a apresentação. Não se atribui esse ensaio à bateria manual anterior do autor.

O aceite dos 12 casos integrados da v0.14.0 no Chrome permanece separado, incluindo as ressalvas do plano ausente, dos limites temporais e do navegador. Não somar rodadas históricas como testes diferentes nem apresentar a preparação SQL como operação humana auditada.
