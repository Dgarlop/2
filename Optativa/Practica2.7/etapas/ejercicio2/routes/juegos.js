const express = require('express')
const router = express.Router()
const Juego = require('../models/juego')

// Responde en /juegos (el prefijo lo pone app.use)
router.get('/', async (req, res) => {
  try {
    const arrayJuegos = await Juego.find().sort({ titulo: 1 })
    res.render('juegos', { titulo: 'Juegos', arrayJuegos })
  } catch (err) {
    res.status(500).send('Error al consultar la base de datos: ' + err.message)
  }
})

// Responde en /juegos/baratos: el filtro lo hace MongoDB ($lt = menor que)
router.get('/baratos', async (req, res) => {
  try {
    const arrayJuegos = await Juego.find({ precio: { $lt: 30 } }).sort({ precio: 1 })
    res.render('juegos', { titulo: 'Juegos de menos de 30 €', arrayJuegos })
  } catch (err) {
    res.status(500).send('Error al consultar la base de datos: ' + err.message)
  }
})

module.exports = router
