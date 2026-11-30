package space_invaders.modelos;

/**
 * Qualquer objeto que dispara projéteis.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public interface Atirador {

	/**
	 * Cria o projétil já na posição certa (o nariz da nave ou a parte de baixo do ET).
	 * @return o projétil disparado
	 */

	public Projetil atirar ();

}