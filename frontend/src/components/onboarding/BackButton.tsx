import { useNavigate } from 'react-router'
import { ChevronLeft } from 'lucide-react'
import '../../styles/onboarding/BackButton.css'

interface Props {
  to: string
}

function BackButton({ to }: Props) {
  const navigate = useNavigate()

  return (
    <button type="button" className="volver" aria-label="Volver" onClick={() => navigate(to)}>
      <ChevronLeft className="volver__icono" aria-hidden="true" />
    </button>
  )
}

export default BackButton
