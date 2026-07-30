package com.meraphor.models;

import java.time.chrono.IsoChronology;
import java.util.ArrayList;
import java.util.List;

import com.meraphor.core.INode;
import com.meraphor.core.ISimulationModel;

public class SimulationEnsemble implements ISimulationModel{

    // Store diffrant philosophical models to run concurrently 
    private final List<ISimulationModel> models = new ArrayList<>();

    public void addModel(ISimulationModel model){
        // adds a new model to ansemble 
        this.models.add(model);
    }

    @Override
    public void update(INode[][] grid){
        // Epistemological claim -- no signle theory suffices
        // run  all models on the exact same grid data in a single tick
        // so one model's output to feed another model input 

        for (ISimulationModel model : models){
            model.update(grid);
        }
    }

    
}
