# Documentação do SCOA

**Versão atual: 0.14.0, fechada em 06/12/2026.** Atualização ampliada do protótipo acadêmico, com regressão final 206/436 e 12 casos funcionais declarados concluídos pelo autor no Chrome. A ressalva de preparação do candidato B no lote e os limites de navegador estão nos relatórios.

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

Utilizar JDK 25, Maven pelo wrapper e MySQL de teste. A aplicação e o portal exigem configuração local explícita e `scoa_java_teste`; não inicializam a base nem migram `scoa`. O perfil Maven `mysql-it` executa integrações em uma instância preparada com o DDL de testes e V006 a V024. Os comandos dependem da credencial local, que permanece fora do repositório. O JAR gerado usa as dependências declaradas no POM e não é anunciado como autocontido.

## Histórico

[v0.13](SCOA_Implementacao_v0_13.md) e sua [validação](testes/publicados/execucao_autor_v0_13/RELATORIO.md); [v0.12](SCOA_Implementacao_v0_12.md); [evolução completa](../CHANGELOG.md). Os totais de execuções sucessivas não devem ser somados como testes diferentes.

Word editável, guias, configuração, credenciais e evidências brutas permanecem privados. As datas e limitações históricas pertencem às respectivas versões, e não substituem o estado atual descrito na entrega.
