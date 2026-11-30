package space_invaders.modelos;

import java.awt.Color;
import java.awt.Graphics2D;

import space_invaders.configuracao.Configuracao;

/**
 * Bomba solta por um ET.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class Bomba extends Projetil {

	/**
	 * @param x posição horizontal (já centralizada embaixo do ET)
	 * @param y posição vertical (logo abaixo do ET)
	 */

	public Bomba (int x, int y) {
		super (x, y);
	}

	/** Desce 10 px (o y aumenta). */
	@Override
	public void seMover () {
		setY (getY () + DESLOCAMENTO);
	}

	/** as bombas serão eliminadas se passarem do fundo da tela */
	@Override
	public boolean isForaDaTela () {
		return getY () > Configuracao.ALTURA_TELA;
	}

	/** Forma usada quando não há imagem: uma gota vermelha */
	@Override
	protected void desenharForma (Graphics2D g) {
		g.setColor (Color.RED);
		g.fillOval (getX (), getY (), getLargura (), getAltura ());
	}

	@Override
	public String descrever () {
		return "Bomba " + super.descrever ();
	}
}