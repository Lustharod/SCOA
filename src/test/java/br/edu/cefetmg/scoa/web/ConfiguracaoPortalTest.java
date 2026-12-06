package br.edu.cefetmg.scoa.web;

import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConfiguracaoPortalTest {
    @Test void padraoContinuaRestritoAoTeste() {
        var c=ConfiguracaoPortal.doAmbiente(Map.of("SCOA_DB_URL","jdbc:mysql://localhost:33386/scoa_java_teste"));
        assertEquals("TESTE",c.ambiente());
        assertEquals("scoa_java_teste",c.catalogo());
    }
    @Test void oficialExigeSelecaoExplicitaEUrlCorrespondente() {
        String url="jdbc:mysql://127.0.0.1:3306/scoa?serverTimezone=America/Sao_Paulo";
        var c=ConfiguracaoPortal.doAmbiente(Map.of("SCOA_AMBIENTE","OFICIAL","SCOA_DB_URL",url));
        assertEquals("scoa",c.catalogo());
        assertEquals(url,c.url());
    }
    @Test void urlOficialSemOptarPeloAmbienteERecusada() {
        assertThrows(IllegalArgumentException.class,()->ConfiguracaoPortal.doAmbiente(Map.of("SCOA_DB_URL","jdbc:mysql://localhost:3306/scoa")));
    }
    @Test void oficialNaoAceitaTesteNemCatalogoComPrefixoSemelhante() {
        for(String banco:new String[]{"scoa_java_teste","scoa_outro","scoa/extra","scoa;outro"})
            assertThrows(IllegalArgumentException.class,()->ConfiguracaoPortal.doAmbiente(Map.of("SCOA_AMBIENTE","OFICIAL","SCOA_DB_URL","jdbc:mysql://localhost:3306/"+banco)));
    }
    @Test void configuracaoIncompletaOuAmbienteDesconhecidoERecusado() {
        assertThrows(IllegalArgumentException.class,()->ConfiguracaoPortal.doAmbiente(Map.of()));
        assertThrows(IllegalArgumentException.class,()->ConfiguracaoPortal.doAmbiente(Map.of("SCOA_AMBIENTE","OFICIAL")));
        assertThrows(IllegalArgumentException.class,()->ConfiguracaoPortal.doAmbiente(Map.of("SCOA_AMBIENTE","OUTRO","SCOA_DB_URL","jdbc:mysql://localhost/scoa")));
    }
    @Test void construcaoDiretaTambemPreservaCorrespondenciaEntreAmbienteCatalogoEUrl() {
        assertThrows(IllegalArgumentException.class,()->new ConfiguracaoPortal("OFICIAL","scoa_java_teste","jdbc:mysql://localhost/scoa_java_teste"));
        assertThrows(IllegalArgumentException.class,()->new ConfiguracaoPortal("TESTE","scoa","jdbc:mysql://localhost/scoa"));
    }
}
