package ecosystem;


import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.SubPlot;



/**
 * A classe prey representa uma presa no ecossistema.
 * As presas podem se mover, buscar comida e se reproduzir.
 */
public class Prey extends Animal {

	private PApplet p;
	private SubPlot plt;
	protected PImage img;

	/**
	 * Construtor para criar uma presa sem mutação (presas iniciais).
	 *
	 * @param pos       Posição inicial da presa.
	 * @param preyVel   Velocidade máxima da presa.
	 * @param preyForce Força máxima da presa.
	 * @param preyMass  Massa da presa.
	 * @param preySize  Tamanho da presa.
	 * @param color     Cor da presa.
	 * @param p    Referência ao ambiente Processing.
	 * @param plt       Objeto {@link SubPlot} para ajuste de coordenadas.
	 * @param img       Imagem representativa da presa.
	 */
	public Prey(PVector pos, float preyVel, float preyForce, float preyMass, float preySize, int color, PApplet p, SubPlot plt, PImage img) {
		super(pos, preyVel, preyForce, preyMass, preySize, color, p, plt);
		this.p = p;
		this.plt = plt;
		energy = WorldConstants.INI_PREY_ENERGY;
		this.img = img;
	}

	/**
	 * Construtor para criar uma presa considerando mutação.(reproducao)
	 *
	 * @param prey   Presa pai/mãe a ser clonada.
	 * @param mutate Define se a nova presa terá mutações.
	 * @param p Referência ao ambiente Processing.
	 * @param plt    Objeto {@link SubPlot} para ajuste de coordenadas.
	 * @param img    Imagem representativa da presa.
	 */
	public Prey(Prey prey, boolean mutate, PApplet p, SubPlot plt, PImage img) {
		super(prey, mutate, p, plt);
		this.p = p;
		this.plt = plt;
		energy = WorldConstants.INI_PREY_ENERGY;
		this.img = img;
	}



	/**
	 * eat, Método que permite à presa se alimentar de comida disponível no terreno.
	 * Se a presa estiver sobre um {@code Patch} de comida, ela ganha energia e torna o patch fértil.
	 *
	 * @param terrain Referência ao {@link Terrain}, onde ocorre a alimentação.
	 * @param target  Esse parâmetro não é utilizado, pois presas se alimentam diretamente do ambiente.
	 */

	@Override
	public void eat(Terrain terrain, Animal target){
		Patch patch = (Patch) terrain.world2Cell(this.pos.x, this.pos.y);
		if (patch.getState() == WorldConstants.PatchType.FOOD.ordinal()){
			energy += WorldConstants.ENERGY_FROM_PLANT;
			patch.setFertile();
		}
	}


	/**
	 * ele E responsavel pela reproduvao das presas
	 * Se ela tiver energia suficiente, gera uma nova presa e reduz sua energia.
	 *
	 * @param mutate Define se a nova presa terá mutação genética.
	 * @return Uma nova presa se houver energia suficiente, ou {@code null} caso contrário.
	 */
	@Override
	public Animal reproduce(boolean mutate){
		Animal child = null;
		if (energy > WorldConstants.PREY_ENERGY_TO_REPRODUCE){
			energy -= WorldConstants.INI_PREY_ENERGY;
			child = new Prey(this, mutate, p, plt, img);
			if (mutate) child.mutateBehaviors();
		}
		return child;
	}




	/**
	 * metodo para desenhar a imagem do predador
	 *
	 * @param p   Referência ao ambiente Processing.
	 * @param plt Objeto {@link SubPlot} para ajuste de coordenadas.
	 */
	@Override
	public void display(PApplet p, SubPlot plt) {
		float[] pp = plt.getPixelCoord(pos.x, pos.y);
		p.image(img, pp[0]-10f, pp[1]-10f, 20f, 20f);
	}


}
