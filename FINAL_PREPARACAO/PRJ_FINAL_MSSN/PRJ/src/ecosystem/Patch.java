package ecosystem;

import ca.MajorityCell;



/**
 * A classe Patch representa uma célula do terreno no ecossistema.
 * Um Patch pode ser fértil e regenerar comida após um período.
 */
public class Patch extends MajorityCell {

	private long eatenTime;
	private int timeToGrow;

	/**
	 * Construtor da classe Patch.
	 *
	 * @param terrain    Referência ao terreno ao qual o patch pertence.
	 * @param row        Índice da linha onde o patch está localizado.
	 * @param col        Índice da coluna onde o patch está localizado.
	 * @param timeToGrow Tempo necessário para o patch regenerar comida.
	 */
	public Patch(Terrain terrain, int row, int col, int timeToGrow) {
		super(terrain, row, col);
		this.timeToGrow = timeToGrow;
		eatenTime = System.currentTimeMillis();
	}


	/**
	 * Define o estado do Patch como fértil.
	 * metedo  chamado quando a comida do patch é consumida.
	 */
	public void setFertile(){
		state = WorldConstants.PatchType.FERTILE.ordinal();
		eatenTime = System.currentTimeMillis();
	}


	 /**
	 * Regenera o Patch se ele estiver no estado fértil e o tempo necessário já tiver passado.
	 * Se o tempo desde a última vez que foi consumido exceder `timeToGrow`,
	 * o patch muda para o estado FOOD
	 */
	public void regenerate(){
		if (state == WorldConstants.PatchType.FERTILE.ordinal()
				&& System.currentTimeMillis() > (eatenTime + timeToGrow)){
			state = WorldConstants.PatchType.FOOD.ordinal();
		}
	}
}
