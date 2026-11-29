package confeitaria.util;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ViaCep {

    // Resultado da consulta
    public static class Endereco {
        public String rua, bairro, cidade, uf;
    }

    // Devolve o endereço, ou null se o CEP for invalido ou não existir.
    public static Endereco buscar(String cepDigitado) throws Exception {
        String cep = cepDigitado.replaceAll("\\D", "");// deixa só os numeros
        if (cep.length() != 8) {
            return null;
        }
        
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(5)).build();
        HttpRequest pedido = HttpRequest.newBuilder(URI.create("https://viacep.com.br/ws/" + cep + "/json/"))
                .timeout(Duration.ofSeconds(5)).GET().build();
        HttpResponse<String> resposta = cliente.send(pedido, HttpResponse.BodyHandlers.ofString());

        if (resposta.statusCode() != 200 || resposta.body().contains("\"erro\"")) {
            return null;
        }

        Endereco e = new Endereco();
        e.rua = campo(resposta.body(), "logradouro");
        e.bairro = campo(resposta.body(), "bairro");
        e.cidade = campo(resposta.body(), "localidade");
        e.uf = campo(resposta.body(), "uf");
        return e;
    }

    // Pega o valor de um campo do JSON, ex.: "uf": "SP" -> SP (sem biblioteca de JSON).
    private static String campo(String json, String nome) {
        Matcher m = Pattern.compile("\"" + nome + "\"\\s*:\\s*\"([^\"]*)\"").matcher(json);
        return m.find() ? desescapar(m.group(1)) : "";
    }

    // O ViaCEP manda acentos como ã; aqui voltamos para o caractere normal.
    private static String desescapar(String s) {
        Matcher m = Pattern.compile("\\\\u([0-9a-fA-F]{4})").matcher(s);
        StringBuilder sb = new StringBuilder();
        while (m.find()) {
            char c = (char) Integer.parseInt(m.group(1), 16);
            m.appendReplacement(sb, Matcher.quoteReplacement(String.valueOf(c)));
        }
        m.appendTail(sb);
        return sb.toString();
    }
}
