# 🚀 Guía Completa - Proyecto Spring Boot para IntelliJ IDEA

## Universidad Católica de Cuenca - Sistemas Operativos
### Ejercicio: Despliegue de Aplicación en AWS EC2

---

## 📦 Contenido del Proyecto

Este es un proyecto Spring Boot completamente funcional listo para abrir en IntelliJ IDEA y desplegar en AWS EC2.

```
aws-demo-app/
├── pom.xml                          # Configuración Maven
├── README.md                        # Documentación del proyecto
├── INSTRUCCIONES_INTELLIJ.md        # Esta guía
├── Dockerfile                       # Para ejercicio con Docker
├── .gitignore                       # Archivos a ignorar en Git
├── deploy.sh                        # Script de despliegue en EC2
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── awsdemo/
        │               ├── AwsDemoApplication.java      # Clase principal
        │               ├── ApiController.java           # Controlador REST
        │               └── MessageResponse.java         # Modelo de respuesta
        └── resources/
            ├── application.properties    # Configuración
            ├── banner.txt               # Banner personalizado
            └── static/
                └── index.html           # Interfaz web
```

---

## 🔧 Requisitos Previos

### Software Necesario:

1. **Java JDK 17 o superior**
   - Descarga: https://adoptium.net/
   - Verifica: `java -version`

2. **IntelliJ IDEA**
   - Community Edition (gratuito): https://www.jetbrains.com/idea/download/
   - O Ultimate Edition (estudiantes obtienen licencia gratuita)

3. **Maven** (incluido en IntelliJ)
   - O instalación independiente: https://maven.apache.org/

---

## 📂 Paso 1: Abrir el Proyecto en IntelliJ IDEA

### Opción A: Abrir Proyecto Existente

1. **Abre IntelliJ IDEA**

2. **Click en "Open"** en la pantalla de bienvenida
   - O si ya tienes IntelliJ abierto: `File` → `Open`

3. **Navega a la carpeta del proyecto**
   - Selecciona la carpeta `aws-demo-app`
   - **IMPORTANTE**: Selecciona la carpeta completa, no un archivo individual

4. **Click en "OK"**

5. **Espera a que IntelliJ importe el proyecto**
   - IntelliJ detectará automáticamente que es un proyecto Maven
   - Verás una notificación en la esquina inferior derecha
   - Click en "Load Maven Project" o "Import Changes"

6. **Espera a que descargue las dependencias**
   - Esto puede tomar 2-5 minutos la primera vez
   - Verás el progreso en la barra inferior
   - Mensaje: "Downloading dependencies..."

### Opción B: Importar Proyecto Maven

1. `File` → `New` → `Project from Existing Sources`

2. Selecciona la carpeta `aws-demo-app`

3. Selecciona **"Import project from external model"**

4. Selecciona **"Maven"**

5. Click **"Next"** → **"Next"** → **"Finish"**

---

## 🔍 Paso 2: Verificar la Estructura del Proyecto

Deberías ver en el panel izquierdo:

```
📁 aws-demo-app
  📁 .idea (configuración de IntelliJ)
  📁 src
    📁 main
      📁 java
        📁 com.example.awsdemo
          📄 AwsDemoApplication.java
          📄 ApiController.java
          📄 MessageResponse.java
      📁 resources
        📁 static
          📄 index.html
        📄 application.properties
        📄 banner.txt
  📄 pom.xml
  📄 README.md
```

---

## ⚙️ Paso 3: Configurar el JDK en IntelliJ

1. **Ir a configuración del proyecto**
   - `File` → `Project Structure` (o `Ctrl+Alt+Shift+S`)

2. **En "Project"**
   - SDK: Selecciona Java 17 (o superior)
   - Si no aparece, click en "Add SDK" → "Download JDK"
   - Selecciona proveedor: Eclipse Temurin o Amazon Corretto
   - Version: 17
   - Click "Download"

3. **Language Level**: Selecciona "17 - Sealed types, always-strict..."

4. **Click "Apply" → "OK"**

---

## ▶️ Paso 4: Ejecutar la Aplicación en IntelliJ

### Método 1: Usando la Clase Principal

1. **Abre el archivo** `AwsDemoApplication.java`

2. **Verás un icono de "play" verde** al lado del número de línea de la clase principal

3. **Click derecho en el icono verde** (o en cualquier parte de la clase)

4. **Selecciona** `Run 'AwsDemoApplication'`

5. **Espera a que inicie**
   - Verás logs en la consola inferior
   - Mensaje final: "✅ Aplicación iniciada correctamente"

### Método 2: Usando Maven

1. **Abre el panel Maven**
   - Click en "Maven" en el panel derecho
   - O `View` → `Tool Windows` → `Maven`

2. **Expande**: `aws-demo-app` → `Lifecycle`

3. **Double-click en**: `spring-boot:run`

### Método 3: Desde la Terminal de IntelliJ

1. **Abre la terminal integrada**
   - `View` → `Tool Windows` → `Terminal`
   - O `Alt+F12`

2. **Ejecuta**:
   ```bash
   ./mvnw spring-boot:run
   ```

   En Windows:
   ```cmd
   mvnw.cmd spring-boot:run
   ```

---

## 🌐 Paso 5: Probar la Aplicación

1. **La aplicación se iniciará en el puerto 8080**

2. **Abre tu navegador** y ve a:
   ```
   http://localhost:8080
   ```

3. **Deberías ver**:
   - Página principal con diseño moderno
   - Dos botones: "Información del Sistema" y "Estado del Servidor"
   - Panel de estadísticas

4. **Prueba los botones**:
   - Click en "Información del Sistema" → Verás información del servidor
   - Click en "Estado del Servidor" → Verás uso de memoria
   - Las estadísticas se actualizan automáticamente

---

## 📦 Paso 6: Empaquetar como JAR

### Opción A: Usando Maven en IntelliJ

1. **Panel Maven** (derecha) → `Lifecycle`

2. **Click derecho en "clean"** → `Run Maven Build`

3. **Click derecho en "package"** → `Run Maven Build`

4. **Espera a que compile**
   - Verás: "BUILD SUCCESS"
   - El JAR estará en: `target/awsdemo-1.0.0.jar`

### Opción B: Usando Terminal

```bash
# Limpiar y compilar
./mvnw clean package

# O sin tests
./mvnw clean package -DskipTests
```

### Opción C: Usando Terminal en Windows

```cmd
mvnw.cmd clean package
```

---

## 📤 Paso 7: Verificar el JAR Generado

1. **Navega a la carpeta `target`**:
   ```bash
   cd target
   ls -lh awsdemo-1.0.0.jar
   ```

2. **Deberías ver**:
   ```
   -rw-r--r-- 1 user user 45M Feb 04 10:30 awsdemo-1.0.0.jar
   ```

3. **Probar el JAR localmente**:
   ```bash
   java -jar target/awsdemo-1.0.0.jar
   ```

4. **Verifica en el navegador**: http://localhost:8080

---

## 🐳 Paso 8: Crear Dockerfile (Para Ejercicio con Docker)

Ya incluido en el proyecto. Contenido:

```dockerfile
# Etapa 1: Construcción
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn dependency:go-offline
COPY src ./src
RUN mvn clean package -DskipTests

# Etapa 2: Imagen final
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENV JAVA_OPTS="-Xmx512m -Xms256m"
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
```

---

## 🚀 Paso 9: Preparar para AWS EC2

### A. Transferir el JAR

```bash
# Desde tu PC local a EC2
scp -i "tu-clave.pem" target/awsdemo-1.0.0.jar ubuntu@TU-IP-PUBLICA:~/
```

### B. Ejecutar en EC2

```bash
# Conectar por SSH
ssh -i "tu-clave.pem" ubuntu@TU-IP-PUBLICA

# Instalar Java si no está
sudo apt update
sudo apt install openjdk-17-jre-headless -y

# Ejecutar
java -jar awsdemo-1.0.0.jar

# O en segundo plano
nohup java -jar awsdemo-1.0.0.jar > app.log 2>&1 &
```

---

## 🔧 Solución de Problemas en IntelliJ

### Problema 1: "Cannot resolve symbol 'springframework'"

**Solución**:
1. Click derecho en el proyecto → `Maven` → `Reload Project`
2. O en el panel Maven → Click en el icono de "Refresh" (🔄)

### Problema 2: "Project SDK is not defined"

**Solución**:
1. `File` → `Project Structure` → `Project`
2. Selecciona SDK: Java 17
3. Si no está disponible, click "Add SDK" → "Download JDK"

### Problema 3: "Port 8080 is already in use"

**Solución**:
1. Detén la aplicación actual (botón rojo Stop en IntelliJ)
2. O cambia el puerto en `application.properties`:
   ```properties
   server.port=8081
   ```

### Problema 4: Maven no descarga dependencias

**Solución**:
1. Verifica conexión a Internet
2. `File` → `Settings` → `Build, Execution, Deployment` → `Maven`
3. Click en "Update" en el campo "Local repository"
4. Panel Maven → Click derecho → `Reimport`

### Problema 5: "Class not found: AwsDemoApplication"

**Solución**:
1. `File` → `Invalidate Caches / Restart`
2. Selecciona "Invalidate and Restart"

---

## 📝 Comandos Útiles

### Maven Wrapper (incluido en el proyecto)

```bash
# Ver versión de Maven
./mvnw -version

# Limpiar proyecto
./mvnw clean

# Compilar
./mvnw compile

# Ejecutar tests
./mvnw test

# Empaquetar JAR
./mvnw package

# Ejecutar aplicación
./mvnw spring-boot:run

# Todo en uno (limpiar, compilar, empaquetar)
./mvnw clean package

# Sin ejecutar tests
./mvnw clean package -DskipTests
```

### Verificaciones

```bash
# Ver estructura del JAR
jar tf target/awsdemo-1.0.0.jar | head -20

# Ver manifest
unzip -p target/awsdemo-1.0.0.jar META-INF/MANIFEST.MF

# Ver tamaño
ls -lh target/awsdemo-1.0.0.jar
```

---

## 🎯 Endpoints de la API

Una vez ejecutándose, puedes probar:

### Interfaz Web
- http://localhost:8080 - Página principal

### API REST
- http://localhost:8080/api/boton1 - Información del sistema
- http://localhost:8080/api/boton2 - Estado del servidor
- http://localhost:8080/api/stats - Estadísticas
- http://localhost:8080/api/health - Health check

### Con curl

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

---

## 📊 Estructura del Código

### AwsDemoApplication.java
Clase principal con el método `main()` que inicia Spring Boot.

### ApiController.java
Controlador REST con los endpoints:
- `GET /api/boton1` - Retorna información del sistema
- `GET /api/boton2` - Retorna estado de memoria
- `GET /api/stats` - Retorna estadísticas de uso
- `GET /api/health` - Health check

### MessageResponse.java
Clase modelo (POJO) que estructura las respuestas JSON.

### index.html
Interfaz web con JavaScript vanilla para consumir la API.

---

## 🎓 Para el Examen

### Capturas Requeridas:

1. **IntelliJ con pom.xml abierto** - Muestra estructura del proyecto
2. **Terminal mostrando `mvn package`** - Proceso de compilación
3. **Carpeta target con el JAR** - Archivo generado
4. **Aplicación ejecutándose localmente** - Logs en consola
5. **Navegador en localhost:8080** - Aplicación funcionando

### Archivos a Entregar:

- ✅ Código fuente completo (carpeta del proyecto)
- ✅ Archivo JAR generado (`awsdemo-1.0.0.jar`)
- ✅ Capturas de pantalla según especificaciones
- ✅ Documento con comandos utilizados

---

## 💡 Tips Importantes

1. **No modifiques el pom.xml** a menos que sepas lo que haces
2. **Guarda cambios frecuentemente** en IntelliJ (`Ctrl+S`)
3. **Si algo no compila**, verifica errores en el panel inferior
4. **Maven descarga dependencias una sola vez**, luego usa caché
5. **El JAR incluye todas las dependencias** (fat JAR)
6. **No necesitas Tomcat instalado** - Spring Boot lo incluye

---

## 🆘 Ayuda Adicional

### Documentación Oficial
- Spring Boot: https://spring.io/projects/spring-boot
- Maven: https://maven.apache.org/guides/
- IntelliJ IDEA: https://www.jetbrains.com/idea/documentation/

### Atajos de IntelliJ Útiles
- `Ctrl+Alt+Shift+S` - Project Structure
- `Shift+Shift` - Buscar cualquier cosa
- `Ctrl+Space` - Autocompletado
- `Alt+Enter` - Sugerencias de corrección
- `Ctrl+Alt+L` - Formatear código
- `Ctrl+/` - Comentar/Descomentar línea

---

## ✅ Checklist Pre-Entrega

- [ ] El proyecto abre correctamente en IntelliJ
- [ ] No hay errores de compilación
- [ ] La aplicación ejecuta en localhost:8080
- [ ] Ambos botones funcionan correctamente
- [ ] El JAR se genera en la carpeta target
- [ ] El JAR funciona al ejecutarlo con `java -jar`
- [ ] Tomaste todas las capturas requeridas
- [ ] Documentaste los comandos usados

---

**¡Éxito en tu ejercicio!** 🚀

Universidad Católica de Cuenca  
Sistemas Operativos - 2025
