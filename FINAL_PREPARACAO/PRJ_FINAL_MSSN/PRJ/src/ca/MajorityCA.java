package ca;

import processing.core.PApplet;
import tools.SubPlot;


/**
 *MajorityCA E um automato que ira usar as celulas que aplciam a regra da maioria
 */
public class MajorityCA extends CellularAutomata{
	public MajorityCA(PApplet p, SubPlot plt, int nrows, int ncols, int nStates, int radiusNeigh) {
		super(p, plt, nrows, ncols, nStates, radiusNeigh);
	}


	/**
	 * faz se o override do metodo pois agora estamos a criar
	 * um tipo de cellulas para a regra da maioria(MajorityCell)
	 */
	@Override
	protected void createCells() {
		for(int i=0; i<nrows; i++) {
			for(int j=0; j<ncols; j++) {
				cells[i][j] = new MajorityCell(this, i, j);
			}
		}
		setMooreNeighbors();
	}

	/**
	 * Metodo para aplicar a regra da maioria, com 2 finaliddades
	 * aplicar a regra da maioria para todas as celulas.
	 *
	 * 1 ciclo - em que a cellula olha para os vizinhos e calcula o
	 * o seu histograma, sem alterar o estado da mesma
	 *
	 * 2 ciclo - em que sim,E aplicada a regra da maioria,
	 * em que retorna um booleando, True se alguma celula muda
	 * e se for o contrario retorna false, isso para ajuda a identificar
	 * se foi ou nao atingido o ponto de equilibrio.
	 * @return
	 */
	public boolean majorityRule() {
		for(int i=0; i<nrows; i++) {
			for(int j=0; j<ncols; j++) {
				((MajorityCell) cells[i][j]).computeHistogram();
			}
		}
		boolean anyChanged = false;
		for(int i=0; i<nrows; i++) {
			for(int j=0; j<ncols; j++) {
				boolean changed = ((MajorityCell) cells[i][j]).applyMajorityRule();
				if(changed) anyChanged = true;
			}
		}
		return anyChanged;
	}

}

