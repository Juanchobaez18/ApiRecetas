document.addEventListener('DOMContentLoaded', function() {
  const form = document.getElementById('recipeForm');
  const tableBody = document.querySelector('#tableRecipes tbody');
  const qInput = document.getElementById('q');

  function fetchAll() {
    axios.get('Recipe?action=getAll')
      .then(res => {
        renderTable(res.data);
      });
  }

  // Category search (TheMealDB)
  const btnSearchCategory = document.getElementById('btnSearchCategory');
  const categoryInput = document.getElementById('categoryMeal');
  const categoryResults = document.getElementById('categoryResults');
  if (btnSearchCategory) {
    btnSearchCategory.addEventListener('click', function() {
      const cat = categoryInput.value;
      if (!cat) return;
      categoryResults.innerHTML = 'Buscando...';
      axios.get('Recipe?action=getExternalByCategory&category=' + encodeURIComponent(cat))
        .then(res => {
          const meals = (res.data && res.data.meals) ? res.data.meals : [];
          if (meals.length === 0) { categoryResults.innerHTML = 'Sin resultados'; return; }
          const html = meals.slice(0, 12).map(m =>
            `<button type="button" class="btn btn-sm btn-outline-primary m-1" data-id="${m.idMeal}">${m.strMeal}</button>`
          ).join('');
          categoryResults.innerHTML = html;
          // attach click
          categoryResults.querySelectorAll('button[data-id]').forEach(btn => {
            btn.addEventListener('click', () => {
              const id = btn.getAttribute('data-id');
              axios.get('Recipe?action=getExternalById&id=' + encodeURIComponent(id)).then(r2 => {
                if (r2.data && r2.data.meals && r2.data.meals.length > 0) {
                  const meal = r2.data.meals[0];
                  document.getElementById('mealId').value = meal.idMeal || '';
                  document.getElementById('nombreReceta').value = meal.strMeal || '';
                  document.getElementById('categoria').value = meal.strCategory || '';
                  document.getElementById('area').value = meal.strArea || '';
                  document.getElementById('instrucciones').value = meal.strInstructions || '';
                  let ings = [], meds = [];
                  for (let i=1;i<=20;i++){
                    if (meal['strIngredient'+i]) {
                      ings.push(meal['strIngredient'+i]);
                      meds.push(meal['strMeasure'+i] || '');
                    }
                  }
                  document.getElementById('ingredientes').value = ings.join(',');
                  document.getElementById('medidas').value = meds.join(',');
                  document.getElementById('imagenUrl').value = meal.strMealThumb || '';
                  document.getElementById('videoUrl').value = meal.strYoutube || '';
                  window.scrollTo({top:0, behavior:'smooth'});
                }
              });
            });
          });
        })
        .catch(() => { categoryResults.innerHTML = 'Error al consultar categoría'; });
    });
  }
  // Load categories into select on init
  const categorySelect = document.getElementById('categorySelect');
  const mealResults = document.getElementById('mealResults');
  function populateCategories() {
    if (!categorySelect) return;
    axios.get('Recipe?action=getExternalCategories').then(res => {
      const cats = (res.data && res.data.meals) ? res.data.meals : [];
      cats.forEach(c => {
        const opt = document.createElement('option');
        opt.value = c.strCategory;
        opt.textContent = c.strCategory;
        categorySelect.appendChild(opt);
      });
    });
  }

  // Search by selected category and render grid
  const btnSelectCategory = document.getElementById('btnSelectCategory');
  if (btnSelectCategory && categorySelect) {
    btnSelectCategory.addEventListener('click', function() {
      const val = categorySelect.value;
      if (!val) return;
      mealResults.innerHTML = '';
      axios.get('Recipe?action=getExternalByCategory&category=' + encodeURIComponent(val)).then(res => {
        const meals = (res.data && res.data.meals) ? res.data.meals : [];
        renderMealsGrid(meals);
      });
    });
  }

  function renderMealsGrid(meals) {
    if (!mealResults) return;
    mealResults.innerHTML = '';
    meals.forEach(m => {
      const col = document.createElement('div');
      col.className = 'col';
      col.innerHTML = `
        <div class="card h-100">
          <img src="${m.strMealThumb || ''}" class="card-img-top" alt="${m.strMeal}"/>
          <div class="card-body p-2">
            <div class="small fw-bold">${m.strMeal}</div>
            <button type="button" class="btn btn-sm btn-primary mt-1" data-id="${m.idMeal}">Usar</button>
          </div>
        </div>`;
      mealResults.appendChild(col);
    });
    // attach clicks
    mealResults.querySelectorAll('button[data-id]').forEach(btn => {
      btn.addEventListener('click', () => loadMealById(btn.getAttribute('data-id')));
    });
  }

  function loadMealById(id) {
    axios.get('Recipe?action=getExternalById&id=' + encodeURIComponent(id)).then(r2 => {
      if (r2.data && r2.data.meals && r2.data.meals.length > 0) {
        const meal = r2.data.meals[0];
        document.getElementById('mealId').value = meal.idMeal || '';
        document.getElementById('nombreReceta').value = meal.strMeal || '';
        document.getElementById('categoria').value = meal.strCategory || '';
        document.getElementById('area').value = meal.strArea || '';
        document.getElementById('instrucciones').value = meal.strInstructions || '';
        let ings = [], meds = [];
        for (let i=1;i<=20;i++){
          if (meal['strIngredient'+i]) {
            ings.push(meal['strIngredient'+i]);
            meds.push(meal['strMeasure'+i] || '');
          }
        }
        document.getElementById('ingredientes').value = ings.join(',');
        document.getElementById('medidas').value = meds.join(',');
        document.getElementById('imagenUrl').value = meal.strMealThumb || '';
        document.getElementById('videoUrl').value = meal.strYoutube || '';
        window.scrollTo({top:0, behavior:'smooth'});
      }
    });
  }

  function renderTable(list) {
    tableBody.innerHTML = '';
    list.forEach(r => {
      const tr = document.createElement('tr');
      tr.innerHTML = `<td>${r.id}</td>
                      <td>${r.nombreReceta}</td>
                      <td>${r.categoria || ''}</td>
                      <td>${r.area || ''}</td>
                      <td>
                        <button class="btn btn-sm btn-info" data-id="${r.id}" onclick="edit(${r.id})">Editar</button>
                        <button class="btn btn-sm btn-danger" data-id="${r.id}" onclick="remove(${r.id})">Eliminar</button>
                      </td>`;
      tableBody.appendChild(tr);
    });
  }

  window.edit = function(id) {
    axios.get('Recipe?action=getById&id=' + id).then(res => {
      const r = res.data;
      document.getElementById('id').value = r.id;
      document.getElementById('codigoRegistro').value = r.codigoRegistro || '';
      document.getElementById('mealId').value = r.mealId || '';
      document.getElementById('nombreReceta').value = r.nombreReceta;
      document.getElementById('categoria').value = r.categoria;
      document.getElementById('area').value = r.area;
      document.getElementById('instrucciones').value = r.instrucciones;
      document.getElementById('ingredientes').value = r.ingredientes;
      document.getElementById('medidas').value = r.medidas;
      document.getElementById('imagenUrl').value = r.imagenUrl;
      document.getElementById('videoUrl').value = r.videoUrl || '';
      document.getElementById('nombreCocinero').value = r.nombreCocinero;
      document.getElementById('emailCocinero').value = r.emailCocinero;
      document.getElementById('dificultad').value = r.dificultad || '';
      document.getElementById('tiempoPreparacion').value = r.tiempoPreparacion || '';
      document.getElementById('porciones').value = r.porciones || '';
      document.getElementById('calificacion').value = r.calificacion || '';
      document.getElementById('fechaPreparacion').value = r.fechaPreparacion || '';
      document.getElementById('notas').value = r.notas || '';
      document.getElementById('preparado').checked = r.preparado;
      window.scrollTo({top:0, behavior:'smooth'});
    });
  }

  window.remove = function(id) {
    Swal.fire({
      title: 'Eliminar receta?',
      showCancelButton: true,
      confirmButtonText: 'Eliminar'
    }).then((result) => {
      if (result.isConfirmed) {
        axios.delete('Recipe?id=' + id).then(res => {
          fetchAll();
          Swal.fire('Eliminado', '', 'success');
        });
      }
    });
  }

  document.getElementById('btnClear').addEventListener('click', () => {
    form.reset();
    document.getElementById('id').value = '';
    document.getElementById('codigoRegistro').value = '';
    document.getElementById('mealId').value = '';
  });

  form.addEventListener('submit', function(e) {
    e.preventDefault();
    const id = document.getElementById('id').value;
    const formData = new FormData(form);
    let url = 'Recipe?action=create';
    if (id) {
      url = 'Recipe?action=update&id=' + id;
    }
    // convert FormData to URLSearchParams for axios post
    const params = new URLSearchParams();
    for (const pair of formData) {
      params.append(pair[0], pair[1]);
    }
    axios.post(url, params).then(res => {
      if (res.data.success) {
        fetchAll();
        form.reset();
        Swal.fire('Guardado', '', 'success');
      } else {
        Swal.fire('Error', res.data.message || 'No se pudo guardar', 'error');
      }
    }).catch(() => {
      Swal.fire('Error', 'No se pudo conectar con el servidor', 'error');
    }).finally(() => {
      if (typeof hideSpinner === 'function') hideSpinner();
    });
  });

  document.getElementById('btnSearchMeal').addEventListener('click', function() {
    const q = document.getElementById('searchMeal').value;
    if (!q) return;
    axios.get('Recipe?action=getExternal&query=' + encodeURIComponent(q)).then(res => {
      if (res.data && res.data.meals && res.data.meals.length > 0) {
        renderMealsGrid(res.data.meals);
      } else {
        Swal.fire('No encontrado', 'No se encontraron recetas en TheMealDB', 'info');
      }
    }).catch(err => {
      Swal.fire('Error', 'No se pudo conectar con la API externa', 'error');
    });
  });

  qInput.addEventListener('keyup', function(e){
    const v = qInput.value;
    if (v.length < 2) { fetchAll(); return; }
    axios.get('Recipe?action=search&query=' + encodeURIComponent(v)).then(res => {
      renderTable(res.data);
    });
  });

  // initial load
  fetchAll();
  populateCategories();
});
