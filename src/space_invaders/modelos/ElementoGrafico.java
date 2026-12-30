package space_invaders.modelos;

import java.awt.Graphics2D;

/**
 * Tudo o que aparece na área do jogo e ocupa um retângulo: nave, ETs, mísseis e bombas.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public abstract class ElementoGrafico implements Desenhavel {

	private int x;                                       // canto superior esquerdo (horizontal)
	private int y;                                       // canto superior esquerdo (vertical: cresce para BAIXO)
	private int largura;
	private int altura;
	private boolean ativo = true;                        // false = foi eliminado e sai do jogo no fim do ciclo

	/**
	 * Construtor para elementos retangulares (mísseis e bombas: 15 x 30).
	 * @param x posição horizontal
	 * @param y posição vertical
	 * @param largura largura em pixels
	 * @param altura altura em pixels
	 */

	public ElementoGrafico (int x, int y, int largura, int altura) {
		this.x = x;                                      // this.atributo = parametro (Livro.java)
		this.y = y;
		this.largura = largura;
		this.altura = altura;
	}

	/**
	 * Construtor SOBRECARREGADO para elementos quadrados (nave e ETs: 45 x 45).
	 * Mesmo nome, parâmetros diferentes
	 * @param x posição horizontal
	 * @param y posição vertical
	 * @param tamanho largura e altura
	 */

	public ElementoGrafico (int x, int y, int tamanho) {
		this.x = x;
		this.y = y;
		this.largura = tamanho;
		this.altura = tamanho;
	}

	// ---- get/set gerados pela IDE, no Eclipse (Source > Generate Getters and Setters).
	// ---- No VS Code: botão direito no código > Source Action... > Generate Getters and Setters.
	public int getX() {
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	public int getLargura() {
		return largura;
	}
	public int getAltura() {
		return altura;
	}
	public boolean isAtivo() {
		return ativo;
	}
	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}

	/**
	 * Marca o elemento como eliminado. Ele não some na hora: a limpeza
	 * acontece no fim do ciclo.
	 */

	public void eliminar () {
//		this.ativo = false;
		setAtivo (false);
	}

	/**
	 * Diz se este elemento encosta em outro (interseção de dois retângulos).
	 * Analogia: duas caixas NÃO se tocam se uma está totalmente à esquerda,
	 * à direita, acima ou abaixo da outra; em qualquer outro caso, se tocam.
	 * @param outro o outro elemento
	 * @return true se os dois retângulos se sobrepõem
	 */

	public boolean intersecta (ElementoGrafico outro) {
		return x < outro.getX () + outro.getLargura ()   // a minha esquerda vem antes da direita dele
			&& outro.getX () < x + largura               // a esquerda dele vem antes da minha direita
			&& y < outro.getY () + outro.getAltura ()    // o meu topo está acima da base dele
			&& outro.getY () < y + altura;               // o topo dele está acima da minha base
	}

	@Override
	public void desenharSe (Graphics2D g) {

		desenharForma (g);                               // POLIMORFISMO: roda a versão da classe filha

	}

	/**
	 * Cada filha decide a sua forma (fillRect / fillOval, como Quadrinho e Bolinha).
	 * protected: só as classes filhas (e o próprio pacote) enxergam.
	 * @param g o "pincel"
	 */

	protected abstract void desenharForma (Graphics2D g);

	/**
	 * Texto com a posição. As filhas redefinem acrescentando o próprio nome
	 * @return a posição em texto, por exemplo "(100, 65)"
	 */
	public String descrever () {
		return "(" + x + ", " + y + ")";
	}
}
