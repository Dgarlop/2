const mongoose = require('mongoose')

const juegoSchema = new mongoose.Schema({
  // unique NO es un validador: crea un índice en MongoDB que rechaza títulos repetidos
  titulo: { type: String, required: true, unique: true, trim: true },
  plataforma: { type: String, required: true, trim: true },
  precio: { type: Number, required: true, min: 0 }
})

// Tercer parámetro: nombre EXACTO de la colección en Atlas ('juegos')
module.exports = mongoose.model('Juego', juegoSchema, 'juegos')
