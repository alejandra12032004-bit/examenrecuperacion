#!/bin/bash

# Script de despliegue para AWS EC2
# Universidad Católica de Cuenca - Sistemas Operativos

echo "=================================================="
echo "🚀 AWS Demo App - Script de Despliegue"
echo "=================================================="
echo ""

# Colores para output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

# Función para mostrar mensajes
function print_message() {
    echo -e "${GREEN}✅ $1${NC}"
}

function print_error() {
    echo -e "${RED}❌ $1${NC}"
}

function print_warning() {
    echo -e "${YELLOW}⚠️  $1${NC}"
}

# Verificar Java
print_message "Verificando Java..."
if ! command -v java &> /dev/null; then
    print_error "Java no está instalado. Instalando..."
    sudo apt update
    sudo apt install openjdk-17-jre-headless -y
fi

java -version
echo ""

# Verificar si el archivo JAR existe
JAR_FILE="awsdemo-1.0.0.jar"
if [ ! -f "$JAR_FILE" ]; then
    print_error "Archivo $JAR_FILE no encontrado en el directorio actual"
    print_warning "Por favor, transfiere el archivo JAR a este directorio"
    exit 1
fi

print_message "Archivo JAR encontrado: $JAR_FILE"
echo ""

# Verificar si ya hay una instancia ejecutándose
print_message "Verificando procesos existentes..."
EXISTING_PID=$(pgrep -f "java.*awsdemo")

if [ ! -z "$EXISTING_PID" ]; then
    print_warning "Hay una instancia ejecutándose (PID: $EXISTING_PID)"
    read -p "¿Deseas detenerla? (s/n): " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Ss]$ ]]; then
        print_message "Deteniendo proceso anterior..."
        kill -9 $EXISTING_PID
        sleep 2
    else
        print_error "No se puede iniciar una nueva instancia mientras otra está ejecutándose"
        exit 1
    fi
fi

echo ""
print_message "Iniciando aplicación..."
print_message "Logs se guardarán en app.log"
echo ""

# Ejecutar la aplicación en segundo plano
nohup java -jar $JAR_FILE > app.log 2>&1 &
NEW_PID=$!

# Esperar un momento para verificar que inició correctamente
sleep 3

if ps -p $NEW_PID > /dev/null; then
    print_message "Aplicación iniciada correctamente!"
    print_message "PID: $NEW_PID"
    echo ""
    print_message "La aplicación está disponible en:"
    
    # Obtener IP pública de EC2
    PUBLIC_IP=$(curl -s http://169.254.169.254/latest/meta-data/public-ipv4 2>/dev/null)
    
    if [ ! -z "$PUBLIC_IP" ]; then
        echo "  🌐 http://$PUBLIC_IP:8080"
    else
        echo "  🌐 http://localhost:8080"
    fi
    
    echo ""
    print_message "Para ver los logs en tiempo real:"
    echo "  tail -f app.log"
    echo ""
    print_message "Para detener la aplicación:"
    echo "  kill -9 $NEW_PID"
    echo ""
    
    # Mostrar primeras líneas del log
    print_warning "Primeras líneas del log:"
    sleep 2
    head -n 20 app.log
    
else
    print_error "Error al iniciar la aplicación"
    print_error "Revisa el archivo app.log para más detalles"
    exit 1
fi

echo ""
echo "=================================================="
print_message "Despliegue completado exitosamente!"
echo "=================================================="
