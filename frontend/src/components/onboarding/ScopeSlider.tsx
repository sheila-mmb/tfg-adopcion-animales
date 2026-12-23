import type { CSSProperties } from 'react'
import '../../styles/onboarding/ScopeSlider.css'

const alcances = [
  { valor: 'provincia', texto: 'Mi provincia' },
  { valor: 'comunidad', texto: 'Mi comunidad' },
  { valor: 'pais', texto: 'Todo el país' },
] as const

export type Alcance = (typeof alcances)[number]['valor']    // El tipo de la lista, cualquiera, su valor

interface Props {
  valor: Alcance
  onChange: (valor: Alcance) => void
}

function ScopeSlider({ valor, onChange }: Props) {
  const posicion = alcances.findIndex((alcance) => alcance.valor === valor)   // Busco la posición
  const relleno = `${(posicion / (alcances.length - 1)) * 100}%`

  return (
    <div className="alcance">
      <div className="alcance__contenido">
        <p className="alcance__titulo" id="alcance-titulo">¿Hasta dónde quieres buscar?</p>
        <input
          className="alcance__barra"
          type="range"
          min={0}
          max={alcances.length - 1}
          step={1}
          value={posicion}
          aria-labelledby="alcance-titulo"
          aria-valuetext={alcances[posicion].texto}
          style={{ '--relleno': relleno } as CSSProperties}
          onChange={(evento) => onChange(alcances[Number(evento.target.value)].valor)}
        />
        <div className="alcance__textos">
          {alcances.map((alcance) => (
            <span
              key={alcance.valor}
              className={alcance.valor === valor ? 'alcance__texto alcance__texto--activo' : 'alcance__texto'}
            >
              {alcance.texto}
            </span>
          ))}
        </div>
      </div>
    </div>
  )
}

export default ScopeSlider