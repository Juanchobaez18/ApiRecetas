package sena.adso.dao;

import java.util.List;
import sena.adso.model.RecipeRecord;
import sena.adso.util.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;

public class RecipeDAO {

    public RecipeDAO() {}

    public boolean create(RecipeRecord record) {
        String sql = "INSERT INTO recipe_record (codigoRegistro, mealId, nombreReceta, categoria, area, instrucciones, ingredientes, medidas, imagenUrl, videoUrl, nombreCocinero, emailCocinero, dificultad, tiempoPreparacion, porciones, calificacion, notas, preparado, fechaPreparacion) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, record.getCodigoRegistro());
            ps.setString(2, record.getMealId());
            ps.setString(3, record.getNombreReceta());
            ps.setString(4, record.getCategoria());
            ps.setString(5, record.getArea());
            ps.setString(6, record.getInstrucciones());
            ps.setString(7, record.getIngredientes());
            ps.setString(8, record.getMedidas());
            ps.setString(9, record.getImagenUrl());
            ps.setString(10, record.getVideoUrl());
            ps.setString(11, record.getNombreCocinero());
            ps.setString(12, record.getEmailCocinero());
            ps.setString(13, record.getDificultad());
            ps.setObject(14, record.getTiempoPreparacion(), Types.INTEGER);
            ps.setObject(15, record.getPorciones(), Types.INTEGER);
            ps.setObject(16, record.getCalificacion(), Types.INTEGER);
            ps.setString(17, record.getNotas());
            ps.setBoolean(18, record.isPreparado());
            if (record.getFechaPreparacion() != null)
                ps.setDate(19, java.sql.Date.valueOf(record.getFechaPreparacion()));
            else
                ps.setNull(19, Types.DATE);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean update(RecipeRecord record) {
        String sql = "UPDATE recipe_record SET nombreReceta=?, categoria=?, area=?, instrucciones=?, ingredientes=?, medidas=?, imagenUrl=?, videoUrl=?, nombreCocinero=?, emailCocinero=?, dificultad=?, tiempoPreparacion=?, porciones=?, calificacion=?, notas=?, preparado=?, fechaPreparacion=? WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, record.getNombreReceta());
            ps.setString(2, record.getCategoria());
            ps.setString(3, record.getArea());
            ps.setString(4, record.getInstrucciones());
            ps.setString(5, record.getIngredientes());
            ps.setString(6, record.getMedidas());
            ps.setString(7, record.getImagenUrl());
            ps.setString(8, record.getVideoUrl());
            ps.setString(9, record.getNombreCocinero());
            ps.setString(10, record.getEmailCocinero());
            ps.setString(11, record.getDificultad());
            ps.setObject(12, record.getTiempoPreparacion(), Types.INTEGER);
            ps.setObject(13, record.getPorciones(), Types.INTEGER);
            ps.setObject(14, record.getCalificacion(), Types.INTEGER);
            ps.setString(15, record.getNotas());
            ps.setBoolean(16, record.isPreparado());
            if (record.getFechaPreparacion() != null)
                ps.setDate(17, java.sql.Date.valueOf(record.getFechaPreparacion()));
            else
                ps.setNull(17, Types.DATE);
            ps.setInt(18, record.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM recipe_record WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<RecipeRecord> getAll() {
        List<RecipeRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM recipe_record ORDER BY id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) list.add(mapResultSet(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public RecipeRecord getById(int id) {
        String sql = "SELECT * FROM recipe_record WHERE id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapResultSet(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<RecipeRecord> search(String q) {
        List<RecipeRecord> list = new ArrayList<>();
        String sql = "SELECT * FROM recipe_record WHERE nombreReceta LIKE ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + q + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapResultSet(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private RecipeRecord mapResultSet(ResultSet rs) throws SQLException {
        RecipeRecord r = new RecipeRecord();
        r.setId(rs.getInt("id"));
        r.setCodigoRegistro(rs.getString("codigoRegistro"));
        r.setMealId(rs.getString("mealId"));
        r.setNombreReceta(rs.getString("nombreReceta"));
        r.setCategoria(rs.getString("categoria"));
        r.setArea(rs.getString("area"));
        r.setInstrucciones(rs.getString("instrucciones"));
        r.setIngredientes(rs.getString("ingredientes"));
        r.setMedidas(rs.getString("medidas"));
        r.setImagenUrl(rs.getString("imagenUrl"));
        r.setVideoUrl(rs.getString("videoUrl"));
        r.setNombreCocinero(rs.getString("nombreCocinero"));
        r.setEmailCocinero(rs.getString("emailCocinero"));
        r.setDificultad(rs.getString("dificultad"));
        r.setTiempoPreparacion((Integer) rs.getObject("tiempoPreparacion"));
        r.setPorciones((Integer) rs.getObject("porciones"));
        r.setCalificacion((Integer) rs.getObject("calificacion"));
        r.setNotas(rs.getString("notas"));
        r.setPreparado(rs.getBoolean("preparado"));
        Date fecha = rs.getDate("fechaPreparacion");
        if (fecha != null) r.setFechaPreparacion(fecha.toLocalDate());
        return r;
    }
}
