package space_invaders.modelos;

import java.awt.Graphics2D;

/**
 * Qualquer objeto que o SpaceComponent consegue desenhar.
 *
 * @author Pamella Roberta ferreira da Silva
 */

public interface Desenhavel {

	/**
	 * Desenha o objeto no gráfico recebido.
	 * @param g o "pincel" do componente
	 */

	public void desenharSe (Graphics2D g);
}