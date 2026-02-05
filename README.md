# 🚀 AWS Demo Application - Spring Boot

Aplicación REST API desarrollada con Spring Boot para demostración de despliegue en AWS EC2.

## 📋 Descripción

Esta aplicación web interactiva demuestra:
- API REST con Spring Boot
- Gestión de procesos y memoria en sistemas operativos
- Despliegue en Amazon EC2
- Interfaz web con dos botones interactivos
- Monitoreo de recursos del sistema

## 🛠️ Requisitos Previos

- Java JDK 17 o superior
- Maven 3.6+
- (Opcional) Git para clonar el repositorio

## 🏗️ Estructura del Proyecto

```
aws-demo-app/
├── pom.xml
├── README.md
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── awsdemo/
        │               ├── AwsDemoApplication.java
        │               ├── ApiController.java
        │               └── MessageResponse.java
        └── resources/
            ├── application.properties
            ├── banner.txt
            └── static/
                └── index.html
```

## 🚀 Ejecución Local

### Opción 1: Usando Maven (Desarrollo)

```bash
# Navegar al directorio del proyecto
cd aws-demo-app

# Ejecutar la aplicación
./mvnw spring-boot:run

# En Windows usar:
mvnw.cmd spring-boot:run
```

### Opción 2: Empaquetar y ejecutar JAR (Producción)

```bash
# Compilar y empaquetar
./mvnw clean package

# Ejecutar el JAR generado
java -jar target/awsdemo-1.0.0.jar
```

La aplicación estará disponible en: **http://localhost:8080**

## 🌐 Endpoints de la API

### Interfaz Web
- `GET /` - Página principal con interfaz interactiva

### API REST
- `GET /api/boton1` - Información del sistema
- `GET /api/boton2` - Estado del servidor y memoria
- `GET /api/stats` - Estadísticas de interacción
- `GET /api/health` - Health check de la API
- `POST /api/reset` - Resetear contadores

### Ejemplos de uso con curl:

```bash
# Información del sistema
curl http://localhost:8080/api/boton1

# Estado del servidor
curl http://localhost:8080/api/boton2

# Estadísticas
curl http://localhost:8080/api/stats

# Health check
curl http://localhost:8080/api/health
```

## 📦 Despliegue en AWS EC2

### Paso 1: Preparar el JAR

```bash
./mvnw clean package
```

Esto generará: `target/awsdemo-1.0.0.jar`

### Paso 2: Transferir a EC2

```bash
scp -i "tu-clave.pem" target/awsdemo-1.0.0.jar ubuntu@tu-ip-publica:~/
```

### Paso 3: Conectar por SSH

```bash
ssh -i "tu-clave.pem" ubuntu@tu-ip-publica
```

### Paso 4: Instalar Java en EC2

```bash
sudo apt update
sudo apt install openjdk-17-jre-headless -y
java -version
```

### Paso 5: Ejecutar la aplicación

```bash
# Ejecución simple
java -jar awsdemo-1.0.0.jar

# Ejecución en segundo plano (recomendado)
nohup java -jar awsdemo-1.0.0.jar > app.log 2>&1 &

# Ver logs en tiempo real
tail -f app.log
```

### Paso 6: Verificar

Abre tu navegador y accede a:
- **http://tu-ip-publica-ec2:8080**

## 🔒 Configuración de Security Groups en AWS

Asegúrate de configurar las siguientes reglas en tu Security Group:

| Tipo | Protocolo | Puerto | Origen |
|------|-----------|--------|--------|
| SSH | TCP | 22 | Mi IP |
| HTTP | TCP | 80 | 0.0.0.0/0 |
| Custom TCP | TCP | 8080 | 0.0.0.0/0 |

## 🧪 Pruebas

### Probar localmente:

1. Abre http://localhost:8080
2. Presiona el botón "Información del Sistema"
3. Presiona el botón "Estado del Servidor"
4. Observa las respuestas y estadísticas

### Probar en EC2:

1. Abre http://tu-ip-publica:8080
2. Verifica que los botones funcionen
3. Confirma que muestra información del servidor EC2

## 🎓 Conceptos de Sistemas Operativos Demostrados

Esta aplicación ilustra:

1. **Gestión de Procesos**: 
   - La aplicación Spring Boot se ejecuta como un proceso Java
   - Múltiples hilos manejan peticiones HTTP concurrentemente

2. **Gestión de Memoria**:
   - Runtime.getRuntime() accede a información de memoria JVM
   - Muestra memoria total, libre, usada y máxima

3. **Sistema Operativo**:
   - Detecta y muestra el SO donde se ejecuta
   - Identifica el hostname del servidor

4. **Arquitectura Cliente-Servidor**:
   - Frontend (HTML/JS) se comunica con Backend (Spring Boot)
   - API REST como capa de comunicación

## 📊 Funcionalidades

### Botón 1: Información del Sistema
- Muestra datos del sistema operativo
- Cuenta las veces que se ha presionado
- Timestamp de la interacción

### Botón 2: Estado del Servidor
- Información de memoria JVM
- Recursos disponibles
- Contador de interacciones

### Panel de Estadísticas
- Total de clics en cada botón
- Total de interacciones generales
- Actualización en tiempo real

## 🐛 Solución de Problemas

### Error: Puerto 8080 en uso
```bash
# Encuentra el proceso usando el puerto
lsof -i :8080

# Termina el proceso
kill -9 <PID>
```

### Error: No se puede conectar desde el navegador
- Verifica que el Security Group de EC2 permita el puerto 8080
- Confirma que la aplicación está ejecutándose: `ps aux | grep java`
- Revisa los logs: `tail -f app.log`

### Error: Permisos denegados en EC2
```bash
# Otorga permisos de ejecución a la clave
chmod 400 tu-clave.pem
```

## 📝 Notas Adicionales

- La aplicación guarda contadores en memoria (se resetean al reiniciar)
- Para producción, considera usar un gestor de procesos como `systemd`
- Logs se pueden redirigir a archivos para análisis posterior

## 👨‍🎓 Para Estudiantes

Este proyecto es parte del ejercicio práctico de la asignatura **Sistemas Operativos** de la Universidad Católica de Cuenca.

### Objetivos de Aprendizaje:
- Comprender el ciclo de desarrollo y despliegue
- Aplicar conceptos de gestión de procesos y memoria
- Experimentar con servicios en la nube (AWS EC2)
- Implementar y consumir APIs REST

## 📚 Referencias

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [AWS EC2 User Guide](https://docs.aws.amazon.com/ec2/)
- [Maven Documentation](https://maven.apache.org/guides/)

## 📄 Licencia

Este proyecto es de uso educativo para la Universidad Católica de Cuenca.

---

**Desarrollado para**: Universidad Católica de Cuenca  
**Asignatura**: Sistemas Operativos  
**Carrera**: Ingeniería de Software
