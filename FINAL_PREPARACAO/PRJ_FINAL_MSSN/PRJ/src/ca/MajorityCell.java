package ca;

import tools.Histogram;


/**
 * representa uma celula que ira usar a regra da maioria
 * e extende da classe cellua tendo um histograma associado a cada cellula
 */
public class MajorityCell extends Cell{
	private Histogram hist;

	public MajorityCell(CellularAutomata ca, int row, int col) {
		super(ca, row, col);
	}

	/**
	 * a celula busca os seus vizinhos e ve em que estado estao guardando em um array e
	 * postermente faz o calculo do histograma para saber qual E a masi votada, usando
	 * o array criado e o numero de estados ao qual as celulas fazem parte
	 */
	public void computeHistogram() {
		Cell[] neighbors = getNeighbors();
		int[] data = new int[neighbors.length];
		for(int i=0; i<neighbors.length; i++) {
			data[i] = neighbors[i].getState();
		}
		hist = new Histogram(data, ca.nStates);
	}

	/**
	 * Altera a o atributo da celula para a mais votada e retorna um boleano para saber
	 * se a mesma mudou de estado
	 * @return
	 */
	public boolean applyMajorityRule() {
		int mode = hist.getMode(0);
		boolean changed = false;
		if(getState() != mode) {
			setState(mode);
			changed = true;
		}
		return changed;
	}
}
