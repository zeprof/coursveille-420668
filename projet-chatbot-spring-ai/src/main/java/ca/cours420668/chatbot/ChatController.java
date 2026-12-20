package ca.cours420668.chatbot;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatReply chat(@Valid @RequestBody ChatRequest request) {
        return new ChatReply(chatService.answer(request.message()));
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
