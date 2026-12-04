package com.museia.museia_backend.controller;

import com.museia.museia_backend.model.ChatSession;
import com.museia.museia_backend.service.ChatService;

import com.museia.museia_backend.exception.SessionNotFoundException;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private static final String[] QUESTIONS = {
        "Raconte une situation récente qui t’a fait rire et explique pourquoi.",
        "Quelle émotion ressens-tu le plus souvent ces derniers temps ?",
        "Quelle est une petite habitude qui te ressemble ?",
        "Quel souvenir aimerais-tu partager avec quelqu’un ?",
        "Quelle décision récente a demandé du courage ?",
        "Quelle chose voudrais-tu découvrir pendant l’année à venir ?"
    };

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @GetMapping("/test")
    public String test() {
        return "MUSE-IA fonctionne !";
    }

    @PostMapping(value = "/start", produces = "application/json;charset=UTF-8")
    public Map<String, String> startChat() {

        ChatSession session = chatService.startSession();

        return Map.of(
            "sessionId", session.getSessionId(),
            "message", "Bienvenue dans MUSE-IA ! Prêt à commencer l'enquête ?",
            "question", QUESTIONS[0]
        );
    }

    @PostMapping(value = "/{sessionId}/answer", produces = "application/json;charset=UTF-8")
    public Map<String, Object> answer(
            @PathVariable String sessionId,
            @RequestBody Map<String, String> body) {

        String answer = body.get("answer");
        if (answer == null || answer.isBlank()) {
            throw new IllegalArgumentException("La réponse ne peut pas être vide.");
        }

        ChatSession session = chatService.getSession(sessionId);
        int currentQuestion = session.getCurrentQuestion();
        if (currentQuestion >= QUESTIONS.length) {
            throw new IllegalArgumentException("L'enquête est déjà terminée.");
        }
        String question = QUESTIONS[currentQuestion];

        chatService.answer(sessionId, question, answer.trim());

        int nextIndex = session.getCurrentQuestion();
        if (nextIndex < QUESTIONS.length) {
            return Map.of(
                "sessionId", sessionId,
                "answerCount", session.getAnswerCount(),
                "question", QUESTIONS[nextIndex]
            );
        }

        Map<String, String> verdict = chatService.calculateVerdict(session);
        return Map.of(
            "sessionId", sessionId,
            "answerCount", session.getAnswerCount(),
            "message", "Merci, l’enquête est terminée.",
            "verdict", verdict.get("verdict"),
            "explanation", verdict.get("explanation"),
            "answers", session.getAnswers()
        );
    }

    @DeleteMapping("/exit/{sessionId}")
    public Map<String, String> exit(@PathVariable String sessionId) {
        chatService.exitSession(sessionId);
        return Map.of(
            "message", "Session supprimée.",
            "sessionId", sessionId
        );
    }

    @ExceptionHandler(SessionNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleSessionNotFound(SessionNotFoundException exception) {
        return Map.of("error", exception.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalArgument(IllegalArgumentException exception) {
        return Map.of("error", exception.getMessage());
    }
}
