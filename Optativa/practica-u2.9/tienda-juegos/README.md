# tienda-juegos (GameZone) · MongoDB Atlas

Panel de la tienda de videojuegos con Express, EJS, Bootstrap, `express.Router`, MongoDB Atlas (mongoose) y una API REST en `/api/juegos`.

## Puesta en marcha

1. `npm install`
2. Copia `.env.example` a `.env` y escribe tus datos reales (usuario, contraseña y cluster de Atlas). El `.env` **no se sube a git**.
3. `npm run dev` (o `npm start`) → servidor y API en http://localhost:3000
4. En otra terminal, `npm run cliente` → página cliente en http://localhost:4200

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

## API REST (`/api/juegos`)

| Método y ruta | Descripción | Códigos |
|---|---|---|
| `GET /api/juegos` | Lista ordenada por título. Filtros opcionales: `?plataforma=Switch`, `?max=30` | 200, 400 |
| `GET /api/juegos/:id` | Un juego | 200, 400, 404 |
| `POST /api/juegos` | Crea un juego (`titulo`, `plataforma`, `precio`) | 201, 400 |
| `PUT /api/juegos/:id` | Modifica los campos que lleguen | 200, 400, 404 |
| `DELETE /api/juegos/:id` | Borra un juego | 204, 400, 404 |

Las peticiones de prueba están en `api.http` (extensión REST Client de VS Code).
