require('dotenv').config() // primera línea: carga las variables del .env en process.env
const express = require('express')
const mongoose = require('mongoose')
const app = express()
const PORT = process.env.PORT || 3000

app.set('view engine', 'ejs')
app.set('views', __dirname + '/views')
app.use(express.static(__dirname + '/public'))

// Conexión a MongoDB Atlas: la cadena (con usuario y contraseña) vive en el .env
mongoose.connect(process.env.MONGODB_URI)
  .then(() => console.log('Base de datos conectada'))
  .catch(err => console.log('Error BD:', err.message))

// Las rutas viven en ficheros propios (express.Router).
// URL final = prefijo de app.use + ruta del router
app.use('/', require('./routes/web'))
app.use('/juegos', require('./routes/juegos'))
app.use('/plataformas', require('./routes/plataformas'))

// 404: siempre la última
app.use((req, res) => {
  res.status(404).render('404', { titulo: 'Página no encontrada' })
})

app.listen(PORT, () => {
  console.log(`Servidor en http://localhost:${PORT}`)
})
