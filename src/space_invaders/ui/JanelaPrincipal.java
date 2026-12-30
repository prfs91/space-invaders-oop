package space_invaders.ui;

import java.awt.BorderLayout;
import java.awt.Container;

import javax.swing.JFrame;

import space_invaders.configuracao.Configuracao;
import space_invaders.jogo.CicloDeJogo;
import space_invaders.jogo.Jogo;

/**
 * Janela principal do Space Invaders.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class JanelaPrincipal extends JFrame {

	// JFrame é Serializable: sem este número o VS Code (e o Eclipse) mostra um aviso (warning).
	private static final long serialVersionUID = 1L;

	/** O componente único onde o jogo é desenhado. */
	private SpaceComponent space;

	private Jogo jogo;                                   // o modelo (regras e estado do jogo)

	/**
	 * Monta a janela e liga todas as peças do jogo.
	 */
	public JanelaPrincipal () {
		super (Configuracao.TITULO);                     // super ("Título"): construtor de JFrame
		Container raiz = getContentPane ();              // a "raiz" da árvore de componentes
		space = new SpaceComponent ();
		raiz.add (space, BorderLayout.CENTER);

		// cria o modelo e entrega ao componente que desenha
		jogo = new Jogo ();
		space.setJogo (jogo);

		space.addKeyListener (new ControleDoTeclado (jogo, space));  // forma 1 de ouvinte (arquivo separado)

		// setSize (800, 600); // não usado porque a barra de título "come" parte da altura da janela
		pack ();                                         // a janela se ajusta ao tamanho do SpaceComponent (800 x 600 exatos)
		setResizable (false);                            // o enunciado pede tamanho FIXO
		setDefaultCloseOperation (EXIT_ON_CLOSE);        // fechar a janela encerra o programa (e o thread do ciclo)
		setVisible (true);                               // sempre por último na montagem da janela
		
		space.grabFocus ();                              // Como em Picasso.java da aula, o teclado vai para o jogo
		
		// o ciclo roda em um thread separado (slide 2 de Threads: não travar a interface)
		CicloDeJogo cicloDeJogo = new CicloDeJogo (jogo, space);
//		cicloDeJogo.run ();   // NÃO: rodaria no thread atual e travaria tudo (threads/Main.java)
		cicloDeJogo.start ();                            // start cria o thread de verdade, e é ele que chama o run
	
	}

}