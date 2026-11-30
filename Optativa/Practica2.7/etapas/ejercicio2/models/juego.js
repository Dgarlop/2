const mongoose = require('mongoose')

const juegoSchema = new mongoose.Schema({
  titulo: { type: String, required: true },
  plataforma: { type: String, required: true },
  precio: { type: Number, required: true }
})

// Tercer parámetro: nombre EXACTO de la colección en Atlas ('juegos')
module.exports = mongoose.model('Juego', juegoSchema, 'juegos')
