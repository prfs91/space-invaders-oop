package space_invaders.configuracao;

/**
 * Constantes globais do Space Invaders. Todos os valores vêm do enunciado
 * do projeto disponibilizado no SIGAA. Se algum valor mudar, altere-o aqui
 * e o jogo inteiro acompanhará.
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class Configuracao {

	// ------------ Tela (800x600 pixels) ------------
	/** Largura da área do jogo, em pixels. */
	public static final int LARGURA_TELA = 800;
	/** Altura da área do jogo, em pixels. */
	public static final int ALTURA_TELA = 600;
	/** Altura do cabeçalho com placar e nível. */
	public static final int ALTURA_CABECALHO = 60;
	/** Texto da barra de título da janela. */
	public static final String TITULO = "Space Invaders por Roberta Ferreira";

	// ------------ Formação dos ETs (seção 3 do enunciado) ------------

	/** Quantidade de linhas de ETs no início de cada nível. */
	public static final int LINHAS_DE_ETS = 4;
	/** Quantidade de ETs em cada linha. */
	public static final int ETS_POR_LINHA = 12;
	/** Espaço entre os ETs: 5 px na largura e na altura. */
	public static final int ESPACAMENTO = 5;
	/** Cada "célula" tem 50 px: 45 px do ET + 5 px de espaço (800 / 50 = 16 células por linha). */
	public static final int TAMANHO_DA_CELULA = 50;
	/** Os ETs começam afastados 2 células (100 px) da borda esquerda. */
	public static final int MARGEM_INICIAL = 2 * TAMANHO_DA_CELULA;

	// ------------ Ciclo de jogo (seção 1 do enunciado) ------------

	/** Intervalo entre dois ciclos do jogo, em milissegundos. */
	public static final int INTERVALO_DO_CICLO = 100;

}