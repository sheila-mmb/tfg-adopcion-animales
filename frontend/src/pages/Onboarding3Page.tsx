import { useState } from 'react'
import { useNavigate } from 'react-router'
import { CircleAlert } from 'lucide-react'
import LocationButton from '../components/onboarding/LocationButton.tsx'
import MimoBtn from '../components/MimoBtn.tsx'
import OnboardingDots from '../components/onboarding/OnboardingDots.tsx'
import OnboardingHeader from '../components/onboarding/OnboardingHeader.tsx'
import PostalCodeInput from '../components/onboarding/PostalCodeInput.tsx'
import ScopeSlider, { type Alcance } from '../components/onboarding/ScopeSlider.tsx'
import Separator from '../components/onboarding/Separator.tsx'
import '../styles/intro/Onboarding3Page.css'

const codigoPostalValido = /^(0[1-9]|[1-4]\d|5[0-2])\d{3}$/

function Onboarding3Page() {
  const navigate = useNavigate()
  const [codigoPostal, setCodigoPostal] = useState('')
  const [alcance, setAlcance] = useState<Alcance>('provincia')    // Donde busco en la barrita
  const [error, setError] = useState('')

  const esValido = codigoPostalValido.test(codigoPostal)
  const puedeBuscar = esValido || alcance === 'pais'              // Si vale el codigo postal o si buscó por pais

  let aviso = error                                               // Por defecto aviso muestra error a no ser que sea por el codigo
  let hayError = error !== ''
  if (codigoPostal.length === 5 && !esValido) {
    aviso = 'Ese código postal no existe.'
    hayError = true
  }

  function buscar() {
    const ubicacion = { codigoPostal: esValido ? codigoPostal : '', alcance }
    localStorage.setItem('mimo.ubicacion', JSON.stringify(ubicacion))
    navigate('/buscar')
  }

  return (
    <main className="ubicacion">
      <OnboardingHeader titulo="Encuentra a tu compañero ideal" imagen="/images/pin.png" volverA="/onboarding-2" />

      <div className="ubicacion__contenido">
        <div className="ubicacion__relleno" aria-hidden="true" />
        <LocationButton onCodigo={setCodigoPostal} onError={setError} />
        <Separator />
        <PostalCodeInput
          valor={codigoPostal}
          conError={hayError}
          onChange={(valor) => {
            setCodigoPostal(valor)
            setError('')
          }}
        />
        {hayError && (
          <p className="ubicacion__aviso ubicacion__aviso--error" role="alert">
            <CircleAlert className="ubicacion__icono-aviso" aria-hidden="true" />
            {aviso}
          </p>
        )}
        <div className="ubicacion__relleno" aria-hidden="true" />
        <ScopeSlider valor={alcance} onChange={setAlcance} />
        <div className="ubicacion__relleno ubicacion__relleno--doble" aria-hidden="true" />
        <p className="ubicacion__ayuda" role="status">
          {!puedeBuscar && !hayError && 'Escribe tu código postal para continuar.'}
        </p>
        <MimoBtn
          label="¡Buscar animales!"
          variant={puedeBuscar ? 'primary' : 'disabled'}
          onClick={buscar}
        />
        <OnboardingDots current={2} />
      </div>
    </main>
  )
}

export default Onboarding3Page