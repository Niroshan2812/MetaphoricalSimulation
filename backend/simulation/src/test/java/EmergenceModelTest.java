import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.meraphor.core.INode;
import com.meraphor.models.EmergenceModel;
import com.meraphor.models.QuantumNode;

public class EmergenceModelTest {

    @Test
    public void testEmergenceRulesApplyCorrectly() {
        int size = 5;
        INode[][] grid = new INode[size][size];
        
        // Initialize the 5x5 grid with basic QuantumNodes
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                grid[i][j] = new QuantumNode();
                grid[i][j].setActive(false); // Start all as inactive
            }
        }
        
        // Corrected "Blinker" pattern (3 perfectly horizontal active nodes)
        grid[2][1].setActive(true);
        grid[2][2].setActive(true);
        grid[2][3].setActive(true);
        
        EmergenceModel model = new EmergenceModel();
        
        // Run the emergence model update
        model.update(grid);
        
        // The horizontal line should now be a vertical line in the middle column
        assertTrue(grid[1][2].isActive(), "Top node of vertical line should be active");
        assertTrue(grid[2][2].isActive(), "Center node of vertical line should be active");
        assertTrue(grid[3][2].isActive(), "Bottom node of vertical line should be active");
        
        // The outer left and right nodes should now be inactive
        assertFalse(grid[2][1].isActive(), "Left node should be deactivated");
        assertFalse(grid[2][3].isActive(), "Right node should be deactivated");
    }
}