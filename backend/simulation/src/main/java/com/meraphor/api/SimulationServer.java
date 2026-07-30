package com.meraphor.api;

import com.meraphor.core.INode;
import com.meraphor.models.EmergenceModel;
import com.meraphor.models.OrchORModel;
import com.meraphor.models.QuantumNode;
import com.meraphor.models.SimulationEnsemble;

import io.javalin.Javalin;

public class SimulationServer {

    public static void main(String[] args) {
        // initialized the simulation grid with a size of 10 * 10

        int size = 20;
        INode[][] grid = new INode[size][size];

        // populated the grid with inactive quantumNodes
        for (int i =0; i<size; i++){
            for(int j = 0; j<size; j++){
                grid[i][j] = new QuantumNode();
                // seed random active nodes 
                grid[i][j].setActive(Math.random()>0.8);
            }
        }

        // created the enssemble and added test models 
        SimulationEnsemble ensemble = new SimulationEnsemble();
        ensemble.addModel(new EmergenceModel());
        ensemble.addModel(new OrchORModel(2.0));


        // Created and started the Javalin web server on port 7070    
        Javalin app = Javalin.create(config -> {
            // enable cors gloabally to the react frontend 
            config.plugins.enableCors(cors -> cors.add(it -> it.anyHost()));
        }).start(7070);

        // define get req at 
        app.get("/api/tick",ctx ->{
            // Update the simulation array bt rining 
            ensemble.update(grid);

            // convert the 2D java array into a JSON responce and it send to the FE
            ctx.json(grid);


        });

        System.out.println("AI runing at: http://localhost:7070/api/tick");
        }
}
