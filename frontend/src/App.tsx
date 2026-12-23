import { Routes, Route } from 'react-router'
import IntroPage from './pages/IntroPage.tsx'
import Onboarding2Page from './pages/Onboarding2Page.tsx'
import Onboarding3Page from './pages/Onboarding3Page.tsx'
import BuscarPage from './pages/BuscarPage.tsx'

function App() {
  return (
    <Routes>
      <Route path="/" element={<IntroPage />} />
      <Route path="/onboarding-2" element={<Onboarding2Page />} />
      <Route path="/onboarding-3" element={<Onboarding3Page />} />
      <Route path="/buscar" element={<BuscarPage />} />
    </Routes>
  )
}

export default App