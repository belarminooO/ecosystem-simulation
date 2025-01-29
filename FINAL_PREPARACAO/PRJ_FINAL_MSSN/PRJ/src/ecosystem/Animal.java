package ecosystem;

import boids.*;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.SubPlot;




/**
 * Classe abstrata que representa um animal no ecossistema.
 */
public abstract class   Animal extends Boid implements IAnimal {
	protected float energy;
	private Animal target;

	protected PImage img;

	/**
	 * Construtor para a criacao dos animais iniciais
	 * @param pos Posição inicial do animal.
	 * @param vel Velocidade inicial do animal.
	 * @param mForce Força máxima aplicada ao animal.
	 * @param mass  Massa do animal.
	 * @param radius Raio do animal.
	 * @param color  Cor do animal.
	 * @param p Referência ao ambiente Processing.
	 * @param plt  Objeto SubPlot para conversão de coordenadas.
	 */

	protected Animal(PVector pos, float vel, float mForce, float mass, float radius, int color, PApplet p, SubPlot plt){
		super(pos, vel, mForce, mass, radius, color, plt, p);

	}

	/**
	 * construtor para a clonagem desses animas iniciais
	 * ao se reproduzirem, podendo ter mutacao ou nao
	 *
	 * @param animal  Animal pai/mãe que será clonado.
	 * @param mutate  Define se o novo animal terá mutações.
	 * @param p       Referência ao ambiente Processing.
	 * @param plt     Objeto para conversão de coordenadas.
	 */

	protected Animal(Animal animal, boolean mutate, PApplet p, SubPlot plt){
		super(animal.pos, animal.getMass(), animal.radius, animal.color, plt, p);

		for (Behavior b : animal.behaviors){
			this.addBehavior(b);
		}
		if (animal.eye != null){
			eye = new Eye(this, animal.eye);
		}

		dna = new DNA(animal.dna, mutate);
	}


	/**
	 * metodo que reduz a energia dos animais  conforme ele se movimenta ou colide com obstáculos.
	 * A perda de energia é proporcional à massa e velocidade do animal.
	 * @param dt
	 * @param terrain
	 */
	@Override
	public void energy_consumption(float dt, Terrain terrain) {

		energy -= getMass()*Math.pow(vel.mag(), 2)*0.3*dt;

		Patch patch = (Patch) terrain.world2Cell(pos.x, pos.y);
		if (patch.getState() == WorldConstants.PatchType.OBSTACLE.ordinal()){
			if (this instanceof Predator){
				energy-= 20 *dt;
			}
			else {
				energy -= 30 * dt;
			}
		}
	}

	/**
	 *  Verifica se o animal deve morrer (energia chegou a zero ou menos).
	 * @return true se o animal está morto, false caso contrário.
	 */
	@Override
	public boolean die() {
		return (energy < 0);
	}

	/**
	 * Define um novo alvo para o animal.
	 * Usado principalmente por predadores que caçam presas.
	 *
	 * @param target Novo alvo do animal.
	 */
	public void setTarget(Animal target) {
		this.target = target;
	}

	/**
	 * Retorna o alvo atual do animal (caso tenha um).
	 *
	 * @return O animal que está sendo seguido/perseguido.
	 */
	public Animal getTarget(){
		return target;
	}

	/**
	 * Retorna a energia atual do animal.
	 *
	 * @return O valor da energia do animal.
	 */
	public float getEnergy(){
		return energy;
	}


	/**
	 * Define a imagem do animal para exibição na simulação.
	 *
	 * @param img Nova imagem a ser associada ao animal.
	 */
	public void setImg(PImage img) {
		this.img = img;
	}
}