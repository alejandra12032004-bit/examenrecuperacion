package com.example.awsdemo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class MessageResponse {
    private String mensaje;
    private String timestamp;
    private String botonPresionado;
    private String servidor;
    private String sistemaOperativo;
    
    public MessageResponse(String mensaje, String botonPresionado) {
        this.mensaje = mensaje;
        this.botonPresionado = botonPresionado;
        this.timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        this.servidor = System.getenv("HOSTNAME") != null ? 
            System.getenv("HOSTNAME") : "localhost";
        this.sistemaOperativo = System.getProperty("os.name") + " " + 
            System.getProperty("os.version");
    }
    
    // Getters y Setters
    public String getMensaje() {
        return mensaje;
    }
    
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    public String getTimestamp() {
        return timestamp;
    }
    
    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
    
    public String getBotonPresionado() {
        return botonPresionado;
    }
    
    public void setBotonPresionado(String botonPresionado) {
        this.botonPresionado = botonPresionado;
    }
    
    public String getServidor() {
        return servidor;
    }
    
    public void setServidor(String servidor) {
        this.servidor = servidor;
    }
    
    public String getSistemaOperativo() {
        return sistemaOperativo;
    }
    
    public void setSistemaOperativo(String sistemaOperativo) {
        this.sistemaOperativo = sistemaOperativo;
    }
}
