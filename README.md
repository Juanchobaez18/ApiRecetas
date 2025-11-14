# RecipeApi (Taller API Pública)

Proyecto Maven (WAR) con Servlets + JSP que consume TheMealDB API y permite CRUD de recetas.

## Requisitos
- Java 11+
- Maven
- MySQL
- NetBeans o cualquier IDE que soporte proyectos Maven web

## Cómo ejecutar
1. Crear la base de datos:
   - Ejecutar `database.sql` en MySQL.
2. Configurar conexión en `src/main/java/sena/adso/util/DatabaseConnection.java`
   - Ajustar URL, usuario y contraseña.
3. Importar el proyecto en NetBeans como proyecto Maven.
4. Ejecutar en un servidor (Tomcat/GlassFish) integrado.

## Endpoints principales
- `GET /Recipe?action=getAll` - Lista todas las recetas (JSON)
- `GET /Recipe?action=getById&id={id}` - Obtener receta por ID
- `GET /Recipe?action=search&query={q}` - Buscar por nombre
- `GET /Recipe?action=getExternal&query={q}` - Consulta TheMealDB por nombre
- `POST /Recipe?action=create` - Crear receta (form)
- `POST /Recipe?action=update&id={id}` - Actualizar receta
- `DELETE /Recipe?id={id}` - Eliminar receta

## Notas
- El proyecto incluye `index.jsp`, `app.js` para consumir el servlet y la API externa (TheMealDB).
