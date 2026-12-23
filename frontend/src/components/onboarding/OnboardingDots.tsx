import '../../styles/onboarding/OnboardingDots.css'

interface Props {
  total?: number
  current: number
}

function OnboardingDots({ total = 3, current }: Props) {
  const puntos = Array.from({ length: total })

  return (
    <div className="dots">
      {puntos.map((_, indice) => (
        <span
          key={indice}
          className={indice === current ? 'dots__item dots__item--activo' : 'dots__item'}
        />
      ))}
    </div>
  )
}

export default OnboardingDots