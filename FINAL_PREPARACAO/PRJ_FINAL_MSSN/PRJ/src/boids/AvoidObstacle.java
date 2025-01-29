package boids;

import physics.Body;
import processing.core.PVector;

public class AvoidObstacle extends Behavior{
	public AvoidObstacle(float weight) {
		super(weight);
	}


	/**
	 *
	 * usa o metedo hasObstacle, que retorna o produto interno entre os veotires Vd e r
	 *caso seja <0 o obstaculo encontra-se a esquerda e a vd esta correta(perpendicular ao obstaculo)
	 *
	 * e caso for >0 a velodidade deseja sera o contrario de Vd(sera o contrario)
	 *
	 *  @return - retorna a velocidade desejada caso tenha sido detectado um obstaculo
	 */

	@Override
	public PVector getDesiredVelocity(Boid me) {
		float s = hasObstacle(me);
		if (s == 0) return me.getVel().copy();
		PVector vd =  new PVector(me.getVel().y, -me.getVel().x);
		if(s > 0) vd.mult(-1);
		return vd;
	}


	/***
	 * metodo para verrificar se existe um obstaculo no campo de visao do boid
	 *
	 * Faz o calculo de 2 Vetores r(Vetor em que o obstaculo encontra-se) e Vd(Velocidade desejada)
	 * caso retone 0 nao ha obstaculos detetados
	 *
	 */
	private float hasObstacle(Boid me){
		for (Body body : me.eye.getFarSight()){
			PVector r = PVector.sub(body.getPos(), me.getPos());
			PVector vd = new PVector(me.getVel().y, -me.getVel().x);
			return PVector.dot(vd, r);
		}
		return 0;
	}
}
