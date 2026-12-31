package ecosystem;

import boids.Eye;
import boids.Flee;
import boids.Pursuit;
import physics.Body;
import processing.awt.PGraphicsJava2D;
import processing.core.PApplet;
import processing.core.PImage;
import processing.core.PVector;
import tools.SubPlot;

import java.util.ArrayList;
import java.util.List;

/**
 * Testes do ecossistema sem abrir a janela. Termina com erro se algum falhar.
 */
public class EcossistemaTest {
    private static PApplet p;
    private static SubPlot plt;

    public static void main(String[] args) {
        p = new PApplet() {
            @Override
            public PImage loadImage(String nome) {
                verificar(EcossistemaTest.class.getResource("/" + nome) != null, "imagem " + nome);
                return new PImage(1, 1);
            }
        };
        p.width = 1100;
        p.height = 800;
        PGraphicsJava2D g = new PGraphicsJava2D();
        g.setParent(p);
        g.setPrimary(false);
        g.setSize(1100, 800);
        p.g = g;
        g.beginDraw();
        plt = new SubPlot(WorldConstants.WINDOW, new float[]{0, 0, .7f, 1}, 1100, 800);

        comportamentos();
        energia();
        simulacao();
        System.out.println("Todos os testes passaram");
        System.exit(0);
    }

    private static Prey presa(float x, float y) {
        return new Prey(new PVector(x, y), 1, 7, .8f, .2f, 0, p, plt, null);
    }

    private static Predator predador(float x, float y) {
        return new Predator(new PVector(x, y), 1.5f, 20, 3, .3f, 0, p, plt, null);
    }

    private static void comportamentos() {
        // O mundo e toroidal: de 9.5 a -9.5 sao 1 unidade, nao 19
        Prey presa = presa(-9.5f, 0);
        Predator predador = predador(9.5f, 0);
        PVector caminho = predador.vectorTo(presa.getPos());
        verificar(Math.abs(caminho.x - 1) < 0.001f, "distancia atravessa a borda");

        presa.setVel(new PVector(0.4f, 0.2f));
        predador.setEye(new Eye(predador, new ArrayList<Body>(List.of(presa))));
        PVector vd = new Pursuit(1).getDesiredVelocity(predador);
        verificar(vd.x > 0, "o predador persegue pelo caminho mais curto");
        verificar(presa.getVel().x == 0.4f && presa.getVel().y == 0.2f, "perseguir nao trava a presa");

        Prey foge = presa(0, 0);
        foge.setEye(new Eye(foge, new ArrayList<Body>(List.of(presa(5, 0), presa(1, 0)))));
        verificar(new Flee(1).getDesiredVelocity(foge).x == -1, "foge do mais proximo");

        predador.setEye(new Eye(predador, new ArrayList<>()));
        verificar(new Pursuit(1).getDesiredVelocity(predador).mag() == 0, "sem presas nao ha perseguicao");
    }

    private static void energia() {
        Prey presa = presa(0, 0);
        Predator predador = predador(0.1f, 0);
        float antes = predador.getEnergy();
        predador.eat(null, presa);
        verificar(presa.isDead() && predador.getEnergy() == antes + WorldConstants.ENERGY_FROM_PREY, "comer da energia");
        predador.eat(null, presa);
        verificar(predador.getEnergy() == antes + WorldConstants.ENERGY_FROM_PREY, "nao come a mesma presa duas vezes");
        verificar(presa(0, 0).reproduce(false) == null, "sem energia nao ha reproducao");
    }

    private static void simulacao() {
        Terrain terrain = new Terrain(p, plt);
        terrain.initRandomCustom(WorldConstants.PATCH_TYPE_PROB);
        for (int i = 0; i < 5; i++) {
            terrain.majorityRule();
        }

        Population population = new Population(p, plt, terrain);
        int naBorda = 0;
        int total = 0;

        // 30 segundos de simulacao a 60 fps
        for (int i = 0; i < 1800; i++) {
            terrain.regenerate();
            population.update(1 / 60f, terrain);

            for (Animal a : population.allAnimals) {
                float x = a.getPos().x;
                float y = a.getPos().y;
                if (!(x >= -10 && x <= 10 && y >= -10 && y <= 10)) {
                    throw new AssertionError("animal fora do mundo");
                }
                total++;
                if (Math.abs(x) > 9.7 || Math.abs(y) > 9.7) {
                    naBorda++;
                }
            }
        }
        verificar(population.getNumPrey() + population.getNumPred() == population.getNumAnimals(), "contagens");
        verificar(naBorda < total * 0.25, "os animais nao ficam presos na borda");

        population.allAnimals.clear();
        population.update(1 / 60f, terrain);
        verificar(population.getMeanMaxSpeed() == 0 && population.getStdMaxSpeed() == 0, "populacao extinta");
    }

    private static void verificar(boolean condicao, String nome) {
        if (!condicao) {
            throw new AssertionError(nome);
        }
        System.out.println("ok - " + nome);
    }
}
