package space_invaders.modelos;

import java.awt.Color;
import java.awt.Graphics2D;

import space_invaders.configuracao.Configuracao;

/**
 * Míssil disparado pela nave.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class Missil extends Projetil {

	/**
	 * @param x posição horizontal (já centralizada no "nariz" da nave)
	 * @param y posição vertical (logo acima da nave)
	 */

	public Missil (int x, int y) {
		super (x, y);
	}

	/** Sobe 10 px (o y diminui porque o eixo vertical cresce para baixo) */
	@Override
	public void seMover () {
		setY (getY () - DESLOCAMENTO);
	}

	/** os mísseis serão eliminados quando adentrarem no cabeçalho */
	@Override
	public boolean isForaDaTela () {
		return getY () < Configuracao.ALTURA_CABECALHO;
	}

	/** Forma usada quando não há imagem: um "risco" amarelo */
	@Override
	protected void desenharForma (Graphics2D g) {
		g.setColor (Color.YELLOW);
		g.fillRect (getX () + 5, getY (), 5, getAltura ());
	}

	@Override
	public String descrever () {
		return "Míssil " + super.descrever ();           // super.metodo ()
	}
}