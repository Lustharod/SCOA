package br.edu.cefetmg.scoa.web;

import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/** Seleção explícita do ambiente; o padrão continua sendo o banco de testes. */
public record ConfiguracaoPortal(String ambiente, String catalogo, String url) {
    public ConfiguracaoPortal {
        Objects.requireNonNull(ambiente);
        Objects.requireNonNull(catalogo);
        Objects.requireNonNull(url);
        String esperado=switch(ambiente) {
            case "TESTE" -> "scoa_java_teste";
            case "OFICIAL" -> "scoa";
            default -> throw new IllegalArgumentException("SCOA_AMBIENTE deve ser TESTE ou OFICIAL.");
        };
        if(!esperado.equals(catalogo) || !url.matches("jdbc:mysql://[^/]+/"+esperado+"(?:\\?.*)?"))
            throw new IllegalArgumentException("Configure SCOA_DB_URL explicitamente para o banco do ambiente escolhido: "+esperado+".");
    }

    public static ConfiguracaoPortal doAmbiente(Map<String,String> variaveis) {
        Objects.requireNonNull(variaveis);
        String ambiente=variaveis.getOrDefault("SCOA_AMBIENTE","TESTE").strip().toUpperCase(Locale.ROOT);
        String catalogo=switch(ambiente) {
            case "TESTE" -> "scoa_java_teste";
            case "OFICIAL" -> "scoa";
            default -> throw new IllegalArgumentException("SCOA_AMBIENTE deve ser TESTE ou OFICIAL.");
        };
        String url=variaveis.get("SCOA_DB_URL");
        if(url==null || url.isBlank())
            throw new IllegalArgumentException("Configure SCOA_DB_URL explicitamente antes de iniciar o portal.");
        return new ConfiguracaoPortal(ambiente,catalogo,url);
    }
}
