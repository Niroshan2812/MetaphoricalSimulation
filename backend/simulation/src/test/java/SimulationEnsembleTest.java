import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

import com.meraphor.core.INode;
import com.meraphor.models.EmergenceModel;
import com.meraphor.models.OrchORModel;
import com.meraphor.models.QuantumNode;
import com.meraphor.models.SimulationEnsemble;

public class SimulationEnsembleTest {

    @Test
    public void testModelsFeedIntoEachOther(){
        int size = 3;
        INode[][] grid = new INode[size][size];

        // initialize the universe 
        for(int i =0; i <size; i++){
            for (int j =0; j<size;j++){
                grid[i][j] = new QuantumNode();
                grid[i][j].setActive(false);
            }
        }

        // create the ensemble and add verified models 
        SimulationEnsemble ensemble = new SimulationEnsemble();

        // Emergence dictates state changers
        ensemble.addModel(new EmergenceModel());

        // orch-or builds stress based on those state changers 
        ensemble.addModel(new OrchORModel(2.0));

        // setup a senario activating a node manualy to observe integreation 
        grid[1][1].setActive(true);

        // Trick 1 - emergence runs (node dies due to underpopulation)
        //OrchOr runs (adds 0.5 stress because it is now inactive )
        ensemble.update(grid);

        //verify that the models intereated and effected the node 
        assertFalse(grid[1][1].isActive(), "Emergence should have killed the isolated node");
        assertEquals(0.5, grid[1][1].getAccumulatedStress(), 0.001, "OrchOR should have applied inactive stress");
    }
    
}
