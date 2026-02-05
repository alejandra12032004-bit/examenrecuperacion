package com.example.awsdemo;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ApiController {
    
    private int contadorBoton1 = 0;
    private int contadorBoton2 = 0;
    
    /**
     * Endpoint para el botón 1 - Información del Sistema
     */
    @GetMapping("/boton1")
    public ResponseEntity<MessageResponse> handleBoton1() {
        contadorBoton1++;
        
        MessageResponse response = new MessageResponse(
            "🖥️ ¡Información del Sistema Obtenida! Este servidor está ejecutándose " +
            "en AWS EC2 con gestión de procesos y memoria optimizada. " +
            "Has presionado este botón " + contadorBoton1 + " veces.",
            "Botón 1 - Info Sistema"
        );
        
        System.out.println("✅ Botón 1 presionado. Contador: " + contadorBoton1);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para el botón 2 - Estado del Servidor
     */
    @GetMapping("/boton2")
    public ResponseEntity<MessageResponse> handleBoton2() {
        contadorBoton2++;
        
        // Obtener información de memoria
        Runtime runtime = Runtime.getRuntime();
        long memoriaTotal = runtime.totalMemory();
        long memoriaLibre = runtime.freeMemory();
        long memoriaUsada = memoriaTotal - memoriaLibre;
        long memoriaMaxima = runtime.maxMemory();
        
        String mensajeMemoria = String.format(
            "💾 Estado del Servidor: Memoria Usada: %.2f MB | Memoria Libre: %.2f MB | " +
            "Memoria Total: %.2f MB | Memoria Máxima: %.2f MB. " +
            "Presionado %d veces.",
            memoriaUsada / 1024.0 / 1024.0,
            memoriaLibre / 1024.0 / 1024.0,
            memoriaTotal / 1024.0 / 1024.0,
            memoriaMaxima / 1024.0 / 1024.0,
            contadorBoton2
        );
        
        MessageResponse response = new MessageResponse(
            mensajeMemoria,
            "Botón 2 - Estado Servidor"
        );
        
        System.out.println("✅ Botón 2 presionado. Contador: " + contadorBoton2);
        return ResponseEntity.ok(response);
    }
    
    /**
     * Endpoint para obtener estadísticas generales
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalBoton1", contadorBoton1);
        stats.put("totalBoton2", contadorBoton2);
        stats.put("totalInteracciones", contadorBoton1 + contadorBoton2);
        
        Runtime runtime = Runtime.getRuntime();
        stats.put("procesadoresDisponibles", runtime.availableProcessors());
        stats.put("memoriaLibreMB", runtime.freeMemory() / 1024 / 1024);
        stats.put("memoriaTotalMB", runtime.totalMemory() / 1024 / 1024);
        stats.put("memoriaMaximaMB", runtime.maxMemory() / 1024 / 1024);
        
        return ResponseEntity.ok(stats);
    }
    
    /**
     * Endpoint de salud para verificar que la API está funcionando
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "API funcionando correctamente");
        health.put("timestamp", new java.util.Date().toString());
        
        return ResponseEntity.ok(health);
    }
    
    /**
     * Endpoint para resetear contadores (útil para pruebas)
     */
    @PostMapping("/reset")
    public ResponseEntity<Map<String, String>> resetContadores() {
        contadorBoton1 = 0;
        contadorBoton2 = 0;
        
        Map<String, String> response = new HashMap<>();
        response.put("message", "Contadores reseteados correctamente");
        
        System.out.println("🔄 Contadores reseteados");
        return ResponseEntity.ok(response);
    }
}
