package space_invaders.modelos;

import java.awt.Color;
import java.awt.Graphics2D;

import space_invaders.configuracao.Configuracao;

/**
 * Nave espacial do jogador.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class Nave extends ElementoGrafico implements Atirador {

	/** Nave de 45 x 45 px */
	public static final int TAMANHO = 45;
	/** Cada aperto de seta move a nave 30 px */
	public static final int PASSO = 30;

	/**
	 * A nave começa no centro do fundo da tela
	 */

	public Nave () {
		super ((Configuracao.LARGURA_TELA - TAMANHO) / 2,    // centro: (800 - 45) / 2 = 377
				Configuracao.ALTURA_TELA - TAMANHO,          // colada no fundo: 600 - 45 = 555
				TAMANHO);                                    // construtor sobrecarregado (quadrado)
	}

	/** Anda 30 px para a esquerda, parando na borda. */
	public void moverParaEsquerda () {
		int novoX = getX () - PASSO;
		if (novoX < 0) novoX = 0;                        // if de uma linha
		setX (novoX);
	}

	/** Anda 30 px para a direita, parando na borda. */
	public void moverParaDireita () {
		int novoX = getX () + PASSO;
		if (novoX > Configuracao.LARGURA_TELA - TAMANHO) novoX = Configuracao.LARGURA_TELA - TAMANHO;
		setX (novoX);
	}

	/**
	 * Solta um míssil que sai do "nariz" da nave (no centro, logo acima dela).
	 * @return o novo míssil
	 */
	@Override

	public Projetil atirar () {
		int xDoNariz = getX () + (TAMANHO - Projetil.LARGURA) / 2;  // (45 - 15) / 2 = 15 px para dentro
		int yAcimaDaNave = getY () - Projetil.ALTURA;
		return new Missil (xDoNariz, yAcimaDaNave);      // devolve um Missil onde se espera um Projetil (polimorfismo)
	}

	/** Forma usada quando não há imagem: asas, corpo e cabine */
	@Override
	protected void desenharForma (Graphics2D g) {
		g.setColor (Color.CYAN);
		g.fillRect (getX (), getY () + 25, TAMANHO, 20);           // asas
		g.fillRect (getX () + 17, getY () + 5, 11, 25);            // corpo
		g.setColor (Color.BLUE);
		g.fillOval (getX () + 17, getY (), 11, 11);                // cabine
	}

	@Override
	public String descrever () {
		return "Nave " + super.descrever ();
	}
}