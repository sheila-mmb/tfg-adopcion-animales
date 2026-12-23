import { useNavigate } from 'react-router'
import MimoBtn from '../components/MimoBtn.tsx'
import OnboardingDots from '../components/onboarding/OnboardingDots.tsx'
import '../styles/intro/IntroPage.css'


function IntroPage() {

  const navigate = useNavigate()

  return (
    <main className="intro">
      <div className="intro__imagen">
        <img className="intro__logo" src="/icono-192.png" alt="Mimo" />
        <img className="intro__sofa" src="/images/animales_sofa.png" alt="Perro y gato en un sofá" />
      </div>

      <div className="intro__contenido">
        <h1 className="intro__titulo">
            Encuentra a tu <span className="intro__destacado">nuevo amigo</span> aquí
        </h1>
        <p className="intro__subtitulo">Únete a Mimo y descubre a tu mascota ideal cerca de ti</p>

        <MimoBtn label="Empezar" onClick={() => navigate('/onboarding-2')} />
        <OnboardingDots current={0} />
      </div>

      
    </main>
  )
}

export default IntroPage