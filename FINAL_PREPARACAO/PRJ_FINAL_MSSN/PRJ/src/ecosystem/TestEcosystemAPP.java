package ecosystem;

import boids.*;
import physics.Body;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.IProcessingApp;
import tools.SubPlot;
import tools.TimeGraph;

import java.util.ArrayList;
import java.util.List;

public class TestEcosystemAPP implements IProcessingApp {


	private float widthSize;
	private float heightSize;

	private float timeDuration = 60;
	private float refPrey = 603 ;
	private float refPopulation =  643;
	private float refPred = 96;
	private float refMeanMaxSpeed = 2f;
	private float refStdMaxSpeed = .2f;

	private float[] Viewport = {0f, 0f, .7f, 1f};


	private double[] winGraph1 = {0, timeDuration, 0, 2 * refPopulation};
	private double[] winGraph2 = {0, timeDuration, 0, 2 * refPred};
	private double[] winGraph3 = {0, timeDuration, 0, 2 * refPrey};



	private float[] viewInBetween = {.7f, 0f, .03f, 1f};
	private float[] viewGraph1 = {.74f, .04f, .23f, .28f};
	private float[] viewGraph2 = {.74f, .37f, .23f, .28f};
	private float[] viewGraph3 = {.74f, .70f, .23f, .28f};

	private SubPlot plt, pltGraph1, pltGraph2, pltGraph3;
	private TimeGraph tg1, tg2, tg3;

	private Terrain terrain;



	private Population population;
	private float timer, updateGraphTime;
	private float intervalUpdate = 1;


	protected PImage imgObstacle;


	@Override
	public void setup(PApplet p) {
		imgObstacle = p.loadImage("Espinhos.png");


		widthSize = (float) ((p.width * 0.7) / WorldConstants.NCOLS);
		heightSize = (float) ((p.height * 0.7) / WorldConstants.NROWS);

		plt = new SubPlot(WorldConstants.WINDOW, Viewport, p.width, p.height);

		pltGraph1 = new SubPlot(winGraph1, viewGraph1, p.width, p.height);
		pltGraph2 = new SubPlot(winGraph2, viewGraph2, p.width, p.height);
		pltGraph3 = new SubPlot(winGraph3, viewGraph3, p.width, p.height);

		tg1 = new TimeGraph(p, pltGraph1, p.color(255, 0, 0), refPopulation);
		tg2 = new TimeGraph(p, pltGraph2, p.color(255, 0, 0), refPred);
		tg3 = new TimeGraph(p, pltGraph3, p.color(255, 0, 0), refPrey);

//		tg1 = new TimeGraph(p, pltGraph1, p.color(255, 0, 0), refPopulation);
//		tg2 = new TimeGraph(p, pltGraph2, p.color(255, 0, 0), refMeanMaxSpeed);
//		tg3 = new TimeGraph(p, pltGraph3, p.color(255, 0, 0), refMeanMaxSpeed);


		terrain = new Terrain(p, plt);
		terrain.setStateColors(getColors(p));
		terrain.initRandomCustom(WorldConstants.PATCH_TYPE_PROB);
		for (int i = 0; i < 5; i++) {
			terrain.majorityRule();
		}

		population = new Population(p, plt, terrain);


		timer = 0;
		updateGraphTime = timer + intervalUpdate;
	}

	@Override
	public void mousePressed(PApplet p) {
		resetGraphs(p);
	}

	private void resetGraphs(PApplet p) {
		winGraph1[0] = timer;
		winGraph1[1] = timer + timeDuration;
		pltGraph1 = new SubPlot(winGraph1, viewGraph1, p.width, p.height);
		tg1 = new TimeGraph(p, pltGraph1, p.color(255, 0, 0), refPopulation);
		winGraph2[0] = timer;
		winGraph2[1] = timer + timeDuration;
		pltGraph2 = new SubPlot(winGraph2, viewGraph2, p.width, p.height);
		tg2 = new TimeGraph(p, pltGraph2, p.color(255, 0, 0), refPred);
		winGraph3[0] = timer;
		winGraph3[1] = timer + timeDuration;
		pltGraph3 = new SubPlot(winGraph3, viewGraph3, p.width, p.height);
		tg3 = new TimeGraph(p, pltGraph3, p.color(255, 0, 0), refPrey);
	}

	@Override
	public void mouseReleased(PApplet p) {

	}

	@Override
	public void mouseDragged(PApplet p) {

	}

	@Override
	public void keyPressed(PApplet p) {

		if (p.key == 'a' || p.key == 'A'){
			PVector pos = new PVector(p.random((float) plt.getWindow()[0], (float) plt.getWindow()[1]),
					p.random((float) plt.getWindow()[2], (float) plt.getWindow()[3]));
			int color = p.color(WorldConstants.PREY_COLOR[0],
					WorldConstants.PREY_COLOR[1],
					WorldConstants.PREY_COLOR[2]);
			Animal prey = new Prey(pos, WorldConstants.PREY_VELOCITY, WorldConstants.PREY_FORCE, WorldConstants.PREY_MASS, WorldConstants.PREY_SIZE, color, p, plt, population.getImages().get(0));
			prey.addBehavior(new Wander(4));
			prey.addBehavior(new AvoidObstacle(10));
			prey.addBehavior(new Flee(0.1f));


			Eye eye = new Eye(prey, population.obstacles);
			prey.setEye(eye);
			population.allAnimals.add(prey);
		}



		if ((p.key == 's' || p.key == 'S') && population.getNumPrey() > 0){
			PVector pos = new PVector(p.random((float) plt.getWindow()[0], (float) plt.getWindow()[1]),
					p.random((float) plt.getWindow()[2], (float) plt.getWindow()[3]));
			int color = p.color(WorldConstants.PREDATOR_COLOR[0],
					WorldConstants.PREDATOR_COLOR[1],
					WorldConstants.PREDATOR_COLOR[2]);
			Animal predator = new Predator(pos, WorldConstants.PREDATOR_VELOCITY, WorldConstants.PREDATOR_FORCE, WorldConstants.PREDATOR_MASS, WorldConstants.PREDATOR_SIZE, color, p, plt, population.getImages().get(1));
			predator.addBehavior(new Wander(1));
			predator.addBehavior(new Pursuit(6));

			List<Body> allTrackingBodies = new ArrayList<Body>();
			for (Animal a : population.allAnimals){
				if (a instanceof Prey){
					allTrackingBodies.add(a);
				}
			}

			Eye eye = new Eye(predator, allTrackingBodies);
			predator.setEye(eye);
			population.allAnimals.add(predator);
			population.target = (Animal) predator.getEye().nextTarget();
			predator.setTarget(population.target);
		}

		float velocityChange = 0.5f;

		if (p.key == '+') {
			for (Animal animal : population.allAnimals) {
				if (animal instanceof Prey) {
					animal.getDna().maxSpeed += velocityChange;
				}
			}
		}
		if (p.key == '-') {
			for (Animal animal : population.allAnimals) {
				if (animal instanceof Prey) {
					animal.getDna().maxSpeed = Math.max(0, animal.getDna().maxSpeed - velocityChange);
				}
			}
		}

		if (p.key == 'm' || p.key == 'M') {
			for (Animal animal : population.allAnimals) {
				if (animal instanceof Predator) {
					animal.getDna().maxSpeed += velocityChange;
				}
			}
		}
		if (p.key == 'l' || p.key == 'L') {
			for (Animal animal : population.allAnimals) {
				if (animal instanceof Predator) {
					animal.getDna().maxSpeed = Math.max(0, animal.getDna().maxSpeed - velocityChange);
				}
			}
		}


	}

	@Override
	public void draw(PApplet p, float dt) {
		timer += dt;

		if (timer > updateGraphTime) {
			System.out.println("numAnimals = " + population.getNumAnimals());
			System.out.println("MeanMaxSpeed = " + population.getMeanMaxSpeed());
			System.out.println("StdMaxSpeed = " + population.getStdMaxSpeed());
			System.out.println("----------------");
			System.out.println("numAnimals = " + population.getNumAnimals());
			System.out.println("numPred = " + population.getNumPred());
			System.out.println("numPrey = " + population.getNumPrey());
			System.out.println("");
			System.out.println("");



			// Quando o grafico chega ao fim, comeca uma nova janela de tempo
			if (timer > winGraph1[1]) {
				resetGraphs(p);
			}
			tg1.plot(timer, population.getNumAnimals());
			tg2.plot(timer, population.getNumPred());
			tg3.plot(timer, population.getNumPrey());
			updateGraphTime = timer + intervalUpdate;
		}

		p.fill(0);
		p.textSize(14);
		p.text("Número total de Animais", p.width * 0.75f, p.height * 0.05f);
		p.text("Número de Predadores", p.width * 0.75f, p.height * 0.4f);
		p.text("Número de Presas", p.width * 0.75f, p.height * 0.75f);




		terrain.regenerate();
		population.update(dt, terrain);

		terrain.display(p);
		population.display(p, plt);


		DrawObstaclesImg(p);


	}

	public void DrawObstaclesImg(PApplet p) {
		for(int i = 0; i < terrain.getObstacles().size(); i++) {
			float[] pp = plt.getPixelCoord(terrain.getObstacles().get(i).getPos().x-0.25f, terrain.getObstacles().get(i).getPos().y+0.25f);
			p.image(imgObstacle	, pp[0]+(widthSize/3), pp[1]+(heightSize/3), widthSize, heightSize);
		}
	}

	private int[] getColors(PApplet p) {

		int[] colors = new int[WorldConstants.NSTATES];

		for (int i = 0; i < WorldConstants.NSTATES; i++) {
			colors[i] = p.color(WorldConstants.TERRAIN_COLORS[i][0],
					WorldConstants.TERRAIN_COLORS[i][1],
					WorldConstants.TERRAIN_COLORS[i][2]);
		}
		return colors;
	}
}
