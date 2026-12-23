import { useState } from 'react'
import { LoaderCircle, Navigation } from 'lucide-react'
import { obtenerCodigoPostal } from '../../utils/ubicacion.ts'
import '../../styles/onboarding/LocationButton.css'

interface Props {
  onCodigo: (codigo: string) => void
  onError: (mensaje: string) => void
}

function LocationButton({ onCodigo, onError }: Props) {
  const [buscando, setBuscando] = useState(false)

  async function usarUbicacion() {
    setBuscando(true)
    onError('')                                              // Borro el error de un intento anterior

    try {
      onCodigo(await obtenerCodigoPostal())
    } catch {
      onError('No hemos podido saber tu ubicación. Escribe tu código postal.')
    }

    setBuscando(false)
  }

  return (
    <div className="ubicacion-actual">
      <button
        type="button"
        className="ubicacion-actual__boton"
        aria-busy={buscando}
        disabled={buscando}                                                                 // Lo apago mientras se busca para no pulsar dos veces
        onClick={usarUbicacion}
      >
        {buscando ? (
          <LoaderCircle className="ubicacion-actual__icono ubicacion-actual__icono--girando" aria-hidden="true" />
        ) : (
          <Navigation className="ubicacion-actual__icono" aria-hidden="true" />
        )}
        {buscando ? 'Buscando...' : 'Usar mi ubicación actual'}
      </button>
      <small className="ubicacion-actual__credito">
        Datos: CartoCiudad © Instituto Geográfico Nacional
      </small>
    </div>
  )
}

export default LocationButton