FROM eclipse-temurin:17-jdk-jammy

# Instalar entorno gráfico ligero, VNC y noVNC para ver la app Swing en el navegador
RUN apt-get update && apt-get install -y \
    xvfb x11vnc fluxbox novnc websockify \
    && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY . /app

# Compilar el proyecto incluyendo librerías .jar
RUN mkdir -p out && \
    find src -name "*.java" > sources.txt && \
    javac -cp ".:lib/*" -d out @sources.txt && \
    cp -r src/imgs out/ 2>/dev/null || true

# Arrancar pantalla virtual, servidor VNC, cliente web noVNC en puerto 8080 y la app Java
CMD sh -c "Xvfb :99 -screen 0 1280x800x24 & \
    fluxbox -display :99 & \
    x11vnc -display :99 -nopw -forever -shared & \
    websockify --web=/usr/share/novnc/ 8080 localhost:5900 & \
    java -cp 'out:lib/*' biggym.BigGym"
