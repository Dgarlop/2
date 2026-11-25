# tienda-juegos (GameZone)

Panel web de la tienda de videojuegos del instituto con Express, EJS, Bootstrap y `express.Router` (práctica U2.6).

## Puesta en marcha

```
npm install
npm start        # servidor en http://localhost:3000
npm run dev      # igual, pero se reinicia al guardar cambios
```

## Estructura

```
app.js                  prefijos de los routers + 404
routes/web.js           /  y  /contacto
routes/juegos.js        /juegos  y  /juegos/baratos
routes/plataformas.js   /plataformas
views/                  vistas EJS y parciales (cabecera con Bootstrap, pie)
public/css/estilos.css  estilos propios
```

URL final = prefijo de `app.use` + ruta del router.
