package ca;

import processing.core.PApplet;

public class Cell {
	protected int row,col, state;
	protected CellularAutomata ca;
	private Cell[] neighbors;

	public Cell(CellularAutomata ca, int row, int col){
		this.ca = ca;
		this.row = row;
		this.col = col;
		this.state = 0;
		this.neighbors = null;
	}

	public void setNeighbors(Cell[] neigh) {
		this.neighbors = neigh;
	}


	public Cell[] getNeighbors() {
		return neighbors;
	}

	public void setState(int state){
		this.state = state;
	}

	public int getState() {
		return this.state;
	}

	public float getX() {
		return (ca.xmin + this.col*ca.cellWidth);
	}

	public float getY() {
		return (ca.ymin + this.row*ca.cellHeight);
	}

	public void display(PApplet p){
		p.pushStyle();
		p.noStroke();
		p.fill(ca.getStateColors()[state]);
		p.rect(ca.xmin + col*ca.cellWidth, ca.ymin + row*ca.cellHeight, ca.getCellWidth(), ca.getCellHeight());
		p.popStyle();
	}

}