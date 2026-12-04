
package com.museia.museia_backend.service;

import com.museia.museia_backend.exception.SessionNotFoundException;
import com.museia.museia_backend.model.ChatSession;
import org.springframework.stereotype.Service;

import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ChatService {

    private final ConcurrentHashMap<String, ChatSession> sessions =
            new ConcurrentHashMap<>();

    public ChatSession startSession() {
        ChatSession session = new ChatSession();

        sessions.put(session.getSessionId(), session);

        return session;
    }

    public ChatSession getSession(String sessionId) {
        ChatSession session = sessions.get(sessionId);
        if (session == null) {
            throw new SessionNotFoundException(sessionId);
        }
        return session;
    }

    public boolean exitSession(String sessionId) {
        getSession(sessionId);
        return sessions.remove(sessionId) != null;
    }

    public ChatSession answer(String sessionId, String question, String answer) {
        ChatSession session = getSession(sessionId);
        session.addAnswer(question, answer);
        return session;
    }

    public Map<String, String> calculateVerdict(ChatSession session) {
        String text = String.join(" ", session.getAnswers().values()).toLowerCase(Locale.ROOT);

        int humanScore = 0;
        int aiScore = 0;

        String[] humanMarkers = {
            " je ", " j'", " moi ", " nous ", "mon ", "ma ", "mes ",
            "hier", "aujourd'hui", "rire", "émotion", "c'était", "j'ai"
        };
        String[] aiMarkers = {
            "je suis une ia", "assistant virtuel", "modèle de langage",
            "il est impossible", "selon les données", "en tant que"
        };

        for (String marker : humanMarkers) {
            if (text.contains(marker)) {
                humanScore++;
            }
        }
        for (String marker : aiMarkers) {
            if (text.contains(marker)) {
                aiScore += 2;
            }
        }

        int totalLength = text.length();
        long sentenceCount = text.chars().filter(character -> character == '.' || character == '!').count();
        if (totalLength > 900 && sentenceCount > 4) {
            aiScore++;
        }

        if (humanScore >= aiScore + 2) {
            return Map.of(
                "verdict", "HUMAIN PROBABLE",
                "explanation", "Vos réponses sont personnelles, spontanées et riches en détails humains. Verdict ludique, pas une détection scientifique."
            );
        }
        if (aiScore >= humanScore + 2) {
            return Map.of(
                "verdict", "IA PROBABLE",
                "explanation", "Vos réponses présentent plusieurs marques de formulation assistée ou très structurée. Verdict ludique, pas une détection scientifique."
            );
        }
        return Map.of(
            "verdict", "MYSTÈRE NON RÉSOLU",
            "explanation", "Les réponses mélangent des indices humains et automatisés. Le mystère reste ouvert : ce verdict est uniquement ludique."
        );
    }
}

