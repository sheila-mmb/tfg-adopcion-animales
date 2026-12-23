import BackButton from './BackButton.tsx'
import '../../styles/onboarding/OnboardingHeader.css'

interface Props {
  titulo: string
  imagen?: string
  volverA?: string
}

function OnboardingHeader({ titulo, imagen, volverA }: Props) {
  let clases = 'cabecera'
  if (volverA && !imagen) clases += ' cabecera--con-volver'

  return (
    <header className={clases}>
      {volverA && <BackButton to={volverA} />}
      {imagen && <img className="cabecera__imagen" src={imagen} alt="" />}
      <h1 className="cabecera__titulo">{titulo}</h1>
    </header>
  )
}

export default OnboardingHeader
