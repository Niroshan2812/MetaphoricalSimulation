package com.meraphor.core;

public interface ISimulationModel {
    
    // update the entire grid based on the spedific model's 
    void update(INode[][] grid);
}
