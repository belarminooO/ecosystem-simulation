package ecosystem;

import boids.*;
import physics.Body;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.List;



/**
 * Classe responsável por gerenciar a população de animais no ecossistema.
 * Controla o movimento, alimentação, reprodução e remoção de animais mortos.
 */
public class Population {
	protected List<Animal> allAnimals;
	protected Animal target;
	private double[] window;

	private boolean mutate = true;
	private Animal targetAux;
	protected List<Body> obstacles = new ArrayList<>();
	protected Animal prey, predator;

	protected PImage imgPrey, imgPredator;
	protected List<PImage> images = new ArrayList<>();



	public Population(PApplet parent, SubPlot plt, Terrain terrain){

		imgPrey = parent.loadImage("Prey.png");
		images.add(imgPrey);
		imgPredator = parent.loadImage("Predator.png");
		images.add(imgPredator);


		window = plt.getWindow();
		allAnimals = new ArrayList<Animal>();

		/**
		 * lista de obstaculos para indicar aos boids que teram o comportamento de evitar obstculos
		 * que obstaculos E que devem evitar...
		 */
		obstacles = terrain.getObstacles();


		/**
		 * for para a criacao do numero de presas definifo no WorldConstants.
		 */
		for (int i = 0; i < WorldConstants.INI_PREY_POPULATION; i++) {
			PVector pos = new PVector(parent.random((float) window[0], (float) window[1]),
					parent.random((float) window[2], (float) window[3]));
			int color = parent.color(WorldConstants.PREY_COLOR[0],
									 WorldConstants.PREY_COLOR[1],
									 WorldConstants.PREY_COLOR[2]);
			prey = new Prey(pos, WorldConstants.PREY_VELOCITY, WorldConstants.PREY_FORCE, WorldConstants.PREY_MASS, WorldConstants.PREY_SIZE, color, parent, plt, imgPrey);
			prey.addBehavior(new Wander(4));
			prey.addBehavior(new AvoidObstacle(10f));
			prey.addBehavior(new Flee(1f));
			Eye eye = new Eye(prey, obstacles);
			prey.setEye(eye);
			allAnimals.add(prey);
		}

		/**
		 * for para a criacao do numero de Preadadores definifo no WorldConstants.
		 */

		for (int i = 0; i < WorldConstants.INI_PREDATOR_POPULATION; i++) {
			PVector pos = new PVector(parent.random((float) window[0], (float) window[1]),
					parent.random((float) window[2], (float) window[3]));
			int color = parent.color(WorldConstants.PREDATOR_COLOR[0],
					WorldConstants.PREDATOR_COLOR[1],
					WorldConstants.PREDATOR_COLOR[2]);
			predator = new Predator(pos, WorldConstants.PREDATOR_VELOCITY, WorldConstants.PREDATOR_FORCE, WorldConstants.PREDATOR_MASS, WorldConstants.PREDATOR_SIZE, color, parent, plt, imgPredator);
			predator.addBehavior(new Wander(1));
			predator.addBehavior(new Pursuit(6));


			List<Body> allTrackingBodies = new ArrayList<Body>();
			for (Animal a : allAnimals){
				if (a instanceof Prey){
					allTrackingBodies.add(a);
				}
			}
			Eye eye = new Eye(predator, allTrackingBodies);
			predator.setEye(eye);
			allAnimals.add(predator);
			target = (Animal) predator.getEye().nextTarget();
			predator.setTarget(target);
		}
	}



	/**
	 * define um alvo para o novo predador criado e passa tambem todas as presas vivas
	 * Define um alvo para um predador recém-gerado.
	 * @param child
	 */
	public void newTarget(Animal child) {
		List<Body> allTrackingBodies = new ArrayList<Body>();
		for (Animal a : allAnimals){
			if (a instanceof Prey){
				allTrackingBodies.add(a);
			}
		}
		Eye eye = new Eye(child, allTrackingBodies);
		child.setEye(eye);
		target = (Animal) child.getEye().nextTarget();
		child.setTarget(target);
	}


	/**
	 * define um novo Target para o predador
	 * Escolhe uma nova presa para um predador se o alvo morrer.
	 * @param predator
	 */

	private void nextTargetPredator(Animal predator) {
		if (predator.getTarget() == null || predator.getTarget().isDead()){

			targetAux = predator.getTarget();

			List<Body> allTrackingBodies = new ArrayList<Body>();
			for (Animal a : allAnimals){
				if (a instanceof Prey && a != predator.getTarget() && !a.isDead()){
					allTrackingBodies.add(a);
				}
			}
			Eye eye = new Eye(predator, allTrackingBodies);
			predator.setEye(eye);
			target = (Animal) predator.getEye().nextTarget();
			predator.setTarget(target);
		}else if(predator.vectorTo(predator.getTarget().getPos()).mag() > 15f){
			target = (Animal) predator.getEye().nextTarget();
			predator.setTarget(target);
		}
	}



	/**
	 * metodo para atualizar todos os animais
	 * Atualiza o ecossistema (movimento, caça, energia, reprodução, morte).
	 * @param dt Intervalo de tempo desde a última atualização.
	 * @param terrain Referência ao terreno onde os animais vivem.
	 */
	public void update(float dt, Terrain terrain){
		move(terrain, dt);
		for (Animal a : allAnimals){
			if (a instanceof Predator) {
				if (getNumPrey() > 0) {
					nextTargetPredator(a);
				}
			}
		}
		eat(terrain);
		energy_consumtion(dt, terrain);
		reproduce(mutate);
		die();
	}


	/**
	 *  percorre todos os animais e aplica seus comportamentos de movimento.
	 *  Aplica regras de movimentação para todos os animais.
	 * @param terrain terrain Referência ao terreno onde os animais vivem.
	 * @param dt Intervalo de tempo desde a última atualização.
	 */
	private void move(Terrain terrain, float dt) {
		for (Animal a : allAnimals){
			if(a instanceof Prey || a instanceof Predator){
				a.applyBehaviors(dt);
			}
		}
	}


	/**
	 * metodo para que os animais(prey e preadator) possam comer
	 *	Faz presas e predadores se alimentarem.
	 * @param terrain  Referência ao terreno onde os animais vivem.
	 */
	private void eat(Terrain terrain) {
		for (Animal a : allAnimals){
			if (a instanceof Prey){
				a.eat(terrain, null);
			}
			else if (a instanceof Predator) {
				a.eat(terrain, a.getTarget());
			}
		}
	}


	/**
	 * metodo para consumir a energia de todos os animais vivos
	 * Reduz a energia dos animais vivos.
	 * @param dt ....
	 * @param terrain ....
	 */
	private void energy_consumtion(float dt, Terrain terrain) {
		for (Animal a : allAnimals){
			a.energy_consumption(dt, terrain);
		}
	}

	/**
	 * metedo Reproducao tanto de predadores como presas...
	 * Faz animais se reproduzirem se tiverem energia suficiente.
	 * @param mutate  define se os novos animais sofrerão mutação genética.
	 */
	private void reproduce(boolean mutate) {
		for (int i = allAnimals.size()-1; i >= 0 ; i--) {
			Animal a = allAnimals.get(i);

			if ((a instanceof Prey || a instanceof Predator)) {
				Animal child = a.reproduce(mutate);
				if (child != null) {
					if (child instanceof Predator) {
						newTarget(child);
					}
					allAnimals.add(child);
				}
			}
		}
	}


	/**newTarget
	 * remove o animal caso a energia dele tenha acabado ou caso tenha sido comido
	 * Remove animais mortos da simulação.
	 */
	private void die() {
		for (int i = allAnimals.size()-1; i >= 0 ; i--) {
			Animal a = allAnimals.get(i);
			if(a.isDead()){
				allAnimals.remove(a);
			}
			else if(a.die()){
				allAnimals.remove(a);
			}
		}
	}


	/**
	 * metodo para dar display de todos os animais
	 * Renderiza todos os animais no Processing.
	 * @param p
	 * @param plt
	 */
	public void display(PApplet p, SubPlot plt){
		for (Animal a : allAnimals)
			a.display(p, plt);
	}

	public List<PImage> getImages() {
		return images;
	}

	/**
	 *
	 * @return retorna o numero de animais
	 */
	public int getNumAnimals(){
		return allAnimals.size();
	}

	/**
	 *
	 * @return Retorna o número total de presas.
	 */
	public int getNumPrey(){
		List<Animal> prey = new ArrayList<>();
		for (Animal a : allAnimals){
			if (a instanceof Prey){
				prey.add(a);
			}
		}
		return prey.size();
	}

	/**
	 *
	 * @return Retorna o número total de predadores.
	 */
	public int getNumPred(){
		List<Animal> predator = new ArrayList<>();
		for (Animal a : allAnimals){
			if (a instanceof Predator){
				predator.add(a);
			}
		}
		return predator.size();
	}


	/**
	 * Calcula a velocidade média dos animais.
	 * @return
	 */
	public float getMeanMaxSpeed() {
		if (allAnimals.isEmpty()) return 0;
		float sum = 0;
		for (Animal a : allAnimals) {
			sum += a.getDna().maxSpeed;
		}
		return sum/allAnimals.size();
	}


	/**
	 *
	 * @return Calcula o desvio padrão da velocidade dos animais.
	 */
	public float getStdMaxSpeed() {
		float mean = getMeanMaxSpeed();
		if (allAnimals.isEmpty()) return 0;
		float sum = 0;
		for (Animal a : allAnimals) {
			sum += Math.pow(a.getDna().maxSpeed - mean, 2);
		}
		return (float) Math.sqrt(sum/allAnimals.size());
	}



}
