package com.meraphor.models;


import com.meraphor.core.INode;;


public class QuantumNode implements INode {

    private boolean active;
    private double probState1;
    private double accumulatedStress;

    public QuantumNode(){
        // Initialize in a 50/50 superposition state 
        this.probState1 = 0.5;
        this.accumulatedStress=0.0;
        this.active = Math.random()<0.5;
    }
    
    @Override
    public boolean isActive(){
        // return the current classical state of the node 
        return active;
    }

    @Override
    public void collapse(){
        // simmulate queantom measueremts : Collapes to active based on the probState1
        this.active = Math.random() < this.probState1;

        // Stress resets to 0 after a collapse event occurs
        this.accumulatedStress = 0.0;

    }

    @Override
    public double getAccumulatedStress(){
        // retrive the current stress level
        return accumulatedStress;
    }

    @ Override
    public void addStress(double amount){
        // Increased the stress which will evantually trigger a collapse in the Orch-OR model 
        this.accumulatedStress += amount;
    }

    @Override
    public void reset(){
        // restore the default superposition state 
        this.probState1 = 0.5;
        this.accumulatedStress = 0.0;

    }

    @Override
    public void setActive(boolean state){
        // Directly ovvride the quantum state with a classical deterministic state 
        this.active = state;
    }


    
}
