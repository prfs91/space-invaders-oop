package space_invaders.modelos;

/**
 * Tudo o que é disparado e anda sozinho a cada ciclo: mísseis e bombas.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public abstract class Projetil extends ElementoGrafico {

	/** Largura de mísseis e bombas */
	public static final int LARGURA = 15;
	/** Altura de mísseis e bombas. */
	public static final int ALTURA = 30;
	/** Quanto um projétil anda a cada ciclo. */
	public static final int DESLOCAMENTO = 10;

	/**
	 * @param x posição horizontal
	 * @param y posição vertical
	 */

	public Projetil (int x, int y) {
		super (x, y, LARGURA, ALTURA);                   // chama o construtor de 4 parâmetros da mãe
	}

	/** Anda um passo (o míssil para cima, a bomba para baixo). */
	public abstract void seMover ();

	/**
	 * @return true se o projétil já saiu da área em que ele vale
	 */

	public abstract boolean isForaDaTela ();
}