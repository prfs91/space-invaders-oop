package space_invaders.jogo;

import java.util.ArrayList;

import space_invaders.configuracao.Configuracao;
import space_invaders.modelos.Desenhavel;
import space_invaders.modelos.ET;
import space_invaders.modelos.Nave;
import space_invaders.modelos.Projetil;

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

	// projéteis e ciclo
	private ArrayList<Projetil> projeteis = new ArrayList<Projetil> ();  // mísseis E bombas na mesma lista (polimorfismo)
	private int contadorDeCiclos = 0;
	private boolean disparoPedido = false;               // o teclado só "pede"; quem cria o míssil é o ciclo
	private boolean pausado = false;                     // tecla P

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

		projeteis = new ArrayList<Projetil> ();
		disparoPedido = false;
		pausado = false;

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
		desenhaveis.addAll (projeteis);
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
		if (pausado) return;                             // pausado, a nave não se mexe
		nave.moverParaEsquerda ();
	}

	/** Seta direita: a nave anda 30 px para a direita. */
	public void moverNaveParaDireita () {
		if (pausado) return;                             // pausado, a nave não se mexe
		nave.moverParaDireita ();
	}

	/** Espaço: pede um míssil. Ele nasce no próximo ciclo (no máximo um por ciclo). */
	public void pedirDisparo () {
		if (pausado) return;                             // pausado, a nave não atira
		disparoPedido = true;
	}

	/**
	 * UM ciclo do jogo, na ordem da seção 1 do enunciado:
	 * mover, conferir quem fica e eliminar os demais.
	 */
	public void executarCiclo () {
		if (pausado) return;                             // "o jogo é suspenso se a tecla p for pressionada"
		contadorDeCiclos++;
		ArrayList<Projetil> projeteisNovos = new ArrayList<Projetil> ();  // o que nascer neste ciclo entra no fim
		moverProjeteis ();
		if (disparoPedido) {
			projeteisNovos.add (nave.atirar ());         // POLIMORFISMO: Atirador.atirar () devolve um Missil
			disparoPedido = false;
		}
		limparElementos (projeteisNovos);
	}

	/** Mísseis sobem e bombas descem 10 px: cada um sabe o seu sentido (polimorfismo). */
	private void moverProjeteis () {
		for (Projetil projetil : projeteis) {
			projetil.seMover ();                         // como animais.get(i).seMover() da aula
		}
	}

	/**
	 * Monta listas NOVAS só com quem continua no jogo e troca as antigas
	 * (regra de ouro: nunca remover de uma lista que outra parte do programa 
	 * pode estar percorrendo).
	 * @param projeteisNovos projéteis que nasceram neste ciclo
	 */
	private void limparElementos (ArrayList<Projetil> projeteisNovos) {
		ArrayList<Projetil> projeteisQueContinuam = new ArrayList<Projetil> ();
		for (Projetil projetil : projeteis) {
			if (projetil.isAtivo () && !projetil.isForaDaTela ()) projeteisQueContinuam.add (projetil);
		}
		projeteisQueContinuam.addAll (projeteisNovos);
		projeteis = projeteisQueContinuam;
	}

	/** Liga/desliga a pausa. Inversão de boolean (como no exemplo da aula em alteradoQuandoB1Acionado = !alteradoQuandoB1Acionado) */
	public void alternarPausa () {
		pausado = !pausado;
	}

	public boolean isPausado() {
		return pausado;
	}
	
}