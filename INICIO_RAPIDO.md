# 🚀 INICIO RÁPIDO - Proyecto AWS Demo App

## Para Estudiantes - Universidad Católica de Cuenca

---

## ⚡ En 5 Minutos

### 1️⃣ Descomprimir
```bash
unzip aws-demo-app-completo.zip
cd aws-demo-app
```

### 2️⃣ Abrir en IntelliJ
- File → Open
- Selecciona carpeta `aws-demo-app`
- Espera a que cargue (2-5 min)

### 3️⃣ Ejecutar
- Abre `AwsDemoApplication.java`
- Click en ▶️ verde
- Espera mensaje: "✅ Aplicación iniciada"

### 4️⃣ Probar
- Abre navegador: http://localhost:8080
- Presiona los botones ¡Ya funciona!

---

## 📦 Generar JAR para AWS

```bash
# En terminal de IntelliJ
./mvnw clean package

# O en Windows
mvnw.cmd clean package

# El JAR estará en: target/awsdemo-1.0.0.jar
```

---

## 📚 Documentos Incluidos

- **INSTRUCCIONES_INTELLIJ.md** - Guía completa paso a paso
- **CODIGO_JAVA_EXPLICADO.md** - Explicación del código
- **README.md** - Documentación general
- **GUIA_RAPIDA.md** - Referencia rápida

---

## 📁 Estructura del Proyecto

```
aws-demo-app/
├── 📄 pom.xml                    ← Configuración Maven
├── 📄 INSTRUCCIONES_INTELLIJ.md  ← LEE ESTO PRIMERO
├── 📄 CODIGO_JAVA_EXPLICADO.md   ← Entiende el código
└── 📁 src/main/
    ├── 📁 java/com/example/awsdemo/
    │   ├── AwsDemoApplication.java    ← Clase principal
    │   ├── ApiController.java         ← Endpoints REST
    │   └── MessageResponse.java       ← Modelo de datos
    └── 📁 resources/
        ├── application.properties     ← Configuración
        └── 📁 static/
            └── index.html             ← Interfaz web
```

---

## 🎯 Para el Examen Necesitas

### Capturas de Pantalla:
1. ✅ IntelliJ con `pom.xml` abierto
2. ✅ Terminal ejecutando `mvn package`
3. ✅ Carpeta `target/` con el JAR
4. ✅ Aplicación ejecutándose (logs)
5. ✅ Navegador en `localhost:8080`

### Archivos:
1. ✅ Código fuente completo
2. ✅ `awsdemo-1.0.0.jar` generado
3. ✅ Documento con comandos usados

---

## 🆘 Problemas Comunes

### ❌ "Cannot resolve symbol 'springframework'"
**Solución**: Click derecho en proyecto → Maven → Reload Project

### ❌ "Port 8080 already in use"
**Solución**: Detén otras apps en ese puerto o cambia puerto en `application.properties`

### ❌ "Project SDK not defined"
**Solución**: File → Project Structure → Selecciona Java 17

---

## 📞 Ayuda

Lee los archivos de documentación incluidos:
1. `INSTRUCCIONES_INTELLIJ.md` - Paso a paso detallado
2. `CODIGO_JAVA_EXPLICADO.md` - Entiende qué hace cada línea

---

## ✅ Checklist Pre-Entrega

- [ ] Proyecto abre en IntelliJ sin errores
- [ ] Aplicación ejecuta en localhost:8080
- [ ] Ambos botones funcionan
- [ ] JAR generado en carpeta target/
- [ ] Capturas de pantalla tomadas
- [ ] Comandos documentados

---

**¡Éxito en tu examen!** 🎓

Universidad Católica de Cuenca  
Sistemas Operativos - 2025
