import { Check } from 'lucide-react'
import '../../styles/main/AnimalCard.css'

interface Props {
  texto: string
  imagen: string
  marcada: boolean
  ancha?: boolean
  onClick: () => void
}

function AnimalCard({ texto, imagen, marcada, ancha = false, onClick }: Props) {
    
  let clases = 'tarjeta'
  if (ancha) clases += ' tarjeta--ancha'
  if (marcada) clases += ' tarjeta--marcada'

  return (
    <button type="button" className={clases} aria-pressed={marcada} onClick={onClick}>
      <span className="tarjeta__check" aria-hidden="true">
        {marcada && <Check className="tarjeta__check-icono" />}
      </span>
      <img className="tarjeta__imagen" src={imagen} alt="" />
      <span>{texto}</span>
    </button>
  )
}

export default AnimalCard