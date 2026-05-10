package p1;
import java.util.*;

public class Board {
	//Attribute
	private Cell[][] grid;
	private int rows;
	private int cols;
	
	//Konstruktor
	public Board(int rows, int cols) {
		this.rows = rows;
		this.cols = cols;
		this.grid = createGrid();
		setNeighbors();
	}
	
	//createGrid-Methode -> Erstellt Grid mit Cell-Objekten
	private Cell[][] createGrid() {
		Cell[][] arr = new Cell[rows][cols];
		
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				
				arr[i][j] = new Cell(i, j, this);
				
			}
		}
		
		return arr;
	}
	
	//setNeighbours-Methode -> Setzt die Nachbarn jeder Cell in grid
	private void setNeighbors() {
		
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				
				Cell north;
	            Cell south;
	            Cell east;
	            Cell west;
	            
	            //north
	            if (i > 0) {
	            	north = grid[i - 1][j];
	            } else {
	            	north = grid[i][j];
	            }
	            
	            //south
	            if (i < rows - 1) {
	            	south = grid[i + 1][j];
	            } else {
	            	south = grid[i][j];
	            }
	            
	            //east
	            if (j < cols - 1) {
	            	east = grid[i][j + 1];
	            } else {
	            	east = grid[i][j];
	            }
				
	            //west
	            if (j > 0) {
	            	west = grid[i][j - 1];
	            } else {
	            	west = grid[i][j];
	            }
	            
				grid[i][j].setNeighbors(north, south, east, west);
				
			}
		}
	}
	
	//allAlive-Methode -> gibt boolean zurück, der angibt, ob alle Zellen auf dem Brett am Leben sind
	private boolean allAlive() {
		
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				
				if (!grid[i][j].isAlive()) return false;
				
			}
		}
		
		return true;
	}
	
	//printBoard-Methode -> Zeigt grid verständlich auf der Konsole an
	public void printBoard() {
		
		for (int i = 0; i < rows; i++) {
			for (int j = 0; j < cols; j++) {
				
				System.out.print(grid[i][j].printCell() + " ");
				
			}
			
			System.out.println();
		}
	}
	
	//spreadLife-Methode -> Simuliert die Asubreitung von Leben (ChatGBT)
	public int spreadLife(Queue<Cell> startCells) {
		
		int steps = 0;

	    // Startzellen aktivieren
	    for (Cell c : startCells) {
	        c.setAlive(true);
	    }

	    // Solange noch Zellen verarbeitet werden müssen
	    while (!startCells.isEmpty()) {

	        int size = startCells.size();

	        // Alle Zellen der aktuellen Ebene bearbeiten
	        for (int i = 0; i < size; i++) {

	            Cell current = startCells.poll();

	            Cell[] neighbors = {
	                current.getNorth(),
	                current.getSouth(),
	                current.getEast(),
	                current.getWest()
	            };

	            for (Cell neighbor : neighbors) {

	                // Nur noch tote Zellen aktivieren
	                if (!neighbor.isAlive()) {

	                    neighbor.setAlive(true);

	                    // Für nächste Ebene merken
	                    startCells.add(neighbor);
	                }
	            }
	        }

	        steps++;
	    }

	    return steps;
	}
	
	//Getters und Setters
	public Cell[][] getGrid() {
		return grid;
	}

	public void setGrid(Cell[][] grid) {
		this.grid = grid;
	}

	public int getRows() {
		return rows;
	}

	public void setRows(int rows) {
		this.rows = rows;
	}

	public int getCols() {
		return cols;
	}

	public void setCols(int cols) {
		this.cols = cols;
	}
}
