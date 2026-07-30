
import com.meraphor.core.INode;
import com.meraphor.models.QuantumNode;
import com.meraphor.models.SunyataModel;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SunyataModelTest {

    @Test
    public void testDependentOriginationAndImpermanence() {
        // We set up a 2x2 grid to test causal thresholds
        int size = 2;
        INode[][] grid = new INode[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new QuantumNode();
                grid[i][j].setActive(false);
            }
        }

        // We create a model requiring 3 active nodes to trigger origination
        SunyataModel model = new SunyataModel(3);

        // Tick 1: Grid is empty, so no phenomena should arise
        model.update(grid);
        assertEquals(0, model.getActivePhenomena().size());

        // We manually fulfill the causal condition by activating exactly 3 nodes
        grid[0][0].setActive(true);
        grid[0][1].setActive(true);
        grid[1][0].setActive(true);

        // Tick 2: Condition met. Spawns with lifespan 3, immediately decays to 2 internally.
        model.update(grid);
        assertEquals(1, model.getActivePhenomena().size());
        
        // We deactivate the grid so no new phenomena spawn on subsequent ticks
        grid[0][0].setActive(false);
        grid[0][1].setActive(false);
        grid[1][0].setActive(false);

        // Tick 3: Lifespan decays from 2 to 1 (still survives)
        model.update(grid);
        assertEquals(1, model.getActivePhenomena().size());

        // Tick 4: Lifespan decays from 1 to 0 (fades away completely)
        model.update(grid);
        assertEquals(0, model.getActivePhenomena().size(), "Phenomenon should fade away due to impermanence");
    }
}