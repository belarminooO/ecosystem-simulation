package boids;

import physics.Body;
import processing.core.PVector;

public class Flee extends Behavior {

	public Flee(float weight) {
		super(weight);
	}

	@Override
	public PVector getDesiredVelocity(Boid me) {
		Body danger = me.eye.getNear(); // O mais proximo, e nao sempre o mesmo

		if (danger == null) {
			return new PVector();
		}

		return me.vectorTo(danger.getPos()).mult(-1);
	}
}
