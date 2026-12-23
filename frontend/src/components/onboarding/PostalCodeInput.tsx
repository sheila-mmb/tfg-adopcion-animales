import { Search } from 'lucide-react'
import '../../styles/onboarding/PostalCodeInput.css'

interface Props {
  valor: string
  onChange: (valor: string) => void
  conError?: boolean
}

function PostalCodeInput({ valor, onChange, conError = false }: Props) {
  return (
    <label className="codigo-postal">
      <span className="codigo-postal__texto">O escribe tu código postal:</span>
      <span className={conError ? 'codigo-postal__caja codigo-postal__caja--error' : 'codigo-postal__caja'}>
        <Search className="codigo-postal__icono" aria-hidden="true" />
        <input
          className="codigo-postal__input"
          type="text"
          inputMode="numeric"
          autoComplete="postal-code"
          maxLength={5}
          placeholder="Ej: 28012"
          aria-invalid={conError}
          value={valor}
          onChange={(evento) => onChange(evento.target.value.replace(/\D/g, ''))}
        />
      </span>
    </label>
  )
}

export default PostalCodeInput
