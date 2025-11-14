package sena.adso.servlet;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import sena.adso.dao.RecipeDAO;

import sena.adso.model.RecipeRecord;
import sena.adso.util.LocalDateAdapter;
import sena.adso.util.LocalDateTimeAdapter;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import sena.adso.util.DatabaseConnection;

@WebServlet("/Recipe")
@MultipartConfig
public class RecipeServlet extends HttpServlet {

    private RecipeDAO dao = new RecipeDAO();
    private Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
            .create();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String action = request.getParameter("action");
        response.setContentType("application/json; charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            if ("getAll".equals(action)) {
                List<RecipeRecord> list = dao.getAll();
                out.print(gson.toJson(list));
                return;
            } else if ("getById".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                RecipeRecord r = dao.getById(id);
                out.print(gson.toJson(r));
                return;
            } else if ("search".equals(action)) {
                String q = request.getParameter("query");
                List<RecipeRecord> list = dao.search(q);
                out.print(gson.toJson(list));
                return;
            } else if ("getExternal".equals(action)) {
                String q = request.getParameter("query");
                // call TheMealDB: https://www.themealdb.com/api/json/v1/1/search.php?s=
                String apiUrl = "https://www.themealdb.com/api/json/v1/1/search.php?s=" + java.net.URLEncoder.encode(q, "UTF-8");
                JsonObject result = callExternalApi(apiUrl);
                out.print(gson.toJson(result));
                return;
            } else if ("getExternalByCategory".equals(action)) {
                String cat = request.getParameter("category");
                String apiUrl = "https://www.themealdb.com/api/json/v1/1/filter.php?c=" + java.net.URLEncoder.encode(cat, "UTF-8");
                JsonObject result = callExternalApi(apiUrl);
                out.print(gson.toJson(result));
                return;
            } else if ("getExternalById".equals(action)) {
                String id = request.getParameter("id");
                String apiUrl = "https://www.themealdb.com/api/json/v1/1/lookup.php?i=" + java.net.URLEncoder.encode(id, "UTF-8");
                JsonObject result = callExternalApi(apiUrl);
                out.print(gson.toJson(result));
                return;
            } else if ("getExternalCategories".equals(action)) {
                String apiUrl = "https://www.themealdb.com/api/json/v1/1/list.php?c=list";
                JsonObject result = callExternalApi(apiUrl);
                out.print(gson.toJson(result));
                return;
            } else if ("health".equals(action)) {
                JsonObject obj = new JsonObject();
                try (Connection c = DatabaseConnection.getConnection();
                     Statement st = c.createStatement()) {
                    ResultSet rs = st.executeQuery("SELECT 1 FROM recipe_record LIMIT 1");
                    obj.addProperty("success", true);
                    obj.addProperty("message", "DB OK y tabla recipe_record accesible");
                } catch (Exception ex) {
                    obj.addProperty("success", false);
                    obj.addProperty("message", "DB o tabla no accesible: " + ex.getMessage());
                }
                out.print(gson.toJson(obj));
                return;
            }
            // default: serve front-end
            response.sendRedirect("index.jsp");
        } catch (Exception e) {
            e.printStackTrace();
            JsonObject obj = new JsonObject();
            obj.addProperty("success", false);
            obj.addProperty("message", e.getMessage());
            out.print(gson.toJson(obj));
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String action = request.getParameter("action");
        response.setContentType("application/json; charset=UTF-8");
        PrintWriter out = response.getWriter();

        try {
            if ("create".equals(action)) {
                RecipeRecord r = parseForm(request);
                // generate codigoRegistro if not provided
                if (r.getCodigoRegistro() == null || r.getCodigoRegistro().isEmpty()) {
                    r.setCodigoRegistro("RC-" + UUID.randomUUID().toString().substring(0,8).toUpperCase());
                }
                boolean ok = dao.create(r);
                JsonObject obj = new JsonObject();
                obj.addProperty("success", ok);
                if (!ok) obj.addProperty("message", "No se pudo guardar. Verifique BD 'recipe_api', tabla 'recipe_record' y credenciales");
                out.print(gson.toJson(obj));
                return;
            } else if ("update".equals(action)) {
                int id = Integer.parseInt(request.getParameter("id"));
                RecipeRecord r = parseForm(request);
                r.setId(id);
                boolean ok = dao.update(r);
                JsonObject obj = new JsonObject();
                obj.addProperty("success", ok);
                if (!ok) obj.addProperty("message", "No se pudo actualizar. Verifique la conexión a BD y la existencia del registro");
                out.print(gson.toJson(obj));
                return;
            }
            // delete via HTTP DELETE (handled in doDelete)
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid action");
        } catch (Exception e) {
            e.printStackTrace();
            JsonObject obj = new JsonObject();
            obj.addProperty("success", false);
            obj.addProperty("message", e.getMessage());
            out.print(gson.toJson(obj));
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String idS = request.getParameter("id");
        JsonObject obj = new JsonObject();
        if (idS == null) {
            obj.addProperty("success", false);
            obj.addProperty("message", "id requerido");
        } else {
            int id = Integer.parseInt(idS);
            boolean ok = dao.delete(id);
            obj.addProperty("success", ok);
        }
        response.setContentType("application/json; charset=UTF-8");
        response.getWriter().print(gson.toJson(obj));
    }

    private RecipeRecord parseForm(HttpServletRequest request) throws IOException, ServletException {
        RecipeRecord r = new RecipeRecord();
        r.setCodigoRegistro(request.getParameter("codigoRegistro"));
        r.setMealId(request.getParameter("mealId"));
        r.setNombreReceta(request.getParameter("nombreReceta"));
        r.setCategoria(request.getParameter("categoria"));
        r.setArea(request.getParameter("area"));
        r.setInstrucciones(request.getParameter("instrucciones"));
        r.setIngredientes(request.getParameter("ingredientes"));
        r.setMedidas(request.getParameter("medidas"));
        r.setImagenUrl(request.getParameter("imagenUrl"));
        r.setVideoUrl(request.getParameter("videoUrl"));
        r.setNombreCocinero(request.getParameter("nombreCocinero"));
        r.setEmailCocinero(request.getParameter("emailCocinero"));
        r.setDificultad(request.getParameter("dificultad"));
        String tp = request.getParameter("tiempoPreparacion");
        if (tp != null && !tp.isEmpty()) r.setTiempoPreparacion(Integer.parseInt(tp));
        String por = request.getParameter("porciones");
        if (por != null && !por.isEmpty()) r.setPorciones(Integer.parseInt(por));
        String cal = request.getParameter("calificacion");
        if (cal != null && !cal.isEmpty()) r.setCalificacion(Integer.parseInt(cal));
        r.setNotas(request.getParameter("notas"));
        String prep = request.getParameter("preparado");
        r.setPreparado("on".equals(prep) || "true".equals(prep));
        String fp = request.getParameter("fechaPreparacion");
        if (fp != null && !fp.isEmpty()) r.setFechaPreparacion(LocalDate.parse(fp));
        return r;
    }

    private JsonObject callExternalApi(String apiUrl) {
        JsonObject json = new JsonObject();
        try {
            URL url = new URL(apiUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept","application/json");
            int status = conn.getResponseCode();
            if (status != 200) {
                json.addProperty("success", false);
                json.addProperty("message", "Error from external API: " + status);
                return json;
            }
            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            String body = br.lines().collect(Collectors.joining("\n"));
            br.close();
            json = gson.fromJson(body, JsonObject.class);
            json.addProperty("success", true);
        } catch (Exception e) {
            json.addProperty("success", false);
            json.addProperty("message", "Error al conectar con API externa: " + e.getMessage());
        }
        return json;
    }
}
