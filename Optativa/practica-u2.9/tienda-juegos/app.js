require('dotenv').config() // primera línea: carga las variables del .env en process.env
const express = require('express')
const mongoose = require('mongoose')
const cors = require('cors')
const app = express()
const PORT = process.env.PORT || 3000

app.set('view engine', 'ejs')
app.set('views', __dirname + '/views')

app.use(express.json()) // sin esto req.body llega vacío en la API (ya estaba desde la U2.8)
app.use(express.static(__dirname + '/public'))

// CORS: solo en /api y solo para el origen del cliente (puerto 4200). Antes de las rutas.
app.use('/api', cors({ origin: 'http://localhost:4200' }))

// Conexión a MongoDB Atlas: la cadena (con usuario y contraseña) vive en el .env
mongoose.connect(process.env.MONGODB_URI)
  .then(() => console.log('Base de datos conectada'))
  .catch(err => console.log('Error BD:', err.message))

// Las rutas viven en ficheros propios (express.Router).
// URL final = prefijo de app.use + ruta del router
app.use('/', require('./routes/web'))
app.use('/juegos', require('./routes/juegos'))
app.use('/plataformas', require('./routes/plataformas'))
app.use('/api/juegos', require('./routes/api')) // API REST (JSON), antes del 404

// Si el cuerpo de una petición a la API no es un JSON válido, responder JSON y no HTML
app.use((err, req, res, next) => {
  if (err.type === 'entity.parse.failed') {
    return res.status(400).json({ error: 'El cuerpo de la petición no es un JSON válido' })
  }
  next(err)
})

// 404: siempre la última
app.use((req, res) => {
  res.status(404).render('404', { titulo: 'Página no encontrada' })
})

app.listen(PORT, () => {
  console.log(`Servidor en http://localhost:${PORT}`)
})
