# tienda-juegos (GameZone) · MongoDB Atlas

Panel de la tienda de videojuegos con Express, EJS, Bootstrap, `express.Router` y MongoDB Atlas (mongoose).

## Puesta en marcha

1. `npm install`
2. Copia `.env.example` a `.env` y escribe tus datos reales (usuario, contraseña y cluster de Atlas). El `.env` **no se sube a git**.
3. `npm run dev` (o `npm start`)

## Variables de entorno

| Variable | Descripción |
|---|---|
| `PORT` | Puerto del servidor (3000 si no existe) |
| `MONGODB_URI` | Cadena de conexión de Atlas, terminada en `/gamezone` |

## Colecciones (base de datos `gamezone`)

- `juegos`: `titulo`, `plataforma`, `precio`
- `plataformas`: `nombre`, `fabricante`, `anio`

## Páginas

`/` (portada con estadísticas), `/juegos`, `/juegos/baratos`, `/plataformas`, `/contacto`.
