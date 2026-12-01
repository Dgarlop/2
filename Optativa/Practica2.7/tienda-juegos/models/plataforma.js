const mongoose = require('mongoose')

const plataformaSchema = new mongoose.Schema({
  nombre: { type: String, required: true },
  fabricante: { type: String, required: true },
  anio: { type: Number }
})

// Tercer parámetro: nombre EXACTO de la colección en Atlas ('plataformas')
module.exports = mongoose.model('Plataforma', plataformaSchema, 'plataformas')
