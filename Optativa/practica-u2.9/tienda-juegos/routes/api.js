const express = require('express')
const router = express.Router()
const Juego = require('../models/juego')

const MSG_REPETIDO = 'Ya existe un juego con ese título'
const MSG_REVISA = 'Revisa los datos: título, plataforma y precio (0 o más) son obligatorios'
const MSG_ID = 'Id no válido'
const MSG_NO_EXISTE = 'Juego no encontrado'

// Un id de MongoDB son 24 caracteres hexadecimales
const idValido = (id) => /^[0-9a-fA-F]{24}$/.test(id)

// Respuesta de error de POST/PUT: título repetido (error 11000 del índice unique) u otros datos no válidos
function errorDatos(err, res) {
  if (err.code === 11000) {
    return res.status(400).json({ error: MSG_REPETIDO })
  }
  return res.status(400).json({ error: MSG_REVISA })
}

// GET /api/juegos            -> todos, ordenados por título
// GET /api/juegos?plataforma=Switch&max=30  -> filtros opcionales y combinables
router.get('/', async (req, res) => {
  try {
    const filtro = {}

    if (typeof req.query.plataforma === 'string' && req.query.plataforma !== '') {
      filtro.plataforma = req.query.plataforma
    }

    if (req.query.max !== undefined) {
      const texto = req.query.max
      const max = Number(texto) // req.query.max siempre llega como texto
      if (typeof texto !== 'string' || texto.trim() === '' || isNaN(max)) {
        return res.status(400).json({ error: 'max debe ser un número' })
      }
      filtro.precio = { $lte: max } // menor o igual
    }

    const juegos = await Juego.find(filtro).sort({ titulo: 1 })
    res.json(juegos)
  } catch (err) {
    res.status(500).json({ error: 'Error del servidor' })
  }
})

// GET /api/juegos/:id
router.get('/:id', async (req, res) => {
  const { id } = req.params
  if (!idValido(id)) {
    return res.status(400).json({ error: MSG_ID })
  }
  try {
    const juego = await Juego.findById(id)
    if (!juego) {
      return res.status(404).json({ error: MSG_NO_EXISTE })
    }
    res.json(juego)
  } catch (err) {
    res.status(500).json({ error: 'Error del servidor' })
  }
})

// POST /api/juegos -> 201 con el juego creado
router.post('/', async (req, res) => {
  const { titulo, plataforma, precio } = req.body ?? {} // solo los campos permitidos
  try {
    const juego = await Juego.create({ titulo, plataforma, precio })
    res.status(201).json(juego)
  } catch (err) {
    errorDatos(err, res)
  }
})

// PUT /api/juegos/:id -> modifica solo los campos que lleguen, 200 con el juego ya modificado
router.put('/:id', async (req, res) => {
  const { id } = req.params
  if (!idValido(id)) {
    return res.status(400).json({ error: MSG_ID })
  }

  const cambios = {}
  for (const campo of ['titulo', 'plataforma', 'precio']) {
    if (req.body && req.body[campo] !== undefined) {
      cambios[campo] = req.body[campo]
    }
  }

  try {
    const juego = await Juego.findByIdAndUpdate(id, cambios, {
      returnDocument: 'after', // devuelve el documento ya modificado
      runValidators: true      // aplica las validaciones del esquema también al actualizar
    })
    if (!juego) {
      return res.status(404).json({ error: MSG_NO_EXISTE })
    }
    res.json(juego)
  } catch (err) {
    errorDatos(err, res)
  }
})

// DELETE /api/juegos/:id -> 204 sin cuerpo
router.delete('/:id', async (req, res) => {
  const { id } = req.params
  if (!idValido(id)) {
    return res.status(400).json({ error: MSG_ID })
  }
  try {
    const juego = await Juego.findByIdAndDelete(id)
    if (!juego) {
      return res.status(404).json({ error: MSG_NO_EXISTE })
    }
    res.status(204).end()
  } catch (err) {
    res.status(500).json({ error: 'Error del servidor' })
  }
})

module.exports = router
