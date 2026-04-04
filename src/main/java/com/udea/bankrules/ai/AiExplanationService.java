package com.udea.bankrules.ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiExplanationService {

    private final ChatClient chatClient;

    public AiExplanationService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String explain(String decision){

        String prompt = String.format(
                "Eres un experto en reglas bancarias.%n%n" +
                "Explica el siguiente resultado generado por Drools.%n%n" +
                "Resultado:%n" +
                "%s%n%n" +
                "Explica:%n" +
                "- Qué regla se activó%n" +
                "- Por qué se activó%n" +
                "- Qué significa para el cliente%n",
                decision);

        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }
}
