# Entrega SCOA 0.14.0 — 06/12/2026

A v0.14 fecha a atualização ampliada do Módulo Acadêmico do protótipo. Reúne os percursos rastreados em **28 requisitos funcionais e 30 casos de uso**: conta/vínculos, cadastros, matrícula/inscrição, diário, planejamento, lote, transferências, equivalências, gestão, atendimento, relatórios e regras futuras. Não é fechamento dos demais módulos nem implantação institucional.

## Validação final

Regressão Codex de 06/12: **206 unitários e 436 integrações**, zero falhas/erros/ignorados; BUILD SUCCESS às 17:07:44 UTC−03, duração 10:17 min, 240 fontes com hashes antes/depois idênticos. O autor declarou os 12 casos funcionais concluídos no Chrome. No caso 07, o lote de B foi manual por plano ausente; a condição de plano válido sem oferta tem evidência automática específica e não é atribuída ao manual. Outros navegadores e tela estreita pelo autor não foram confirmados.

Oito PDF/XLSX baixados conferem com os BLOBs arquivados. O snapshot final foi salvo antes do encerramento normal do MySQL e restaurado em cópia isolada. Originais e preparações SQL foram preservados, sem reexecutar operações para fabricar capturas. A transferência interna ocorreu em D+8 e a saída externa em D+15; os limites exatos D+13/D+14 são comprovados automaticamente.

## Conteúdo público

- [Matriz acadêmica](SCOA_Matriz_Academica_v0_14.md), [implementação e histórico](SCOA_Implementacao_v0_14.md), [portal](SCOA_Portal_Academico_v0_14.md) e [contrato de frequência simulada](SCOA_Contrato_Frequencia_v0_14.md).
- [Relatório do autor](testes/publicados/execucao_autor_v0_14/RELATORIO.md), [resultados por caso](testes/publicados/execucao_autor_v0_14/RESULTADOS.md) e [seleção visual](testes/publicados/execucao_autor_v0_14/CAPTURAS.md).
- [Regressão final](testes/publicados/execucao_codex_v0_14/RELATORIO.md), resultados por classe, ambiente e hashes.

Word editável, guias, credenciais, configuração, snapshots e evidências brutas são privados. Censo/ENADE são demonstrativos; atendimento de documento não é assinatura oficial. Equipamento de frequência é fictício. Nenhuma migração de `scoa` foi executada.

## Próxima iteração

O [plano de entrega](SCOA_Plano_Entrega_2026_12_06.md) prioriza a consolidação de 07/12/2026, preservando a versão fechada como linha de base. Alterações posteriores recebem versão e evidências próprias.
