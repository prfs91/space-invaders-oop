package space_invaders.ui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;

import javax.swing.JComponent;

import space_invaders.configuracao.Configuracao;

/**
 * Componente gráfico do jogo: desenha o fundo, o cabeçalho (placar, nível e
 * decoração) e todos os elementos do jogo (nave, ETs, mísseis e bombas).
 * Ele NÃO decide nada sobre as regras: só pergunta ao Jogo o que desenhar.
 *
 * @author Pamella Roberta Ferreira da Silva
 * @data 2026-11-29
 */

public class SpaceComponent extends JComponent {

	// JComponent é Serializable: sem este número o VS Code (e o Eclipse) mostra um aviso (warning).
	private static final long serialVersionUID = 1L;

	/**
	 * Cria o componente com o tamanho exato pedido no enunciado (800 x 600).
	 */
	public SpaceComponent () {

		// setSize (800, 600) na janela, a barra de título "come" parte dos 600 px
		// opitei usar setPreferredSize (800, 600) no componente achei mais adequado no Swing
		setPreferredSize (new Dimension (Configuracao.LARGURA_TELA, Configuracao.ALTURA_TELA));

	}

	/**
	 * Desenha tudo. O Swing chama este método sempre que alguém pede repaint ().
	 */
	@Override

	protected void paintComponent (Graphics g) {

		Graphics2D g2 = (Graphics2D) g;
		desenharFundo (g2);
		desenharCabecalho (g2);
		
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
		
	}

}
