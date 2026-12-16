const express = require('express')
const router = express.Router()
const Plataforma = require('../models/plataforma')

// Responde en /plataformas (el prefijo lo pone app.use)
router.get('/', async (req, res) => {
  try {
    const arrayPlataformas = await Plataforma.find().sort({ nombre: 1 })
    res.render('plataformas', { titulo: 'Plataformas', arrayPlataformas })
  } catch (err) {
    res.status(500).send('Error al consultar la base de datos: ' + err.message)
  }
})

module.exports = router
