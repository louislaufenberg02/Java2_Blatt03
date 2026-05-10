package p1;
import java.util.*;

public class Cell implements Locatable {
	//Attribute
	private boolean alive;
	private int row;
	private int col;
	
	private Cell north;
	private Cell south;
	private Cell east;
	private Cell west;
	
	private Board board;
	
	//Konstruktor
	public Cell(int row, int col, Board board) {
		this.row = row;
		this.col = col;
		this.board = board;
	}
	
	//isEdge-Methode -> Gibt wieder ob die Zelle sich am Rand befindet
	public boolean isEdge() {
		return this.north == this || this.south == this || this.east == this || this.west == this;
	}
	
	//isCorner-Methode -> Gibt wieder ob die Zelle sich in einer Ecke befindet
	public boolean isCorner() {
		int count = 0;
		
		if (this.north == this) count++;
		if (this.south == this) count++;
		if (this.east == this) count++;
		if (this.west == this) count++;
		
		return count == 2;
	}
	
	//printCell-Methode -> Alive : 1 und sonst : 0
	public int printCell() {
		return alive ? 1 : 0;
	}
	//Getters und Setters
	public boolean isAlive() {
		return alive;
	}
	
	//Setter Alive
	public void setAlive(boolean alive) {
		this.alive = alive;
	}
	
	//Setter north, south, east, west
	public void setNeighbors(Cell north, Cell south, Cell east, Cell west) {
		this.north = north;
		this.south = south;
		this.east = east;
		this.west = west;
	}
	
	//Getter north, south, east, west 
	@Override
	public Cell getNorth() {
		return north;
	}
	
	@Override
	public Cell getSouth() {
		return south;
	}
	
	@Override
	public Cell getEast() {
		return east;
	}
	
	@Override
	public Cell getWest() {
		return west;
	}
	
	//Restliche Getter und Setter
	public int getRow() {
		return row;
	}

	public void setRow(int row) {
		this.row = row;
	}

	public int getCol() {
		return col;
	}

	public void setCol(int col) {
		this.col = col;
	}

	public Board getBoard() {
		return board;
	}

	public void setBoard(Board board) {
		this.board = board;
	}
	
	
}
