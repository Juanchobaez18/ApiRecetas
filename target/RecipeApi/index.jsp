<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html>
<head>
  <meta charset="utf-8"/>
  <title>RecipeApi - TheMealDB</title>
  <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
  <link href="css/styles.css" rel="stylesheet">
  
</head>
<body class="p-4">
<div class="container">
  <h1>RecipeApi - TheMealDB</h1>

  <div class="row">
    <div class="col-md-5">
      <form id="recipeForm">
        <input type="hidden" id="id" name="id"/>
        <input type="hidden" id="codigoRegistro" name="codigoRegistro"/>
        <input type="hidden" id="mealId" name="mealId"/>
        <div class="mb-3">
          <label>Nombre receta</label>
          <input class="form-control" id="nombreReceta" name="nombreReceta" required/>
        </div>
        <div class="mb-3">
          <label>MealDB search</label>
          <div class="input-group">
            <input id="searchMeal" class="form-control" placeholder="Buscar en TheMealDB por nombre"/>
            <button id="btnSearchMeal" class="btn btn-outline-secondary" type="button">Buscar</button>
          </div>
        </div>
        <div class="mb-3">
          <label>Buscar por categoría (TheMealDB)</label>
          <div class="input-group">
            <input id="categoryMeal" class="form-control" placeholder="Ej: Chicken, Beef, Dessert..."/>
            <button id="btnSearchCategory" class="btn btn-outline-secondary" type="button">Listar</button>
          </div>
          <div id="categoryResults" class="mt-2 small"></div>
        </div>
        <div class="mb-3">
          <label>Categorías disponibles</label>
          <div class="input-group">
            <select id="categorySelect" class="form-select">
              <option value="">Seleccione categoría...</option>
            </select>
            <button id="btnSelectCategory" class="btn btn-outline-secondary" type="button">Buscar</button>
          </div>
        </div>
        <div class="mb-3">
          <label class="d-block">Resultados TheMealDB</label>
          <div id="mealResults" class="row row-cols-2 g-2"></div>
        </div>
        <div class="mb-3">
          <label>Categoria</label>
          <input class="form-control" id="categoria" name="categoria"/>
        </div>
        <div class="mb-3">
          <label>Area</label>
          <input class="form-control" id="area" name="area"/>
        </div>
        <div class="mb-3">
          <label>Instrucciones</label>
          <textarea class="form-control" id="instrucciones" name="instrucciones"></textarea>
        </div>
        <div class="mb-3">
          <label>Ingredientes (CSV)</label>
          <input class="form-control" id="ingredientes" name="ingredientes"/>
        </div>
        <div class="mb-3">
          <label>Medidas (CSV)</label>
          <input class="form-control" id="medidas" name="medidas"/>
        </div>
        <div class="mb-3">
          <label>Imagen URL</label>
          <input class="form-control" id="imagenUrl" name="imagenUrl"/>
        </div>
        <div class="mb-3">
          <label>Video URL</label>
          <input class="form-control" id="videoUrl" name="videoUrl"/>
        </div>
        <div class="mb-3">
          <label>Nombre cocinero</label>
          <input class="form-control" id="nombreCocinero" name="nombreCocinero"/>
        </div>
        <div class="mb-3">
          <label>Email cocinero</label>
          <input class="form-control" id="emailCocinero" name="emailCocinero" type="email"/>
        </div>
        <div class="mb-3">
          <label>Dificultad</label>
          <select class="form-select" id="dificultad" name="dificultad">
            <option value="">Seleccione...</option>
            <option>Fácil</option>
            <option>Media</option>
            <option>Difícil</option>
          </select>
        </div>
        <div class="mb-3">
          <label>Tiempo preparación (min)</label>
          <input class="form-control" id="tiempoPreparacion" name="tiempoPreparacion" type="number"/>
        </div>
        <div class="mb-3">
          <label>Porciones</label>
          <input class="form-control" id="porciones" name="porciones" type="number"/>
        </div>
        <div class="mb-3">
          <label>Calificación</label>
          <input class="form-control" id="calificacion" name="calificacion" type="number" min="1" max="10"/>
        </div>
        <div class="mb-3">
          <label>Fecha de preparación</label>
          <input class="form-control" id="fechaPreparacion" name="fechaPreparacion" type="date"/>
        </div>
        <div class="mb-3">
          <label>Notas</label>
          <textarea class="form-control" id="notas" name="notas"></textarea>
        </div>
        <div class="mb-3 form-check">
          <input type="checkbox" class="form-check-input" id="preparado" name="preparado"/>
          <label class="form-check-label" for="preparado">Preparado</label>
        </div>
        <button id="btnSave" class="btn btn-primary" type="submit">Guardar</button>
        <button id="btnClear" class="btn btn-secondary" type="button">Limpiar</button>
      </form>
    </div>

    <div class="col-md-7">
      <h4>Recetario</h4>
      <div class="mb-3">
        <input id="q" class="form-control" placeholder="Buscar por nombre..."/>
      </div>
      <table class="table table-striped" id="tableRecipes">
        <thead><tr><th>ID</th><th>Nombre</th><th>Categoria</th><th>Area</th><th>Acciones</th></tr></thead>
        <tbody></tbody>
      </table>
    </div>
  </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/axios/dist/axios.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/sweetalert2@11"></script>

<!-- Spinner de carga -->
<div id="loadingSpinner">
  <div class="spinner"></div>
</div>

<!-- Scripts -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
<script src="js/app.js"></script>
<script src="js/animations.js"></script>

</body>
</html>
