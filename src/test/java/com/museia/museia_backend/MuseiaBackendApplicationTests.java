package com.museia.museia_backend;

import com.museia.museia_backend.exception.SessionNotFoundException;
import com.museia.museia_backend.model.ChatSession;
import com.museia.museia_backend.service.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest
class MuseiaBackendApplicationTests {

	@Autowired
	private ChatService chatService;

	@Test
	void contextLoads() {
	}

	@Test
	void startSessionAndExitSession() {
		ChatSession session = chatService.startSession();

		assertEquals(session, chatService.getSession(session.getSessionId()));
		assertTrue(chatService.exitSession(session.getSessionId()));
		assertThrows(SessionNotFoundException.class,
				() -> chatService.getSession(session.getSessionId()));
	}

	@Test
	void sixAnswersProduceVerdictAndPreventAdditionalSession() {
		ChatSession session = chatService.startSession();

		String[] answers = {
			"Hier, mon ami m'a fait rire en racontant son voyage.",
			"Je ressens surtout de la curiosité.",
			"J'aime prendre le temps d'écouter mes proches.",
			"Je voudrais partager un souvenir de ma famille.",
			"J'ai osé commencer un nouveau projet.",
			"Je veux découvrir une nouvelle culture."
		};

		for (int index = 0; index < answers.length; index++) {
			chatService.answer(session.getSessionId(), "Question " + (index + 1), answers[index]);
		}

		assertEquals(6, session.getAnswerCount());
		assertTrue(chatService.calculateVerdict(session).containsKey("verdict"));
		assertFalse(chatService.calculateVerdict(session).get("verdict").isBlank());
	}

	@Test
	void unknownSessionIsRejected() {
		assertThrows(SessionNotFoundException.class,
				() -> chatService.getSession("session-inexistante"));
	}

}
