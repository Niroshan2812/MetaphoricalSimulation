import {useRef} from 'react'
import { useFrame } from '@react-three/fiber'
import * as THREE from 'three'

interface NodeProps{
    position: [number, number, number]
    isActive:boolean
    stressLevel:number


}

export function NodeMesh({position, isActive, stressLevel}: NodeProps){
    // created a referance to directly manipulate the 3D mesh in the rendering loop 

    const meshRef = useRef<THREE.Mesh>(null!)

    useFrame((state, delta) =>{
        if(!meshRef.current) return

        const rotationSpeed = isActive ? 0.2 : 0.5 + stressLevel
        meshRef.current.rotation.x += delta * rotationSpeed
        meshRef.current.rotation.y += delta * rotationSpeed

        // Add subtle floating effect for active nodes
        if (isActive) {
            meshRef.current.position.y = position[1] + Math.sin(state.clock.elapsedTime * 2 + position[0] + position[2]) * 0.2
        }

        // Pulsate scale based on stress
        const scale = 1 + (stressLevel * 0.15);
        meshRef.current.scale.set(scale, scale, scale)
    })

    // Interpolated the color from cool blue to red -- meaning high stress 
    const color = isActive ? '#00ffff' : new THREE.Color().lerpColors(
        new THREE.Color('#222233'),
        new THREE.Color('#ff0033'),
        stressLevel / 2.0 
    )

    return (
    <mesh position={position} ref={meshRef}>
      <icosahedronGeometry args={[0.35, 1]} />
      <meshPhysicalMaterial 
        color={color} 
        emissive={isActive ? '#00aaff' : '#ff0033'}
        emissiveIntensity={isActive ? 2 : stressLevel * 2}
        roughness={0.1} 
        transmission={0.9} 
        thickness={0.5} 
        metalness={0.2}
      />
    </mesh>
  )


}