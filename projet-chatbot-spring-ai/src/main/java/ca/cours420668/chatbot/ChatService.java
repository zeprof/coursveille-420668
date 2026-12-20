package ca.cours420668.chatbot;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Tu es un assistant pédagogique clair et concis. "
                        + "Si tu ne connais pas une réponse, dis-le au lieu de l'inventer.")
                .build();
    }

    public String answer(String message) {
        String answer = chatClient.prompt()
                .user(message)
                .call()
                .content();

        return answer == null ? "Le modèle n'a pas retourné de texte." : answer;
    }
}
