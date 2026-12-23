import { useState } from 'react'
import { useNavigate } from 'react-router'
import AnimalCard from '../components/main/AnimalCard.tsx'
import MimoBtn from '../components/MimoBtn.tsx'
import OnboardingDots from '../components/onboarding/OnboardingDots.tsx'
import OnboardingHeader from '../components/onboarding/OnboardingHeader.tsx'
import '../styles/intro/Onboarding2Page.css'

const opciones = [
  { valor: 'perro', texto: 'Perros', imagen: '/images/perro.png' },
  { valor: 'gato', texto: 'Gatos', imagen: '/images/gato.png' },
  { valor: 'otro', texto: 'Otros animales', imagen: '/images/otros-animales.png', ancha: true },
]

function Onboarding2Page() {
  
  const navigate = useNavigate()
  const [elegidas, setElegidas] = useState<string[]>([])

  // Si esta marcada, la sacamos de la lista filtrando por las que no son la que desmarcamos. Si no la añadimos
  function marcar(valor: string) {
    if (elegidas.includes(valor)) {
      setElegidas(elegidas.filter((elegida) => elegida !== valor))
    } else {
      setElegidas([...elegidas, valor])
    }
  }

  function continuar() {
    localStorage.setItem('mimo.especies', JSON.stringify(elegidas))
    navigate('/onboarding-3')
  }

  return (
    <main className="onboarding">
      <OnboardingHeader titulo="¿A quién estás buscando?" volverA="/" />

      <div className="onboarding__contenido">
        <div className="onboarding__opciones">
          {opciones.map((opcion) => (
            <AnimalCard
              key={opcion.valor}
              texto={opcion.texto}
              imagen={opcion.imagen}
              ancha={opcion.ancha}
              marcada={elegidas.includes(opcion.valor)}
              onClick={() => marcar(opcion.valor)}
            />
          ))}
        </div>

        <p className="onboarding__ayuda" role="status">
          {elegidas.length === 0 && 'Elige al menos una opción para continuar.'}
        </p>
        <MimoBtn
          label="Continuar"
          variant={elegidas.length === 0 ? 'disabled' : 'primary'}
          onClick={continuar}
        />
        <OnboardingDots current={1} />
      </div>
    </main>
  )
}

export default Onboarding2Page