package boids;

import physics.Body;
import processing.core.PVector;

public class Pursuit extends Behavior{
	public Pursuit(float weight) {
		super(weight);
	}
	@Override
	public PVector getDesiredVelocity(Boid me) {
		Body bodyTarget = me.eye.target;

		// Sem presas vivas nao ha nada para perseguir
		if (bodyTarget == null || (bodyTarget instanceof Boid boid && boid.isDead())) {
			return new PVector();
		}

		// copy(): mult() altera o proprio vetor e estava a travar a presa
		PVector d = bodyTarget.getVel().copy().mult(me.dna.deltaTPursuit);
		return me.vectorTo(PVector.add(bodyTarget.getPos(), d));
	}
}
