package space_invaders.jogo;

import java.util.ArrayList;

import space_invaders.configuracao.Configuracao;
import space_invaders.modelos.Desenhavel;
import space_invaders.modelos.ET;
import space_invaders.modelos.Nave;

/**
 * Estado e regras do Space Invaders: a nave, os ETs, o placar e o nível.
 * Não desenha nada: só guarda o estado e aplica as regras.
 *
 * Regra das listas: uma lista que já está em uso nunca é alterada.
 * Quando algo muda, monta-se uma lista NOVA e troca-se a referência
 * (assim quem estiver percorrendo a lista antiga não é atrapalhado).
 *
 * @author Pamella Roberta Ferreira da Silva
 */

public class Jogo {

	private Nave nave;
	private ArrayList<ET> ets = new ArrayList<ET> ();
	private int placar = 0;
	private int nivel = 1;

	/**
	 * Cria um jogo novo, no nível 1.
	 */
	public Jogo () {
		reiniciar ();
	}

	/**
	 * Zera o jogo e recomeça no nível 1.
	 */

	public void reiniciar () {
		placar = 0;
		nivel = 1;
		nave = new Nave ();

		criarRodadaDeETs ();
	}

	/**
	 * Cria a leva de 4 linhas x 12 ETs, começando 2 células (100 px)
	 * da borda esquerda, logo abaixo do cabeçalho.
	 */

	public void criarRodadaDeETs () {
		ArrayList<ET> novosETs = new ArrayList<ET> ();
		for (int linha = 0; linha < Configuracao.LINHAS_DE_ETS; linha++) {
			for (int coluna = 0; coluna < Configuracao.ETS_POR_LINHA; coluna++) {
				int x = Configuracao.MARGEM_INICIAL + coluna * Configuracao.TAMANHO_DA_CELULA;
				int y = Configuracao.ALTURA_CABECALHO + Configuracao.ESPACAMENTO + linha * Configuracao.TAMANHO_DA_CELULA;
				novosETs.add (new ET (x, y, nivel));     // pontos = nível: 1 ponto no nível 1 + extras depois
			}
		}
		ets = novosETs;                                  // troca a lista inteira de uma vez
	}

	/**
	 * Lista com tudo o que deve ser desenhado. É uma lista NOVA a cada chamada,
	 * então o SpaceComponent pode percorrê-la sem perigo.
	 * @return os ETs e a nave, todos vistos como Desenhavel
	 */

	public ArrayList<Desenhavel> getDesenhaveis () {
		ArrayList<Desenhavel> desenhaveis = new ArrayList<Desenhavel> ();
		desenhaveis.addAll (ets);
		desenhaveis.add (nave);
		return desenhaveis;
	}

	public int getPlacar() {
		return placar;
	}

	public int getNivel() {
		return nivel;
	}

	/** Seta esquerda: a nave anda 30 px para a esquerda. */
	public void moverNaveParaEsquerda () {
		nave.moverParaEsquerda ();
	}

	/** Seta direita: a nave anda 30 px para a direita. */
	public void moverNaveParaDireita () {
		nave.moverParaDireita ();
	}
	
}