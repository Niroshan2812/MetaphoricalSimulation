
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions.*;

import com.meraphor.models.QuantumNode;

public class QuantomNodetest {
    @Test
    public void testStressAccumulationAndResetOnCollapse(){
        // create new quantumNode instance 
        QuantumNode node = new QuantumNode();

        // add stress to the node 
        node.addStress(3.5);

        // verify stress was added correctly 
        assertEquals(3.5, node.getAccumulatedStress(), 0.001);

        // Trigger a collapse 
        node.collapse();

        // verify stress resert to zero after collapse 
        assertEquals(0.0, node.getAccumulatedStress(), 0.001);
    }
}
