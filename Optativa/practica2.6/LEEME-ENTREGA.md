# Práctica U2.6 · Cómo usar este paquete

- `tienda-juegos/` → el proyecto **final** (estado del ejercicio 3). Es la carpeta que se sube a git (ya incluye `.gitignore` con `node_modules`).
- `etapas/ejercicio1/` y `etapas/ejercicio2/` → cómo queda el proyecto al terminar cada ejercicio, para sacar las capturas de cada uno.

## 1. Probar cada etapa

```
cd etapas/ejercicio1      (o ejercicio2, o ../tienda-juegos)
npm install
npm start
```

(En PowerShell, si `npm` da un error de scripts deshabilitados, usa `npm.cmd install` y `npm.cmd start`.)

El puerto es el 3000 (como en el `app.js` de partida), así que para cambiar de etapa para el servidor anterior con `Ctrl+C`.

## 2. Capturas (una por cada dirección de las tablas «Comprobación»)

| Ejercicio | Direcciones |
|---|---|
| 1 | `/`, `/contacto`, `/juegos` (404) |
| 2 | `/juegos`, `/juegos` con el array vacío, `/juegos/juegos` (404) |
| 3 | `/juegos`, `/juegos/baratos`, `/plataformas` y el menú con los cinco botones |

- **Array vacío (ej. 2):** en `routes/juegos.js` cambia el array por `const arrayJuegos = []`, guarda, recarga `/juegos`, haz la captura y vuelve a dejar los cinco juegos.
- **`/juegos/juegos`:** debe salir la página 404; si saliera la tabla, habrías repetido el prefijo en el router.

## 3. Subir a git

```
cd tienda-juegos
git init
git add .
git commit -m "Práctica U2.6: GameZone con express.Router"
git branch -M main
git remote add origin <URL-de-tu-repositorio>
git push -u origin main
```

Añade el PDF con las capturas a la carpeta antes del `git add`.
