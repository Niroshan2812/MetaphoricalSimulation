import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.meraphor.core.INode;
import com.meraphor.models.OrchORModel;
import com.meraphor.models.QuantumNode;

public class OrchORModelTest {
    
    @Test
    public void testThresholdTriggersCollapse(){
        //setting up a small 1 * 1 grid and an ORCHOR model with a threshold of 2.0 
        INode[][] grid = new INode[1][1];

        grid[0][0] = new INode() {
            private double stress = 0.0;

            @Override
            public boolean isActive() { 
                // Always return true so stress reliably increments by 1.5 per tick
                return true; 
            }

            @Override
            public void addStress(double amount) { this.stress += amount; }

            @Override
            public double getAccumulatedStress() { return this.stress; }

            @Override
            public void collapse() { this.stress = 0.0; }

            @Override
            public void reset() { this.stress = 0.0; }

            @Override
            public void setActive(boolean state){}
        };

        
        OrchORModel model = new OrchORModel(2.0);

        // first update - Maximum stress added is 1.5, which is below the 2.0 threshold 
        model.update(grid);
        assertEquals(1.5, grid[0][0].getAccumulatedStress(), 0.001);

        // Second update - stress will exceed 2.0. triggering collapse and retrying stress to 0.0
        model.update(grid);
        assertEquals(0.0, grid[0][0].getAccumulatedStress(), 0.001);

    }
}
