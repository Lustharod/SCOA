# Documentação do SCOA

**Versão atual: 0.14.1, preparada em 06/12/2026.** Seleção explícita de ambiente oficial/teste no portal e regressão 212/436. A linha de base v0.14.0 conserva o aceite dos 12 casos funcionais no Chrome e suas ressalvas. [Arquitetura atual e execução oficial](SCOA_Entrega_Apresentacao_2026_12_07.md); [resultados desta revisão](testes/publicados/execucao_codex_v0_14_1/RESULTADOS.md).

## Começar pela entrega atual

| Documento | Conteúdo |
| --- | --- |
| [Entrega v0.14](SCOA_Entrega_v0_14.md) | Resultado, evidências, escopo e limitações. |
| [Matriz acadêmica](SCOA_Matriz_Academica_v0_14.md) | 28 requisitos e 30 casos de uso, implementação e rastreabilidade. |
| [Portal local](SCOA_Portal_Academico_v0_14.md) | Execução, áreas, referências e autorização. |
| [Implementação v0.14](SCOA_Implementacao_v0_14.md) | Contratos e histórico dos incrementos. |
| [Frequência simulada](SCOA_Contrato_Frequencia_v0_14.md) | Tempos, tolerância, eventos e deduplicação. |
| [Autor: resultados e ressalvas](testes/publicados/execucao_autor_v0_14/RELATORIO.md) | Aceite funcional, conferência final e limites. |
| [Índice das evidências](testes/publicados/execucao_autor_v0_14/CAPTURAS.md) | Seleção revisada no acervo privado; originais preservados. |
| [Codex: regressão final](testes/publicados/execucao_codex_v0_14/RELATORIO.md) | 206 unitários, 436 integrações, ambiente e fontes. |
| [Plano da entrega](SCOA_Plano_Entrega_2026_12_06.md) | Próximo recorte e prioridades para 07/12. |

## Execução e testes

Utilizar JDK 25 e Maven pelo wrapper. O portal exige URL local configurada e correspondência com o ambiente selecionado: TESTE (padrão), `scoa_java_teste`; OFICIAL (explícito), `scoa`. Não inicializa nem migra o banco ao abrir. A preparação oficial exige inventário, backup e migrações em etapa própria. O perfil Maven `mysql-it` continua exclusivo de uma instância de teste preparada com o DDL de testes e V006 a V024. Credenciais permanecem fora do repositório. O JAR usa dependências externas declaradas no POM.

## Histórico

[v0.13](SCOA_Implementacao_v0_13.md) e sua [validação](testes/publicados/execucao_autor_v0_13/RELATORIO.md); [v0.12](SCOA_Implementacao_v0_12.md); [evolução completa](../CHANGELOG.md). Os totais de execuções sucessivas não devem ser somados como testes diferentes.

Word editável, guias, configuração, credenciais e evidências brutas permanecem privados. As datas e limitações históricas pertencem às respectivas versões, e não substituem o estado atual descrito na entrega.
