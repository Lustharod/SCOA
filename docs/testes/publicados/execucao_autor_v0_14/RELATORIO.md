# Fechamento da aceitação funcional — v0.14

Em **06/12/2026**, o autor informou a conclusão dos **12 casos do roteiro integrado**, conforme esperado, utilizando **Chrome**. O fechamento registra esse aceite funcional e a ressalva de preparação identificada na conferência independente. Não significa implantação institucional, teste manual de cada operação CRUD ou conclusão dos outros módulos do SCOA.

## Evidência preservada e conferida

- 14 originais: 3 PNGs, 7 PDFs e 4 XLSX; seis fontes visuais revisadas no acervo privado, descritas no [índice](CAPTURAS.md).
- Quatro relatórios arquivados, com PDF e XLSX. Os oito arquivos baixados têm SHA-256 idêntico aos respectivos BLOBs do banco.
- Snapshot final completo exportado às **16:59:04 UTC−03:00** e encerramento normal do MySQL às **16:59:05**. O backup foi restaurado em uma cópia isolada e conferido com treze consultas de estado final, sem refazer operações manuais nem reaplicar fases.
- Um PDF de cinco páginas tinha extensão `.png`; o original foi mantido, e a seleção pública identifica a página renderizada.

## Resultados e ressalvas

O resultado vigente retificado é 8,0/300 de 300 minutos, com notas/chamadas originais preservadas. A regra futura 25 foi selecionada somente em PARAMETROS. Transferências preservaram conta, origem e histórico; biblioteca impeditiva foi mantida após a regularização simulada. Dois documentos foram atendidos, uma manifestação foi registrada e os relatórios permanecem arquivados. [Resultados por caso](RESULTADOS.md).

No lote, A foi renovado e B seguiu para análise manual **por plano institucional não registrado**. O roteiro previa um plano válido sem oferta. A conferência não atribui esse segundo motivo à execução manual. O teste `RematriculaLoteJdbcIT.nenhumaOfertaDisponivelEncaminhaTodaRematriculaParaAnaliseManual` passou na regressão final e cobre a decisão aprovada de não renovar o candidato sem oferta; há outro caso específico para plano ausente. O registro original não foi alterado para ocultar a diferença.

As fases usaram referência de 05/12, e parte da rodada ocorreu em 06/12. A transferência interna ocorreu em D+8 e a saída externa em D+15. A liberação/retenção ficou conforme, mas os limites exatos D+13/D+14 não são apresentados como demonstração manual; têm cobertura automática.

O autor utilizou somente Chrome 158.0.8127.108. Outro navegador e tela estreita pelo autor não foram confirmados. A renderização técnica anterior com Edge não substitui esse aceite. Carga institucional, disponibilidade, integração com equipamento real, assinatura oficial e envio ao MEC não foram validados por esta rodada.

## Ocorrências durante a aceitação

OC-V14-01 corrigiu a origem do POST local, preservando as recusas de origem nula/externa e cross-site. OC-V14-02 corrigiu o roteiro que tentava alterar um horário de período encerrado. OC-V14-03 corrigiu os SQLs privados para funcionar com Safe Updates ligado; o erro 1175 foi reproduzido e os quatro SQLs passaram com rollback em cópia isolada. A queda inesperada foi recuperada a partir de cópia física, com hashes e origem preservada. Essas preparações/recuperações não são operações auditadas do console/portal.

A resposta de solicitação de retificação passou a mostrar o rótulo do protocolo na versão final, sem mudar o ID ou as regras. A [regressão final](../execucao_codex_v0_14/RELATORIO.md) aprovou **206 unitários e 436 integrações** na versão **0.14.0**. A execução automática inicial do autor, de 25/11, tinha 206/434; não é atribuída retroativamente à revisão final nem somada aos totais Codex.

Originais, Word editável, roteiros, configurações e credenciais permanecem privados. [Ambiente revisado](ambiente.txt) e [seleção com hashes](SELECAO_PUBLICA.json).
