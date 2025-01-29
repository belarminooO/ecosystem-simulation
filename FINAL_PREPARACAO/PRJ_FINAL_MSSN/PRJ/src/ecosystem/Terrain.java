package ecosystem;

import ca.MajorityCA;
import physics.Body;
import processing.core.PApplet;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.List;


/**
 * A classe Terrain representa o terreno do ecossistema.
 * composto por células chamadas (patch)
 */
public class Terrain extends MajorityCA {

	/**
	 * Construtor
	 *
	 * @param p   Referência ao ambiente Processing.
	 * @param plt Objeto {@link SubPlot} para ajuste de coordenadas e escalas.
	 */
	public Terrain(PApplet p, SubPlot plt) {
		super(p, plt, WorldConstants.NROWS, WorldConstants.NCOLS, WorldConstants.NSTATES, 1);
	}



	/**
	 * Metodo responsável por inicializar as células do terreno.
	 * Cada célula é representada por um {@link Patch} e recebe um tempo aleatório de regeneração.
	 * Após a criação das células, os vizinhos de cada célula são configurados usando a vizinhança de Moore.
	 */
	@Override
	protected void createCells(){
		int minRT = (int) (WorldConstants.REGENERATION_TIME[0]*1000);
		int maxRT = (int) (WorldConstants.REGENERATION_TIME[1]*1000);
		for (int i = 0; i < nrows; i++) {
			for (int j = 0; j < ncols; j++) {
				int timeToGrow = (int) (minRT+(maxRT-minRT)*Math.random());
				cells[i][j] = new Patch(this, i, j, timeToGrow);
			}
		}
		setMooreNeighbors();
	}


	/**
	 * Percorre todas as células do terreno e chama o metodo  regenerate em cada Patch.
	 * responsavel por permitir a regeneração de comida nas células férteis ao longo do tempo.
	 */
	public void regenerate(){
		for (int i = 0; i < nrows; i++) {
			for (int j = 0; j < ncols; j++) {
				((Patch)cells[i][j]).regenerate();
			}
		}
	}

	/**
	 * retorna uma lista de obstáculos presentes no terreno.
	 * @return Lista de obstáculos presentes no terreno.
	 */
	public List<Body> getObstacles() {
		List<Body> bodies = new ArrayList<Body>();
		for (int i = 0; i < nrows; i++) {
			for (int j = 0; j < ncols; j++) {
				if (cells[i][j].getState() == WorldConstants.PatchType.OBSTACLE.ordinal()){
					Body b = new Body(this.getCenterCell(i, j));
					bodies.add(b);
				}
			}
		}
		return bodies;
	}




}
