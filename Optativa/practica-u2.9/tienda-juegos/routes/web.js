const express = require('express')
const router = express.Router()
const Juego = require('../models/juego')
const Plataforma = require('../models/plataforma')

// Portada con estadísticas contadas por la base de datos
router.get('/', async (req, res) => {
  try {
    const totalJuegos = await Juego.countDocuments()
    const totalPlataformas = await Plataforma.countDocuments()
    const juegosSwitch = await Juego.countDocuments({ plataforma: 'Switch' })
    res.render('index', { titulo: 'Inicio', totalJuegos, totalPlataformas, juegosSwitch })
  } catch (err) {
    res.status(500).send('Error al consultar la base de datos: ' + err.message)
  }
})

router.get('/contacto', (req, res) => {
  res.render('contacto', { titulo: 'Contacto' })
})

module.exports = router
