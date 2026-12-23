import '../styles/MimoBtn.css'

interface Props {
  label: string
  variant?: 'primary' | 'disabled'
  onClick?: () => void
}

function MimoBtn({ label, variant = 'primary', onClick }: Props) {
  return (
    <button
      type="button"
      className={`mimo-btn mimo-btn--${variant}`}
      disabled={variant === 'disabled'}
      onClick={onClick}
    >
      {label}
    </button>
  )
}

export default MimoBtn