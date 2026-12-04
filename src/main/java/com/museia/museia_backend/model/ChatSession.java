
package com.museia.museia_backend.model;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;

public class ChatSession {

    private String sessionId;
    private int currentQuestion;
    private int answerCount;
    private final Map<String, String> answers = new LinkedHashMap<>();

    public ChatSession() {
        this.sessionId = UUID.randomUUID().toString();
        this.currentQuestion = 0;
        this.answerCount = 0;
    }

    public String getSessionId() {
        return sessionId;
    }

    public int getCurrentQuestion() {
        return currentQuestion;
    }

    public void setCurrentQuestion(int currentQuestion) {
        this.currentQuestion = currentQuestion;
    }

    public int getAnswerCount() {
        return answerCount;
    }

    public void setAnswerCount(int answerCount) {
        this.answerCount = answerCount;
    }

    public Map<String, String> getAnswers() {
        return answers;
    }

    public void addAnswer(String question, String answer) {
        answers.put(question, answer);
        answerCount++;
        currentQuestion++;
    }
}
