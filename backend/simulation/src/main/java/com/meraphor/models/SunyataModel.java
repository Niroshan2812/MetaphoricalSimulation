package com.meraphor.models;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import com.meraphor.core.INode;
import com.meraphor.core.ISimulationModel;

public class SunyataModel implements ISimulationModel {

    private final List<Phenomenon> activePhenomena = new ArrayList<>();
    private final int activationThreshold;

    public SunyataModel(int activationThreshold){
        // how many nodes are required to causally spawn a new phenomenon
        this.activationThreshold = activationThreshold;
    }

    @Override
    public void update(INode[][] grid){
        int activeCount =0;

        // measute the current causal state of the entire grid 
        for(int i =0; i<grid.length;i++){
            for(int j =0; j<grid[i].length; j++){
                if(grid[i][j].isActive()){
                    activeCount++;
                }
            }
        }


        // Depended origination - a phanomenon only arises if the specific causal threhold is met
        if(activeCount>= activationThreshold){
            activePhenomena.add(new Phenomenon("Arisen from "+activeCount+ "active nodes ",3));

        } 

        // Impermanence - Decay all existing phenomena and remove the once that have faded 
        Iterator<Phenomenon> iterator = activePhenomena.iterator();
        while (iterator.hasNext()){
            Phenomenon p = iterator.next();
            p.decay();
            if(p.hasFaded()){
                iterator.remove();
            }
        }

        
    }

    public List<Phenomenon> getActivePhenomena() {
        return activePhenomena;
    }
    
}
