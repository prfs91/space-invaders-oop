package space_invaders.jogo;

import javax.swing.JComponent;

import space_invaders.configuracao.Configuracao;

/**
 * Thread do ciclo de jogo.
 *
 * @author Pamella Roberta Ferreira da Silva
 */
public class CicloDeJogo extends Thread {

	private Jogo jogo;                                   // quem aplica as regras
	private JComponent tela;                             // quem é redesenhado (JComponent: o pacote jogo não depende do pacote ui)

	/**
	 * @param jogo o jogo que dá um passo a cada ciclo
	 * @param tela o componente redesenhado depois de cada passo
	 */
	public CicloDeJogo (Jogo jogo, JComponent tela) {
		this.jogo = jogo;
		this.tela = tela;
	}

	/**
	 * Laço infinito do jogo. Só termina quando a janela é fechada
	 * (EXIT_ON_CLOSE encerra o programa inteiro, inclusive este thread).
	 */
	@Override
	public void run() {
		while (true) {
			jogo.executarCiclo ();                       // 1. as regras
			tela.repaint ();                             // 2. "a cada ciclo a interface precisará ser redesenhada"
			try {
				Thread.sleep (Configuracao.INTERVALO_DO_CICLO);  // 3. espera 100 ms
			} catch (InterruptedException e) {
				e.printStackTrace ();                    // igual a MeuThread.java da aula
			}
		}
	}
}