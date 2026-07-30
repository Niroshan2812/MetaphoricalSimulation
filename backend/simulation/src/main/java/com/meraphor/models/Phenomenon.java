package com.meraphor.models;

public class Phenomenon {
    private final String description;
    private int lifespan;

    public Phenomenon (String description, int lifespan){
        // Initialize the object with a specific considion 
        this.description = description;
        this.lifespan = lifespan;
    }


    public void decay(){
        // Reduced the lifespan by 1 each tick, demonstrating impermanence 
        if(this.lifespan > 0){
            this.lifespan--;
        }

    }

    public boolean hasFaded(){
        // check if the object's lifespan has reached zero
        return this.lifespan <= 0;

    }

    public String getDescription(){
        return description;
    }
}
