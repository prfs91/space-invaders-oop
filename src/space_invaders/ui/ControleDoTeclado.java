package space_invaders.ui;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.JComponent;

import space_invaders.jogo.Jogo;

/**
 * Ouvinte do teclado: transforma as teclas em comandos do jogo.
 *
 * @author Pamella Roberta Ferreira da Silva
 */
public class ControleDoTeclado extends KeyAdapter {

	private Jogo jogo;                                   // quem recebe os comandos
	private JComponent tela;                             // quem é redesenhado na hora (resposta imediata ao jogador)

	/**
	 * @param jogo o jogo controlado pelo teclado
	 * @param tela o componente que tem o foco e é redesenhado
	 */
	public ControleDoTeclado (Jogo jogo, JComponent tela) {
		this.jogo = jogo;
		this.tela = tela;
	}

	/**
	 * Chamado pelo Swing a cada tecla apertada (com o foco no SpaceComponent).
	 */
	@Override
	public void keyPressed (KeyEvent e) {
		if (e.getKeyCode () == KeyEvent.VK_LEFT) jogo.moverNaveParaEsquerda ();       // seção 4: seta esquerda
		else if (e.getKeyCode () == KeyEvent.VK_RIGHT) jogo.moverNaveParaDireita ();  // seção 4: seta direita
		else if (e.getKeyCode () == KeyEvent.VK_SPACE) jogo.pedirDisparo ();          // seção 4, tecla espaço
		else if (e.getKeyCode () == KeyEvent.VK_P) jogo.alternarPausa ();             // seção 1, tecla p
//		else if (e.getKeyChar () == 'p') jogo.alternarPausa ();   // outro jeito (Picasso: getKeyChar () == 'b'), mas não pega "P" maiúsculo		
		tela.repaint ();                                 // slide 34 da aula: pedir o redesenho depois da interação
	}

}