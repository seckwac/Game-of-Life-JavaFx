package application;

import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

public class CellGrid extends GridPane {
	private Cell[][] grid;
	private int row;
	private int col;
	private int aliveCells;

	public CellGrid(int row, int col, int width, int height) {
		this.row = row;
		this.col = col;
		aliveCells = 0;
		this.grid = new Cell[row][col];
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				this.grid[i][j] = new Cell(width, height);
				this.add(grid[i][j], i, j);
			}
		}
	}

//	private void rules(int row, int col) {
//		if (grid[row][col].getStatus()) {
//			if (neighboursCells(row, col) < 2) {
//				grid[row][col].changeStatus();
//				decreaseCells();
//			}
//			if (neighboursCells(row, col) > 3) {
//				grid[row][col].changeStatus();
//				decreaseCells();
//			}
//		} else if (neighboursCells(row, col) == 3) {
//			grid[row][col].changeStatus();
//			increaseCells();
//		}
//	}

	private boolean rules(int row, int col) {
		if (grid[row][col].getStatus()) {
			if (neighboursCells(row, col) < 2) {
				return false;
			}
			if (neighboursCells(row, col) > 3) {
				return false;
			} else
				return true;

		} else {
			if (neighboursCells(row, col) == 3) {
				return true;
			} else
				return false;
		}
	}

	private int neighboursCells(int row, int col) {
		int result = 0;
		for (int i = row - 1; i < row + 2; i++) {
			for (int j = col - 1; j < col + 2; j++) {
				if (i == row && j == col) continue; // salto la cella stessa
	            if (i >= 0 && i < this.row && j >= 0 && j < this.col) {
	                if (grid[i][j].getStatus()) result++;
	            }
			}
		}
		return result;
	}

	public void increaseCells() {
		this.aliveCells++;
	}

	public void decreaseCells() {
		this.aliveCells--;
	}

//	public void applyRules() {
//		for (int i = 0; i < row; i++) {
//			for (int j = 0; j < col; j++) {
//				rules(i, j);
//			}
//		}
//	}
	
	public void applyRules() {
		boolean[][] nextState = new boolean[row][col];
		 for (int i = 0; i < row; i++) {
		        for (int j = 0; j < col; j++) {
		            nextState[i][j] = rules(i, j);
		        }
		    }
		 aliveCells = 0;
		    for (int i = 0; i < row; i++) {
		        for (int j = 0; j < col; j++) {
		            if (grid[i][j].getStatus() != nextState[i][j]) {
		                grid[i][j].changeStatus();
		            }
		            if (nextState[i][j]) aliveCells++;
		        }
		    }
		}
	

	public Cell getCell(int row, int col) {
		return grid[row][col];
	}

	public int getRow() {
		return row;
	}

	public int getCol() {
		return col;
	}

	public int getAliveCells() {
		return aliveCells;
	}

}
