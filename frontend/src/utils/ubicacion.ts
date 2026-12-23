const URL_CARTOCIUDAD = 'https://www.cartociudad.es/geocoder/api/geocoder/reverseGeocode'

function obtenerPosicion(): Promise<GeolocationPosition> {
  return new Promise((resolve, reject) => {
    navigator.geolocation.getCurrentPosition(resolve, reject, { timeout: 10000 })
  })
}

export async function obtenerCodigoPostal(): Promise<string> {
  const posicion = await obtenerPosicion()
  const latitud = posicion.coords.latitude.toFixed(3)
  const longitud = posicion.coords.longitude.toFixed(3)

  const respuesta = await fetch(`${URL_CARTOCIUDAD}?lat=${latitud}&lon=${longitud}`, {
    signal: AbortSignal.timeout(8000),
  })
  if (!respuesta.ok) {
    throw new Error('CartoCiudad no ha respondido bien')
  }
  const datos = await respuesta.json()

  if (!datos?.postalCode) {
    throw new Error('No hay código postal para esta posición')
  }

  return datos.postalCode
}