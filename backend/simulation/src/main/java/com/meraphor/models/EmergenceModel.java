package com.meraphor.models;

import com.meraphor.core.ISimulationModel;
import com.meraphor.core.INode;

public class EmergenceModel  implements ISimulationModel{

	@Override
	public void update(INode[][] grid) {
		int size = grid.length;
        boolean[][] nextState = new boolean[size][size];

        // Evaluate the casual interaction for every node without modifying the current grid 
        for (int i =0;  i < size; i++){

            for(int j = 0; j <size; j++){
                int activeNeighbors = countNeighbors(grid, i, j, size);
                boolean currentlyActive = grid[i][j].isActive();

                // apply standed emargence rules 
                if(currentlyActive && (activeNeighbors == 2 || activeNeighbors == 3)){
                    // survival rule 
                    nextState[i][j] = true;

                }
                else if(!currentlyActive && activeNeighbors ==3){
                    // reprocution rule 
                    nextState[i][j] = true;
                }
                else{
                    // Underpopulation ot Overpopulation rule 
                    nextState[i][j] = false;
                }
            }
        }

        // second pass Apply calculated emargent pattern back to grid 
        for (int i =0;i<size;i++){
            for(int j =0; j<size;j++){
                grid[i][j].setActive(nextState[i][j]);
            }
        }
	}

    private int countNeighbors(INode[][] grid, int x, int y, int size) {
        int count =0;

        for (int i = -1; i<=1;i++){
            for(int j = -1; j <=1;j++){
                if(i == 0 && j == 0) continue;

                // wrap around the edge of the grid (toroidal array)
                int r =(x+i+size) % size;
                int c = (y+j+size) % size;

                if(grid[r][c].isActive()){
                    count++;
                }
            }


        }
        return count;
    }

}
