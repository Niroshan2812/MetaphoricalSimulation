import { useState, useEffect, useMemo } from "react";
import { NodeMesh } from "./NodeMesh";
import { fetchTick } from "../service/api";
import type { GridNode } from "../service/api";
import { Line } from '@react-three/drei';

export function GridSystem(){
    const[grid, setGrid] = useState<GridNode[][]>([])

    useEffect(()=>{
        const interval = setInterval(async ()=>{
            try{
                const newGrid = await fetchTick()
                setGrid(newGrid)
            }catch(error){
                console.error("Failed to featch tock from java api: ", error)
            }
        }, 200)
        return ()=> clearInterval(interval)
    }, [])
    
    const gridSize = grid.length

    // Calculate connections between active nodes
    const lines = useMemo(() => {
        const connections: [number, number, number][][] = [];
        if (!grid || grid.length === 0) return connections;

        for (let x = 0; x < gridSize; x++) {
            for (let z = 0; z < gridSize; z++) {
                if (grid[x][z].active) {
                    const pos1: [number, number, number] = [x - gridSize / 2, 0, z - gridSize / 2];
                    
                    // Check right neighbor
                    if (x < gridSize - 1 && grid[x + 1][z].active) {
                        connections.push([pos1, [(x + 1) - gridSize / 2, 0, z - gridSize / 2]]);
                    }
                    // Check bottom neighbor
                    if (z < gridSize - 1 && grid[x][z + 1].active) {
                        connections.push([pos1, [x - gridSize / 2, 0, (z + 1) - gridSize / 2]]);
                    }
                }
            }
        }
        return connections;
    }, [grid, gridSize]);

    return (
    <group>
      {lines.map((points, idx) => (
        <Line 
            key={`line-${idx}`}
            points={points}
            color="#00ffff"
            lineWidth={2}
            transparent
            opacity={0.6}
        />
      ))}
      
      {grid.map((row, x) => (
        <group key={`row-${x}`}>
          {row.map((node, z) => (
            <NodeMesh 
              key={`node-${x}-${z}`} 
              position={[x - gridSize / 2, 0, z - gridSize / 2]} 
              isActive={node.active} 
              stressLevel={node.accumulatedStress} 
            />
          ))}
        </group>
      ))}
    </group>
  )
}