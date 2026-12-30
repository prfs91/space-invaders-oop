package space_invaders.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JComponent;

import space_invaders.configuracao.Configuracao;
import space_invaders.jogo.Jogo;
import space_invaders.modelos.Desenhavel;

/**
 * Componente gráfico do jogo: desenha o fundo, o cabeçalho (placar, nível e
 * decoração) e todos os elementos do jogo (nave, ETs, mísseis e bombas).
 * Ele NÃO decide nada sobre as regras: só pergunta ao Jogo o que desenhar.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class SpaceComponent extends JComponent {

	// JComponent é Serializable: sem este número o VS Code (e o Eclipse) mostra um aviso (warning).
	private static final long serialVersionUID = 1L;

	/** O jogo que este componente desenha (separação modelo x visão). */
	private Jogo jogo;

	/**
	 * Ao clicar no jogo, o componente pega de volta o foco do teclado
	 * (útil se o foco foi para outra janela). Mesma ideia do mousePressed do Picasso.
	 */
	class OuvinteDoMouse extends MouseAdapter {          // Adapter: redefine só o método que interessa (slide 30 da aula)
		@Override
		public void mousePressed (MouseEvent e) {
			grabFocus ();                                // a classe interna enxerga os métodos da classe de fora (slide 23 da aula)
		}
	}

	/**
	 * Cria o componente com o tamanho exato pedido no enunciado (800 x 600).
	 */
	public SpaceComponent () {

		// setSize (800, 600) na janela, a barra de título "come" parte dos 600 px
		// optei usar setPreferredSize (800, 600) no componente achei mais adequado no Swing
		setPreferredSize (new Dimension (Configuracao.LARGURA_TELA, Configuracao.ALTURA_TELA));
		setFocusable (true);                             // como no Picasso.java da aula, sem foco o teclado não chega aqui
		addMouseListener (new OuvinteDoMouse ());        // registra uma instância da classe interna

	}

	/**
	 * Liga o componente ao jogo que ele vai desenhar.
	 * @param jogo o modelo (o Jogo) que vai ser desenhado
	 */
	public void setJogo (Jogo jogo) {
		this.jogo = jogo;                                // [professor] this.atributo = parametro (slide do construtor, Mód. 1)
	}

	/**
	 * Desenha tudo. O Swing chama este método sempre que alguém pede repaint ().
	 */
	@Override

	protected void paintComponent (Graphics g) {

		Graphics2D g2 = (Graphics2D) g;
		desenharFundo (g2);
		desenharCabecalho (g2);

		// POLIMORFISMO: cada objeto sabe se desenhar (nave, ET, míssil ou bomba)
		if (jogo == null) return;                        // if de uma linha (Acao.java): ainda não há jogo
		for (Desenhavel desenhavel : jogo.getDesenhaveis ()) {
			desenhavel.desenharSe (g2);                  // igual ao for de Picasso.paintComponent
		}

		if (jogo.isPausado ()) desenharAvisoDePausa (g2);  // tecla P (seção 1 do enunciado)
		
	}

	/** Pinta o fundo preto do espaço. */
	private void desenharFundo (Graphics2D g2) {

		g2.setColor (Color.BLACK);
		g2.fillRect (0, 0, getWidth (), getHeight ());

	}

	/** Pinta o cabeçalho: faixa de 60 px com título, placar, nível e decoração. */
	private void desenharCabecalho (Graphics2D g2) {

		g2.setColor (Color.DARK_GRAY);
		g2.fillRect (0, 0, getWidth (), Configuracao.ALTURA_CABECALHO);          // a faixa de 60 px
		g2.setColor (Color.GREEN);
		g2.fillRect (0, Configuracao.ALTURA_CABECALHO - 2, getWidth (), 2);      // linha que separa o cabeçalho do espaço
		
		g2.setColor (Color.WHITE);
		g2.setFont (new Font ("Monospaced", Font.BOLD, 20));    // Font para ajustar o texto que estava muito pequeno
		g2.drawString ("SPACE INVADERS", 316, 30);              // drawString único jeito que encontrei de escrever DENTRO do componente

		// placar e nível (seção 2 do enunciado)
		if (jogo == null) return;
		g2.setColor (Color.YELLOW);
		g2.drawString ("PLACAR " + jogo.getPlacar (), 15, 38);  // [professor] concatenação de texto com + (slide 14 do Mód. 1)
		g2.drawString ("NÍVEL " + jogo.getNivel (), 660, 38);

	}

	/** Escreve "PAUSADO" no meio da tela enquanto o jogo está suspenso (tecla P). */
	private void desenharAvisoDePausa (Graphics2D g2) {
		g2.setColor (Color.YELLOW);
		g2.setFont (new Font ("Monospaced", Font.BOLD, 48));
		g2.drawString ("PAUSADO", 298, 320);
		g2.setFont (new Font ("Monospaced", Font.PLAIN, 16));
		g2.drawString ("aperte P para continuar", 290, 350);
	}

}
