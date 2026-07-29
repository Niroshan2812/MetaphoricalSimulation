package com.meraphor.models;

import com.meraphor.core.ISimulationModel;
import com.meraphor.core.INode;

public class OrchORModel implements ISimulationModel {
    private final double collapseThreshold;

    public OrchORModel(double collapseThreshold){
        this.collapseThreshold = collapseThreshold;
    }


    @Override
    public void update(INode[][] grid) {
        // Iterating through the 2D grid to apply Orch-OR logic adding stress and checkiing the threshold 
        for (int i =0; i < grid.length; i++){
            for (int j = 0; j < grid[i].length; j++){
                INode node = grid[i][j];

                // determining stress increment : active states create higher divergence (stress)
                double stressIncrement = node.isActive() ? 1.5 : 0.5 ;

                node.addStress(stressIncrement);

                if (node.getAccumulatedStress() >= collapseThreshold){
                    node.collapse();
                }
            }
        }
    }
}
