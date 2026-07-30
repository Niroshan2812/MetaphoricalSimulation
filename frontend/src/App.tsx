import { Canvas } from '@react-three/fiber'
import { OrbitControls, Environment } from '@react-three/drei'
import { GridSystem } from './components/GridSystem'
import { EffectComposer, Bloom } from '@react-three/postprocessing'
import './App.css'

function App() {
  return (
    <div style={{ width: '100vw', height: '100vh', backgroundColor: '#020205', position: 'relative' }}>
      
      {/* HUD Overlay */}
      <div className="hud">
        <h1>Quantum Metaphorical Simulation</h1>
        <div className="legend">
          <div className="legend-item">
            <span className="color-box" style={{ background: '#00ffff', boxShadow: '0 0 10px #00ffff' }}></span>
            <span>Superposition (Active)</span>
          </div>
          <div className="legend-item">
            <span className="color-box" style={{ background: '#ff0033', boxShadow: '0 0 10px #ff0033' }}></span>
            <span>Decoherence / High Stress</span>
          </div>
          <div className="legend-item">
            <span className="color-line"></span>
            <span>Entanglement Network</span>
          </div>
        </div>
      </div>

      <Canvas camera={{ position: [15, 12, 15], fov: 45 }}>
        <ambientLight intensity={0.2} />
        <directionalLight position={[10, 10, 5]} intensity={1} />
        
        <Environment preset="city" />
        
        <GridSystem />
        
        <EffectComposer>
          <Bloom luminanceThreshold={1} mipmapBlur intensity={1.5} />
        </EffectComposer>

        <OrbitControls makeDefault />
      </Canvas>
    </div>
  )
}

export default App