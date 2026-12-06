# Regressão final — SCOA 0.14.0

**BUILD SUCCESS em 06/12/2026 às 17:07:44 UTC−03:00**, duração Maven **10:17 min**. Foram aprovados **206 testes unitários e 436 de integração**, zero falhas, erros ou ignorados. Os hashes de 240 fontes, incluindo POM, Java e SQL, foram conferidos antes e depois e permaneceram idênticos durante a execução. [Resultados por classe](RESULTADOS.md), [fontes](FONTES_SHA256.json) e [ambiente](ambiente.txt).

A regressão executou em instância nova de **scoa_java_teste**, porta **33388**, com Java 25.0.1, Maven 3.9.11 e MySQL 8.0.46. A instância do autor foi preservada. Nenhuma migração de `scoa`. O artefato compilado é `scoa-0.14.0.jar`; as dependências de execução continuam declaradas no POM, sem alegar JAR autocontido.

O fechamento inclui o ajuste de apresentação que identifica o protocolo do pedido de retificação; nenhum resultado, ID ou regra foi modificado por esse rótulo. A proteção de origem corrigida na OC-V14-01 permanece coberta. Sessões com conexões MySQL distintas, autorização, duplas confirmações, preservação de dados, rollback, diário, transferências, documentos, relatórios, regras futuras e rematrícula fazem parte da bateria.

`RematriculaLoteJdbcIT.nenhumaOfertaDisponivelEncaminhaTodaRematriculaParaAnaliseManual` passou e demonstra ausência de renovação quando há plano válido sem oferta. `ausenciaDePlanoOuResultadoPendenteGeraOcorrenciaSemInventarValores` cobre a causa que apareceu no lote manual de B. São evidências distintas; [o relatório do autor](../execucao_autor_v0_14/RELATORIO.md) registra a ressalva, Chrome e os dias efetivos das transferências.

Em separado, o snapshot final do autor foi restaurado e conferido com treze consultas de estado e hashes dos oito relatórios. Os ensaios privados de recuperação e Safe Updates não são contados como novos testes JUnit nem como casos manuais do autor. Não foram repetidas operações para fabricar capturas.

## Histórico preservado

A primeira revisão do portal passou em 206/434 em 25/11; a correção de origem passou em 206/436 no mesmo dia. Diagnósticos focais, rodadas intermediárias e interrompidas permanecem separados. As amostras técnicas nesta pasta identificam suas execuções de origem e não são reatribuídas ao fechamento atual. O relatório da [OC-V14-01](OC_V14_01.md) permanece como registro histórico.

Este fechamento não comprova todos os navegadores, implantação, carga institucional, disponibilidade ou conformidade oficial MEC. Originais, snapshots, logs e configurações permanecem privados.
