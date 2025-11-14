package sena.adso.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class RecipeRecord implements Serializable {
    private Integer id;
    private String codigoRegistro;
    private String mealId;
    private String nombreReceta;
    private String categoria;
    private String area;
    private String instrucciones;
    private String ingredientes; // JSON string or CSV
    private String medidas; // JSON string or CSV
    private String imagenUrl;
    private String videoUrl;
    private String nombreCocinero;
    private String emailCocinero;
    private String dificultad;
    private Integer tiempoPreparacion;
    private Integer porciones;
    private Integer calificacion;
    private String notas;
    private Boolean preparado;
    private LocalDate fechaPreparacion;
    private LocalDateTime fechaRegistro;

    public RecipeRecord() {}

    public RecipeRecord(Integer id, String codigoRegistro, String mealId, String nombreReceta, String categoria, String area,
                        String instrucciones, String ingredientes, String medidas, String imagenUrl, String videoUrl,
                        String nombreCocinero, String emailCocinero, String dificultad, Integer tiempoPreparacion,
                        Integer porciones, Integer calificacion, String notas, Boolean preparado,
                        LocalDate fechaPreparacion, LocalDateTime fechaRegistro) {
        this.id = id;
        this.codigoRegistro = codigoRegistro;
        this.mealId = mealId;
        this.nombreReceta = nombreReceta;
        this.categoria = categoria;
        this.area = area;
        this.instrucciones = instrucciones;
        this.ingredientes = ingredientes;
        this.medidas = medidas;
        this.imagenUrl = imagenUrl;
        this.videoUrl = videoUrl;
        this.nombreCocinero = nombreCocinero;
        this.emailCocinero = emailCocinero;
        this.dificultad = dificultad;
        this.tiempoPreparacion = tiempoPreparacion;
        this.porciones = porciones;
        this.calificacion = calificacion;
        this.notas = notas;
        this.preparado = preparado;
        this.fechaPreparacion = fechaPreparacion;
        this.fechaRegistro = fechaRegistro;
    }

    // Getters and setters (generated)

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigoRegistro() {
        return codigoRegistro;
    }

    public void setCodigoRegistro(String codigoRegistro) {
        this.codigoRegistro = codigoRegistro;
    }

    public String getMealId() {
        return mealId;
    }

    public void setMealId(String mealId) {
        this.mealId = mealId;
    }

    public String getNombreReceta() {
        return nombreReceta;
    }

    public void setNombreReceta(String nombreReceta) {
        this.nombreReceta = nombreReceta;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getInstrucciones() {
        return instrucciones;
    }

    public void setInstrucciones(String instrucciones) {
        this.instrucciones = instrucciones;
    }

    public String getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(String ingredientes) {
        this.ingredientes = ingredientes;
    }

    public String getMedidas() {
        return medidas;
    }

    public void setMedidas(String medidas) {
        this.medidas = medidas;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public String getVideoUrl() {
        return videoUrl;
    }

    public void setVideoUrl(String videoUrl) {
        this.videoUrl = videoUrl;
    }

    public String getNombreCocinero() {
        return nombreCocinero;
    }

    public void setNombreCocinero(String nombreCocinero) {
        this.nombreCocinero = nombreCocinero;
    }

    public String getEmailCocinero() {
        return emailCocinero;
    }

    public void setEmailCocinero(String emailCocinero) {
        this.emailCocinero = emailCocinero;
    }

    public String getDificultad() {
        return dificultad;
    }

    public void setDificultad(String dificultad) {
        this.dificultad = dificultad;
    }

    public Integer getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(Integer tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public Integer getPorciones() {
        return porciones;
    }

    public void setPorciones(Integer porciones) {
        this.porciones = porciones;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(Integer calificacion) {
        this.calificacion = calificacion;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public Boolean getPreparado() {
        return preparado;
    }

    public void setPreparado(Boolean preparado) {
        this.preparado = preparado;
    }

    public java.time.LocalDate getFechaPreparacion() {
        return fechaPreparacion;
    }

    public void setFechaPreparacion(java.time.LocalDate fechaPreparacion) {
        this.fechaPreparacion = fechaPreparacion;
    }

    public java.time.LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(java.time.LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "RecipeRecord{" +
                "id=" + id +
                ", codigoRegistro='" + codigoRegistro + '\'' +
                ", nombreReceta='" + nombreReceta + '\'' +
                ", mealId='" + mealId + '\'' +
                '}';
    }

    public boolean isPreparado() {
        return preparado != null && preparado;
    }
}
