// === RecipeApi Animaciones e Interactividad ===

// Spinner de carga global
const showSpinner = () => {
  document.getElementById("loadingSpinner").style.display = "flex";
};

const hideSpinner = () => {
  document.getElementById("loadingSpinner").style.display = "none";
};

// Mostrar animación en operaciones fetch
document.addEventListener("DOMContentLoaded", () => {
  const form = document.getElementById("recipeForm");
  const search = document.getElementById("q");

  if (form) {
    form.addEventListener("submit", () => showSpinner());
  }

  if (search) {
    search.addEventListener("input", () => {
      search.style.boxShadow = "0 0 8px rgba(90, 103, 216, 0.4)";
      setTimeout(() => (search.style.boxShadow = "none"), 500);
    });
  }
});

// Pequeña animación al cargar recetas
window.addEventListener("load", () => {
  hideSpinner();
  const table = document.querySelector("#tableRecipes tbody");
  if (table) {
    table.querySelectorAll("tr").forEach((row, i) => {
      row.style.opacity = "0";
      setTimeout(() => {
        row.style.transition = "opacity 0.4s ease-in-out";
        row.style.opacity = "1";
      }, 100 * i);
    });
  }
});
