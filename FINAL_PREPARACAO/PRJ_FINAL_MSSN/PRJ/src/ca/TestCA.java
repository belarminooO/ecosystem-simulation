package ca;

import processing.core.PApplet;
import tools.IProcessingApp;
import tools.SubPlot;

public class TestCA implements IProcessingApp {
    private int nrows = 15;
    private int ncols = 20;
    private int nStates = 4;
    private int radiusNeigh = 5;
    private CellularAutomata ca;
    private SubPlot plt;
    private double[] window = {0, 10, 0, 10};
    private float[] viewport = {0.3f, 0.3f, 0.5f, 0.6f};

    @Override
    public void setup(PApplet p) {
        plt = new SubPlot(window, viewport, p.width, p.height);
        ca = new CellularAutomata(p, plt, nrows, ncols, nStates, radiusNeigh);
        ca.initRandom();
    }

    @Override
    public void draw(PApplet p, float dt) {
      ca.display();
    }

    @Override
    public void keyPressed(PApplet p) {

    }

    @Override
    public void mousePressed(PApplet p) {
        Cell cell = ca.pixel2Cell(p.mouseX, p.mouseY);
    }

    @Override
    public void mouseReleased(PApplet p) {

    }

    @Override
    public void mouseDragged(PApplet p) {

    }
}
