package ecosystem;

import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.SubPlot;




/**
 * A classe representa um predador no ecossistema.
 * Um predador pode se movimentar, caçar presas e se reproduzir.
 *
 */
public class Predator extends Animal{

	private PApplet parent;
	private SubPlot plt;
	protected PImage img;

	/**
	 * Construtor para criar um predador sem mutação (predadores iniciais).
	 *
	 * @param pos           Posição inicial do predador.
	 * @param predatorVel   Velocidade máxima do predador.
	 * @param predatorForce Força máxima do predador.
	 * @param predatormass  Massa do predador.
	 * @param predatorradius Raio do predador.
	 * @param color         Cor do predador.
	 * @param parent        Referência ao ambiente Processing.
	 * @param plt           Objeto {@link SubPlot} para ajuste de coordenadas.
	 * @param img           Imagem representativa do predador.
	 */
	protected Predator(PVector pos, float predatorVel, float predatorForce, float predatormass, float predatorradius, int color, PApplet parent, SubPlot plt, PImage img) {
		super(pos, predatorVel, predatorForce, predatormass, predatorradius, color, parent, plt);
		this.parent = parent;
		this.plt = plt;
		energy = WorldConstants.INI_PREDATOR_ENERGY;
		this.img = img;
	}

	/**
	 * Construtor para criar um predador considerando mutação (reproducao).
	 * O novo predador pode ter características ligeiramente diferentes do original.
	 *
	 * @param predator Predador pai/mãe a ser clonado.
	 * @param mutate   Define se o novo predador terá mutações.
	 * @param parent   Referência ao ambiente Processing.
	 * @param plt      Objeto SubPlot para ajuste de coordenadas.
	 * @param img      Imagem representativa do predador.
	 */
	protected Predator(Predator predator, boolean mutate, PApplet parent, SubPlot plt, PImage img) {
		super(predator, mutate, parent, plt);
		this.parent = parent;
		this.plt = plt;
		energy = WorldConstants.INI_PREDATOR_ENERGY;
		this.img = img;
	}


	/**
	 *  permite ao predador caçar e consumir presas
	 * Se o predador estiver próximo o suficiente do alvo, ele o elimina e ganha energia.
	 *
	 * @param terrain Referência ao Terrain, onde ocorre a caça.
	 * @param target  Presa que está sendo caçada.
	 */
	@Override
	public void eat(Terrain terrain, Animal target){
		if (target != null) {
			if (!(target.isDead())) {
				float dist = PVector.dist(pos, target.getPos());
				if (dist < 3 * target.getRadius()) {
					energy += WorldConstants.ENERGY_FROM_PREY;
					target.setDead(true);
				}
			}
		}
	}


	/**
	 * responsável pela reprodução do predador.
	 * Se ele tiver energia suficiente, gera um novo predador e reduz sua energia.
	 *
	 * @param mutate Define se o novo predador terá mutação genética.
	 * @return Um novo predador se houver energia suficiente, ou {@code null} caso contrário.
	 */

	@Override
	public Animal reproduce(boolean mutate) {
		Animal child = null;
		if (energy > WorldConstants.PREDATOR_ENERGY_TO_REPRODUCE){
			energy -= WorldConstants.INI_PREDATOR_ENERGY;
			child = new Predator(this, mutate, parent, plt, img);
			if (mutate) child.mutateBehaviors();
		}
		return child;
	}



	/**
	 * Exibe a imagem do predador...
	 *
	 * @param p   Referência ao ambiente Processing.
	 * @param plt Objeto {@link SubPlot} para ajuste de coordenadas.
	 */
	@Override
	public void display(PApplet p, SubPlot plt) {
		float[] pp = plt.getPixelCoord(pos.x, pos.y);
		p.image(img, pp[0]-15f, pp[1]-15f, 30f, 30f);
	}

}
