package br.com.alura.screenmatch.service;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentConfig;
import com.google.genai.types.GenerateContentResponse;
import io.github.cdimascio.dotenv.Dotenv;

public class ConsultaGemini {

    private static final String MODEL = "gemini-2.0-flash-lite";
    private static final Dotenv dotenv = Dotenv.load();
    private static final String API_KEY = dotenv.get("GEMINI_APY_KEY");

    public static String obterTraducao(String texto) {
        Client client = Client.builder()
                .apiKey(API_KEY)
                .build();

        String prompt = "Aja como um sistema de tradução automática de legendas. Receba o texto em inglês e retorne exclusivamente a string traduzida em português, mantendo o tom de sinopse de TV.\nTexto para traduzir: " + texto;

        GenerateContentConfig config = GenerateContentConfig.builder()
                .temperature(0.5F)
                .maxOutputTokens(512)
                .topP(0.8F)
                .candidateCount(1)
                .build();

        GenerateContentResponse response = client.models.generateContent(MODEL, prompt, config);

        return response.text();
    }
}
