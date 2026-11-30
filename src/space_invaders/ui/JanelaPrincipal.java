package space_invaders.ui;

import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JFrame;

import space_invaders.configuracao.Configuracao;

/**
 * Janela principal do Space Invaders.
 *
 * @author Pamella Roberta Ferreira da Silva
 * @data 2026-11-29
 */

public class JanelaPrincipal extends JFrame {

	// JFrame é Serializable: sem este número o VS Code (e o Eclipse) mostra um aviso (warning).
	private static final long serialVersionUID = 1L;

	/** O componente único onde o jogo é desenhado. */
	private SpaceComponent space;

	/**
	 * Monta a janela e liga todas as peças do jogo.
	 */
	public JanelaPrincipal () {
		super (Configuracao.TITULO);                     // super ("Título"): construtor de JFrame
		Container raiz = getContentPane ();              // a "raiz" da árvore de componentes
		space = new SpaceComponent ();
		raiz.add (space, BorderLayout.CENTER);
	
		// setSize (800, 600); // não usado porque a barra de título "come" parte da altura da janela
		pack ();                                         // a janela se ajusta ao tamanho do SpaceComponent (800 x 600 exatos)
		setResizable (false);                            // o enunciado pede tamanho FIXO
		setDefaultCloseOperation (EXIT_ON_CLOSE);        // fechar a janela encerra o programa (e o thread do ciclo)
		setVisible (true);                               // sempre por último na montagem da janela
		
	}

	// // MÉTODO TEMPORÁRIO APENAS PARA TESTE
	// public static void main (String[] args) {
	// 	new JanelaPrincipal ();
	// }

}