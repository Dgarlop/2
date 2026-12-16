// Servidor del cliente: solo sirve la carpeta public en el puerto 4200
// (así hará Angular: un origen distinto al de la API, que está en el 3000)
const express = require('express')
const path = require('path')

const app = express()
const PORT = 4200

app.use(express.static(path.join(__dirname, 'public')))

app.listen(PORT, () => {
  console.log(`Cliente en http://localhost:${PORT}`)
})
