package com.MiguelCampos.tema4gradle;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.openai.OpenAiChatModel;

public class Main {
    public static void main(String[] args) {
        String urlOllama = "http://localhost:11434/v1";
        String modeloLlama = "llama3.1:8b";
        String modeloGemma = "gemma:2b";

        try {
            System.out.println("=== INICIO DEL DEBATE ===");
            ChatLanguageModel chatLlama = OpenAiChatModel.builder()
                    .baseUrl(urlOllama).apiKey("none").modelName(modeloLlama).build();
            OpenAiChatModel chatGemma = OpenAiChatModel.builder()
                    .baseUrl(urlOllama).apiKey("none").modelName(modeloGemma).build();
            System.out.println("-> Llama pensando...");
            String pregunta = chatLlama.generate("Eres un filósofo. Haz una pregunta corta de una frase sobre el futuro.");

            if (pregunta == null || pregunta.isEmpty()) {
                pregunta = "¿Qué nos depara el destino tecnológico?";
            }
            System.out.println("FILÓSOFO (Llama): " + pregunta);


            System.out.println("\n-> Gemma pensando respuesta...");
            String respuesta = chatGemma.generate("Eres un robot sarcástico. Responde a esto brevemente: " + pregunta);

            System.out.println("ROBOT (Gemma): " + respuesta);
            System.out.println("\n=== DEBATE FINALIZADO CON ÉXITO ===");

        } catch (Exception e) {
            System.err.println("\n--- ERROR DETECTADO ---");
            e.printStackTrace();
        }
    }
}