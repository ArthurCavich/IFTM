package br.edu.iftm.tspi.sd.websockets_exemplo.websocket.handler;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

class ChatControllerTest {

	private final ChatController controller = new ChatController();

	@Test
	void preparesPublicTextMessage() {
		Mensagem mensagem = new Mensagem();
		mensagem.setOrigem("Ana");
		mensagem.setTexto("Olá");

		Mensagem resposta = controller.enviarTexto(mensagem);

		assertEquals(TipoMensagem.ENVIAR_TEXTO, resposta.getTipoMensagem());
		assertEquals("Ana", resposta.getOrigem());
		assertEquals("Olá", resposta.getTexto());
		assertNotNull(resposta.getDataHora());
	}

	@Test
	void preparesJoinNotification() {
		Mensagem mensagem = new Mensagem();
		mensagem.setOrigem("Ana");

		Mensagem resposta = controller.entrar(mensagem);

		assertEquals(TipoMensagem.ENTRAR, resposta.getTipoMensagem());
		assertEquals("Ana entrou", resposta.getTexto());
		assertNotNull(resposta.getDataHora());
	}

	@Test
	void preparesLeaveNotification() {
		Mensagem mensagem = new Mensagem();
		mensagem.setOrigem("Ana");

		Mensagem resposta = controller.sair(mensagem);

		assertEquals(TipoMensagem.SAIR, resposta.getTipoMensagem());
		assertEquals("Ana saiu", resposta.getTexto());
		assertNotNull(resposta.getDataHora());
	}
}
