# 📘 Explicación del Código Java - AWS Demo App

## Universidad Católica de Cuenca - Sistemas Operativos

---

## 🎯 Visión General del Proyecto

Esta es una aplicación **Spring Boot** que demuestra:
- Creación de API REST
- Gestión de procesos en el sistema operativo
- Acceso a información de memoria y sistema
- Arquitectura cliente-servidor

---

## 📄 Archivo 1: AwsDemoApplication.java

### Ubicación
`src/main/java/com/example/awsdemo/AwsDemoApplication.java`

### Código Completo

```java
package com.example.awsdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AwsDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(AwsDemoApplication.class, args);
        System.out.println("=================================================");
        System.out.println("✅ Aplicación iniciada correctamente");
        System.out.println("🌐 Accede a: http://localhost:8080");
        System.out.println("=================================================");
    }
}
```

### Explicación Línea por Línea

**Línea 1**: `package com.example.awsdemo;`
- Define el paquete donde está esta clase
- Organiza el código en una estructura jerárquica

**Línea 3-4**: Imports
- `SpringApplication`: Clase que inicia la aplicación Spring Boot
- `SpringBootApplication`: Anotación que configura Spring Boot

**Línea 6**: `@SpringBootApplication`
- **Anotación compuesta** que incluye:
  - `@Configuration`: Marca la clase como fuente de configuración
  - `@EnableAutoConfiguration`: Activa configuración automática
  - `@ComponentScan`: Busca componentes en el paquete

**Línea 7**: `public class AwsDemoApplication`
- Clase principal de la aplicación
- Punto de entrada del programa

**Línea 9**: `public static void main(String[] args)`
- Método principal que ejecuta Java
- Aquí inicia todo el programa

**Línea 10**: `SpringApplication.run(...)`
- **Inicia el servidor Spring Boot**
- Crea el contexto de la aplicación
- Inicia el servidor Tomcat embebido en puerto 8080
- Escanea y registra todos los beans

**Líneas 11-14**: Mensajes de consola
- Confirmación visual de que la app inició
- Ayuda al usuario a saber dónde acceder

### Conceptos de Sistemas Operativos

**Proceso**: 
- Cuando ejecutas esta aplicación, el SO crea un **proceso Java**
- Puedes verlo con: `ps aux | grep java`

**Hilos (Threads)**:
- Spring Boot crea múltiples hilos:
  - Hilo principal (main)
  - Hilos para manejar peticiones HTTP
  - Hilos de gestión interna

**Memoria**:
- La JVM reserva memoria del SO
- Usa heap para objetos y stack para métodos

---

## 📄 Archivo 2: MessageResponse.java

### Ubicación
`src/main/java/com/example/awsdemo/MessageResponse.java`

### Código Completo

```java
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
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
    
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
    
    public String getBotonPresionado() { return botonPresionado; }
    public void setBotonPresionado(String botonPresionado) { 
        this.botonPresionado = botonPresionado; 
    }
    
    public String getServidor() { return servidor; }
    public void setServidor(String servidor) { this.servidor = servidor; }
    
    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { 
        this.sistemaOperativo = sistemaOperativo; 
    }
}
```

### Explicación

**Propósito**: 
- Clase modelo (POJO - Plain Old Java Object)
- Estructura los datos que se envían como respuesta JSON

**Atributos**:
- `mensaje`: Contenido principal de la respuesta
- `timestamp`: Fecha y hora de la respuesta
- `botonPresionado`: Qué botón generó la respuesta
- `servidor`: Nombre del host (importante en AWS)
- `sistemaOperativo`: Info del SO donde corre

**Constructor**:
```java
public MessageResponse(String mensaje, String botonPresionado)
```
- Recibe datos básicos
- **Automáticamente obtiene**:
  - Timestamp actual
  - Nombre del servidor (`HOSTNAME` variable de entorno)
  - Sistema operativo (`System.getProperty()`)

**Interacción con el SO**:

1. `System.getenv("HOSTNAME")`
   - Lee variable de entorno del SO
   - En AWS EC2, retorna el hostname interno

2. `System.getProperty("os.name")`
   - Pregunta al SO su nombre (Linux, Windows, Mac)

3. `System.getProperty("os.version")`
   - Versión del sistema operativo

**Getters y Setters**:
- Necesarios para que Spring Boot convierta el objeto a JSON
- Jackson (librería interna) los usa automáticamente

---

## 📄 Archivo 3: ApiController.java

### Ubicación
`src/main/java/com/example/awsdemo/ApiController.java`

### Código Completo (Parte 1 - Configuración)

```java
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
```

### Explicación Anotaciones

**`@RestController`**:
- Marca la clase como controlador REST
- Todas las respuestas se convierten automáticamente a JSON
- Combina `@Controller` + `@ResponseBody`

**`@RequestMapping("/api")`**:
- Prefijo para todas las rutas de esta clase
- Ejemplo: `/api/boton1`, `/api/stats`

**`@CrossOrigin(origins = "*")`**:
- Permite peticiones desde cualquier origen
- Necesario para que el HTML pueda llamar a la API
- En producción, especificarías dominios exactos

**Contadores**:
```java
private int contadorBoton1 = 0;
private int contadorBoton2 = 0;
```
- Variables de instancia (estado de la aplicación)
- **IMPORTANTE**: Se pierden al reiniciar el servidor
- Para persistencia real, usarías una base de datos

### Código Completo (Parte 2 - Endpoint Botón 1)

```java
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
```

### Explicación Endpoint Botón 1

**`@GetMapping("/boton1")`**:
- Define ruta: `GET /api/boton1`
- Método HTTP GET (solo lectura)

**`ResponseEntity<MessageResponse>`**:
- Tipo de retorno que permite control total de la respuesta HTTP
- Incluye código de estado, headers, y body

**Flujo de ejecución**:
1. Incrementa contador (estado en memoria)
2. Crea objeto `MessageResponse` con información
3. Imprime log en consola del servidor
4. Retorna respuesta HTTP 200 OK con JSON

**Ejemplo de respuesta JSON**:
```json
{
  "mensaje": "🖥️ ¡Información del Sistema Obtenida!...",
  "timestamp": "2025-02-04 15:30:45",
  "botonPresionado": "Botón 1 - Info Sistema",
  "servidor": "ip-172-31-45-123",
  "sistemaOperativo": "Linux 5.15.0-1048-aws"
}
```

### Código Completo (Parte 3 - Endpoint Botón 2)

```java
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
```

### Explicación Endpoint Botón 2

**`Runtime.getRuntime()`**:
- Clase especial de Java que permite interactuar con la JVM
- Puente entre Java y el Sistema Operativo

**Métodos de Runtime**:

1. `totalMemory()`: Memoria total que la JVM está usando **actualmente**
   - Puede crecer hasta `maxMemory()`
   - Medida en bytes

2. `freeMemory()`: Memoria disponible dentro del heap actual
   - Parte de `totalMemory()` no usada por objetos

3. `maxMemory()`: Memoria máxima que la JVM puede solicitar al SO
   - Definida por parámetro `-Xmx`
   - Ejemplo: `-Xmx512m` = 512 MB máximo

**Cálculo de memoria usada**:
```java
long memoriaUsada = memoriaTotal - memoriaLibre;
```

**Conversión de bytes a megabytes**:
```java
memoriaUsada / 1024.0 / 1024.0
```
- 1024 bytes = 1 KB
- 1024 KB = 1 MB
- División por `1024.0` (double) para mantener decimales

**Conceptos de SO aplicados**:
- **Heap**: Área de memoria para objetos Java
- **Stack**: Área para llamadas a métodos (no medida aquí)
- **Garbage Collector**: Libera automáticamente `freeMemory()`

### Código Completo (Parte 4 - Estadísticas)

```java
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
```

### Explicación Endpoint Stats

**`Map<String, Object>`**:
- Estructura de datos clave-valor
- Se convierte automáticamente a JSON
- `Object` permite valores de cualquier tipo

**`runtime.availableProcessors()`**:
- Retorna número de CPUs/cores disponibles
- Útil para paralelización de tareas
- En AWS t2.micro: retorna 1

**Ejemplo de respuesta**:
```json
{
  "totalBoton1": 5,
  "totalBoton2": 3,
  "totalInteracciones": 8,
  "procesadoresDisponibles": 2,
  "memoriaLibreMB": 234,
  "memoriaTotalMB": 512,
  "memoriaMaximaMB": 512
}
```

### Código Completo (Parte 5 - Health Check)

```java
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> health = new HashMap<>();
        health.put("status", "UP");
        health.put("message", "API funcionando correctamente");
        health.put("timestamp", new java.util.Date().toString());
        
        return ResponseEntity.ok(health);
    }
```

### Explicación Health Check

**Propósito**:
- Endpoint simple para verificar que la API está viva
- Usado por balanceadores de carga
- Monitoreo de disponibilidad

**Respuesta**:
```json
{
  "status": "UP",
  "message": "API funcionando correctamente",
  "timestamp": "Tue Feb 04 15:30:45 UTC 2025"
}
```

---

## 🧩 Integración con Sistemas Operativos

### 1. Gestión de Procesos

Cuando ejecutas la aplicación:

```bash
java -jar awsdemo-1.0.0.jar
```

El Sistema Operativo:
1. Crea un **proceso nuevo** con PID único
2. Asigna **memoria** (heap, stack, code)
3. Spring Boot crea **múltiples hilos**:
   - Thread principal (main)
   - Thread pool para peticiones HTTP (10 por defecto)
   - Threads internos de gestión

Ver el proceso:
```bash
ps aux | grep java
# Muestra: PID, %CPU, %MEM, comando
```

### 2. Gestión de Memoria

**Jerarquía aplicada**:
```
Registros CPU
    ↓
Caché L1/L2/L3
    ↓
RAM (donde está la JVM)
    ↓
Disco (swap si es necesario)
```

**Memoria JVM**:
- `-Xms256m`: Heap inicial mínimo
- `-Xmx512m`: Heap máximo
- El SO asigna memoria física (RSS)
- Si excede, el SO usa swap (muy lento)

Ver uso de memoria:
```bash
# Del sistema
free -h

# Del proceso Java
ps aux | grep java
# Columna RSS = Memoria física usada
```

### 3. Gestión de Hilos

Cada petición HTTP usa un hilo del pool:

```
Cliente 1 → HTTP GET /api/boton1 → Thread 1
Cliente 2 → HTTP GET /api/boton2 → Thread 2
Cliente 3 → HTTP GET /api/stats  → Thread 3
```

Ver hilos del proceso:
```bash
# Linux
ps -eLf | grep java

# Número de hilos
ps -o nlwp <PID>
```

---

## 🔄 Flujo Completo de una Petición

1. **Usuario presiona botón en navegador**
   - JavaScript ejecuta: `fetch('http://servidor:8080/api/boton1')`

2. **Petición viaja por red**
   - TCP/IP, routers, hasta llegar al servidor

3. **SO recibe paquete en puerto 8080**
   - Kernel de Linux entrega al proceso Java

4. **Tomcat (dentro de Spring Boot) acepta conexión**
   - Asigna un Thread del pool

5. **Spring Boot enruta la petición**
   - `/api/boton1` → `ApiController.handleBoton1()`

6. **Método Java se ejecuta**
   - Incrementa contador
   - Crea `MessageResponse`
   - Obtiene info del SO

7. **Spring convierte objeto a JSON**
   - Jackson serializa el objeto

8. **Respuesta HTTP se envía**
   - Headers + Body JSON

9. **JavaScript recibe y procesa**
   - Actualiza el DOM del HTML

---

## 📊 Relación con el Sílabo

### Bloque 2.1: Gestión de Procesos
- ✅ Aplicación como proceso del SO
- ✅ Múltiples hilos manejando peticiones
- ✅ Planificación de hilos por el SO

### Bloque 2.2: Gestión de Memoria
- ✅ Runtime.getRuntime() accede a info de memoria
- ✅ Heap vs Stack en la JVM
- ✅ Asignación dinámica de objetos

### Bloque 3: SO Libres (Linux)
- ✅ Despliegue en Ubuntu Server (AWS EC2)
- ✅ Comandos: ps, free, top, netstat
- ✅ Variables de entorno (HOSTNAME)
- ✅ Gestión de servicios (nohup, systemd)

---

## 🎯 Preguntas de Comprensión

1. ¿Qué pasa si dos usuarios presionan el botón al mismo tiempo?
2. ¿Por qué los contadores se resetean al reiniciar?
3. ¿Cuánta memoria RAM puede usar esta aplicación como máximo?
4. ¿Cuántos hilos crea Spring Boot por defecto?
5. ¿Qué comando usarías para ver el PID del proceso Java?

---

**¡Éxito con tu proyecto!** 🚀

Universidad Católica de Cuenca  
Sistemas Operativos - 2025
