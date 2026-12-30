package space_invaders.modelos;

import java.awt.Color;
import java.awt.Graphics2D;

/**
 * Extraterrestre invasor.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class ET extends ElementoGrafico implements Atirador, Pontuavel {

	/** ET de 45 x 45 px */
	public static final int TAMANHO = 45;
	/** Código da direção para a direita */
	public static final int DIREITA = 0;
	/** Código da direção para a esquerda */
	public static final int ESQUERDA = 1;
	/** Cada deslocamento lateral anda 1 célula (50 px). O enunciado não define esse passo: decisão do projeto. */
	public static final int PASSO_HORIZONTAL = 50;
	/** Ao chegar na borda, todos descem 50 px */
	public static final int PASSO_VERTICAL = 50;

	private int pontos;                                  // quanto este ET vale

	/**
	 * @param x posição horizontal
	 * @param y posição vertical
	 * @param pontos quanto vale eliminar este ET
	 */

	public ET (int x, int y, int pontos) {
		super (x, y, TAMANHO);                           // construtor sobrecarregado (quadrado)
		this.pontos = pontos;
	}

	/**
	 * Move o ET (serve tanto para andar de lado quanto para descer).
	 * @param deslocamentoX quanto andar na horizontal (negativo = esquerda)
	 * @param deslocamentoY quanto andar na vertical (positivo = para baixo)
	 */

	public void deslocar (int deslocamentoX, int deslocamentoY) {
		setX (getX () + deslocamentoX);
		setY (getY () + deslocamentoY);
	}

	/**
	 * Solta uma bomba que sai de baixo do ET, centralizada.
	 * @return a nova bomba
	 */

	@Override

	public Projetil atirar () {
		int xCentralizado = getX () + (TAMANHO - Projetil.LARGURA) / 2;
		int yAbaixoDoET = getY () + TAMANHO;
		return new Bomba (xCentralizado, yAbaixoDoET);   // devolve uma Bomba onde se espera um Projetil
	}

	@Override

	public int getPontos () {
		return pontos;
	}

	/** Forma usada quando não há imagem: corpo verde, pernas e olhos */
	@Override

	protected void desenharForma (Graphics2D g) {
		g.setColor (Color.GREEN);
		g.fillOval (getX () + 5, getY () + 5, 35, 30);             // corpo
		g.fillRect (getX () + 8, getY () + 30, 6, 12);             // perna esquerda
		g.fillRect (getX () + 31, getY () + 30, 6, 12);            // perna direita
		g.setColor (Color.BLACK);
		g.fillOval (getX () + 13, getY () + 13, 7, 7);             // olhos
		g.fillOval (getX () + 25, getY () + 13, 7, 7);
	}

	@Override
	
	public String descrever () {
		return "ET " + super.descrever ();
	}
}