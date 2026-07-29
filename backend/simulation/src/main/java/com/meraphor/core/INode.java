package com.meraphor.core;

public interface INode{
    // check if the node has collapsed into an active state 
    boolean isActive();

    // Forces the node to collaps based on its quentom probability
    void collapse();

    // Retrive the accumulated mass-enargy proxy 
    double getAccumulatedStress();

    // adds stress to the node 
    void addStress(double amount);

    // Reset node back to superposition 
    void reset();

    // forcess the node into a specific state 
    void setActive(boolean state);

}