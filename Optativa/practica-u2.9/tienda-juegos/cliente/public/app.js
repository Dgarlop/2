const API = 'http://localhost:3000/api/juegos'
const MSG_SIN_CONEXION = 'No se puede conectar con la API (¿servidor apagado o CORS?)'

const divError = document.getElementById('error')
const total = document.getElementById('total')
const tbody = document.getElementById('juegos')
const formulario = document.getElementById('formulario')

function mostrarError(mensaje) {
  divError.textContent = mensaje
  divError.classList.remove('d-none')
}

function ocultarError() {
  divError.classList.add('d-none')
}

// Crea una fila de la tabla. Se usa textContent (no innerHTML) para que un título
// con etiquetas HTML no se ejecute como código.
function crearFila(juego) {
  const fila = document.createElement('tr')

  for (const texto of [juego.titulo, juego.plataforma, `${Number(juego.precio).toFixed(2)} €`]) {
    const celda = document.createElement('td')
    celda.textContent = texto
    fila.appendChild(celda)
  }

  const celdaBoton = document.createElement('td')
  const boton = document.createElement('button')
  boton.className = 'btn btn-danger btn-sm'
  boton.textContent = 'Borrar'
  boton.dataset.id = juego._id // data-id con el _id de MongoDB
  celdaBoton.appendChild(boton)
  fila.appendChild(celdaBoton)

  return fila
}

async function cargar() {
  try {
    const respuesta = await fetch(API)
    if (!respuesta.ok) throw new Error('Respuesta ' + respuesta.status)
    const juegos = await respuesta.json()

    ocultarError()
    total.textContent = `Total: ${juegos.length} ${juegos.length === 1 ? 'juego' : 'juegos'}`
    tbody.replaceChildren(...juegos.map(crearFila))
  } catch (err) {
    mostrarError(MSG_SIN_CONEXION)
  }
}

// Añadir: POST con el cuerpo en JSON
formulario.addEventListener('submit', async (e) => {
  e.preventDefault()
  const datos = Object.fromEntries(new FormData(formulario))

  try {
    const respuesta = await fetch(API, {
      method: 'POST',
      headers: { 'Content-Type': 'application/json' },
      body: JSON.stringify(datos)
    })

    if (respuesta.status === 201) {
      formulario.reset()
      await cargar() // recarga la tabla (y oculta el error si lo había)
    } else {
      const cuerpo = await respuesta.json()
      mostrarError(cuerpo.error) // el mensaje que manda la API
    }
  } catch (err) {
    mostrarError(MSG_SIN_CONEXION)
  }
})

// Borrar: un solo listener en el tbody (delegación de eventos)
tbody.addEventListener('click', async (e) => {
  const id = e.target.dataset.id
  if (!id) return // se ha pulsado otra cosa, no un botón «Borrar»

  if (!confirm('¿Seguro que quieres borrar este juego?')) return

  try {
    const respuesta = await fetch(`${API}/${id}`, { method: 'DELETE' })
    if (respuesta.status === 204) {
      await cargar()
    } else {
      const cuerpo = await respuesta.json()
      mostrarError(cuerpo.error)
    }
  } catch (err) {
    mostrarError(MSG_SIN_CONEXION)
  }
})

cargar()
