# 📖 GUÍA RÁPIDA PARA ESTUDIANTES

## Universidad Católica de Cuenca
### Sistemas Operativos - Ejercicio Práctico AWS

---

## 🎯 ¿Qué vas a hacer?

Vas a desplegar una aplicación web real en Amazon Web Services (AWS), específicamente en un servidor virtual EC2. La aplicación tiene una interfaz bonita con dos botones que al presionarlos muestran información del sistema operativo donde está ejecutándose.

---

## 📦 Contenido del Paquete

Recibirás un archivo `aws-demo-app.zip` que contiene:

```
aws-demo-app/
├── README.md              # Documentación completa
├── pom.xml                # Configuración Maven
├── deploy.sh              # Script de despliegue automático
└── src/
    └── main/
        ├── java/          # Código fuente Java
        └── resources/     # Archivos de configuración y HTML
```

---

## ⚡ Inicio Rápido (3 Pasos)

### 1️⃣ Empaquetar la Aplicación (En tu PC)

```bash
# Descomprime el archivo
unzip aws-demo-app.zip
cd aws-demo-app

# Compila y empaqueta (genera el .jar)
./mvnw clean package

# En Windows:
mvnw.cmd clean package
```

Esto crea el archivo: `target/awsdemo-1.0.0.jar`

### 2️⃣ Transferir a AWS EC2

```bash
scp -i "tu-clave.pem" target/awsdemo-1.0.0.jar ubuntu@TU-IP-PUBLICA:~/
scp -i "tu-clave.pem" deploy.sh ubuntu@TU-IP-PUBLICA:~/
```

### 3️⃣ Ejecutar en EC2

```bash
# Conéctate por SSH
ssh -i "tu-clave.pem" ubuntu@TU-IP-PUBLICA

# Ejecuta el script de despliegue
chmod +x deploy.sh
./deploy.sh
```

¡Listo! Abre tu navegador en: `http://TU-IP-PUBLICA:8080`

---

## 🎨 ¿Qué hace la aplicación?

### Interfaz Web
- **Diseño moderno y responsive** con gradientes morados
- **Dos botones principales** con iconos y descripciones
- **Panel de estadísticas** que muestra cuántas veces presionaste cada botón
- **Respuestas dinámicas** que muestran información del servidor

### Botón 1: 🖥️ Información del Sistema
Cuando lo presionas, muestra:
- Un mensaje personalizado
- La fecha y hora exacta
- El nombre del servidor (hostname)
- El sistema operativo (Ubuntu, Linux, etc.)

### Botón 2: 💾 Estado del Servidor
Cuando lo presionas, muestra:
- Información de la memoria JVM
- Memoria total, usada y disponible
- Recursos del sistema
- Contador de veces presionado

---

## 🔍 Verificación del Funcionamiento

### Pruebas que debes hacer:

1. **Acceso por IP Pública**:
   - Abre: `http://TU-IP-PUBLICA:8080`
   - ✅ Debe cargar la página web

2. **Probar Botón 1**:
   - Presiona "Información del Sistema"
   - ✅ Debe mostrar datos del servidor EC2

3. **Probar Botón 2**:
   - Presiona "Estado del Servidor"
   - ✅ Debe mostrar uso de memoria

4. **Verificar Estadísticas**:
   - ✅ Los contadores deben aumentar

5. **API REST Directa** (Opcional):
   ```bash
   curl http://TU-IP-PUBLICA:8080/api/boton1
   curl http://TU-IP-PUBLICA:8080/api/stats
   ```

---

## 📸 Capturas de Pantalla Requeridas

Para el examen, debes tomar capturas de:

1. ✅ Instancia EC2 en estado "running"
2. ✅ Security Groups configurados (puertos 22, 80, 8080)
3. ✅ Terminal mostrando `mvn package` exitoso
4. ✅ Transferencia del JAR con `scp`
5. ✅ Aplicación ejecutándose en EC2 (`java -jar`)
6. ✅ Navegador mostrando la página web con tu IP pública
7. ✅ Respuesta del Botón 1
8. ✅ Respuesta del Botón 2
9. ✅ Panel de estadísticas con números

---

## 🐛 Problemas Comunes y Soluciones

### ❌ Error: "No se puede conectar"
**Causa**: Security Group mal configurado  
**Solución**: Verifica que el puerto 8080 esté abierto en AWS

### ❌ Error: "Java no encontrado"
**Causa**: Java no instalado en EC2  
**Solución**:
```bash
sudo apt update
sudo apt install openjdk-17-jre-headless -y
```

### ❌ Error: "Puerto 8080 en uso"
**Causa**: Ya hay una instancia ejecutándose  
**Solución**:
```bash
# Encuentra el proceso
ps aux | grep java
# Termínalo
kill -9 <PID>
```

### ❌ Error: "Permission denied" al usar clave .pem
**Solución**:
```bash
chmod 400 tu-clave.pem
```

---

## 🎓 Conceptos de SO que Aprendes

### 1. Gestión de Procesos
- La aplicación Java es un **proceso** en Linux
- Spring Boot crea múltiples **hilos** para manejar peticiones
- Puedes ver el proceso con: `ps aux | grep java`

### 2. Gestión de Memoria
- La JVM asigna memoria del sistema operativo
- Puedes ver el uso con: `free -h`
- La aplicación muestra memoria JVM disponible

### 3. Sistema Operativo
- Ejecutas comandos Linux (apt, ssh, scp)
- Entiendes permisos de archivos (chmod)
- Trabajas con procesos en background (nohup)

### 4. Redes
- Comprendes puertos (8080, 22, 80)
- Configuras firewalls (Security Groups)
- Entiendes IPs públicas vs privadas

---

## 📋 Comandos Útiles

### Ver logs de la aplicación:
```bash
tail -f app.log
```

### Detener la aplicación:
```bash
# Encuentra el PID
ps aux | grep java
# Detén el proceso
kill -9 <PID>
```

### Verificar que el puerto está abierto:
```bash
netstat -tulpn | grep 8080
```

### Ver uso de memoria del sistema:
```bash
free -h
```

### Ver procesos Java:
```bash
jps -l
```

---

## 🏆 Criterios de Evaluación

| Criterio | Puntos |
|----------|--------|
| Instancia EC2 configurada correctamente | 2.0 |
| Security Groups con puertos correctos | 2.0 |
| Aplicación empaquetada y transferida | 2.5 |
| Aplicación accesible desde navegador | 2.0 |
| Documentación y capturas | 1.5 |
| **TOTAL** | **10.0** |

---

## 💡 Tips para Sacar 10/10

1. **Lee el README completo** antes de empezar
2. **Documenta cada paso** con capturas de pantalla
3. **Prueba localmente primero** con `./mvnw spring-boot:run`
4. **Verifica los Security Groups** antes de quejarte de que no funciona
5. **Usa el script deploy.sh** para facilitar el despliegue
6. **Guarda todos los comandos** que usaste en un archivo .txt

---

## 📞 Ayuda Adicional

Si tienes problemas:

1. **Revisa los logs**: `tail -f app.log`
2. **Verifica Java**: `java -version`
3. **Prueba la API directamente**: `curl http://localhost:8080/api/health`
4. **Consulta el README completo**: Tiene más ejemplos y soluciones

---

## ✅ Checklist Final

Antes de entregar, verifica:

- [ ] La aplicación se ve correctamente en el navegador
- [ ] Ambos botones funcionan
- [ ] Las estadísticas se actualizan
- [ ] Tienes capturas de pantalla de todo
- [ ] Documentaste los comandos usados
- [ ] La IP pública es visible en las capturas
- [ ] Apagaste la instancia EC2 al terminar (para no gastar créditos)

---

**¡Éxito en tu examen! 🚀**

*Universidad Católica de Cuenca*  
*Sistemas Operativos - 2025*
