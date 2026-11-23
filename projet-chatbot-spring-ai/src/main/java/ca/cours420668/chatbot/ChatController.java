package ca.cours420668.chatbot;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatClient chatClient;

    public ChatController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder
                .defaultSystem("Tu es un assistant pédagogique clair et concis. "
                        + "Si tu ne connais pas une réponse, dis-le au lieu de l'inventer.")
                .build();
    }

    @PostMapping
    public ChatReply chat(@Valid @RequestBody ChatRequest request) {
        String answer = chatClient.prompt()
                .user(request.message())
                .call()
                .content();

        return new ChatReply(answer == null ? "Le modèle n'a pas retourné de texte." : answer);
    }

    public record ChatRequest(@NotBlank @Size(max = 4000) String message) {}

    public record ChatReply(String answer) {}
}

@RestControllerAdvice
class ChatErrorHandler {

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    ErrorReply handleProviderError(Exception exception) {
        return new ErrorReply("Impossible d'obtenir une réponse du modèle. "
                + "Vérifiez la configuration du fournisseur et réessayez.");
    }

    record ErrorReply(String error) {}
}
