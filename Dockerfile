FROM eclipse-temurin:17-jdk-jammy

# Instalar entorno gráfico ligero, VNC y noVNC para ver la app Swing en el navegador
RUN apt-get update && apt-get install -y \
    xvfb x11vnc fluxbox novnc websockify \
    && rm -rf /var/lib/apt/lists/*

# Redireccionar la raíz / directamente a vnc.html con autoconexión
RUN printf '<meta http-equiv="refresh" content="0; url=vnc.html?autoconnect=true&resize=scale">' > /usr/share/novnc/index.html

WORKDIR /app
COPY . /app

# Compilar el proyecto incluyendo librerías .jar
RUN mkdir -p out && \
    find src -name "*.java" > sources.txt && \
    javac -cp ".:lib/*" -d out @sources.txt && \
    cp -r src/imgs out/ 2>/dev/null || true

EXPOSE 8881

# Arrancar pantalla virtual, servidor VNC, cliente web noVNC en puerto 8881 y la app Java
CMD ["sh", "-c", "Xvfb :99 -screen 0 1280x800x24 & sleep 2 && fluxbox -display :99 & sleep 1 && x11vnc -display :99 -nopw -forever -shared & websockify --web=/usr/share/novnc/ 8881 localhost:5900 & DISPLAY=:99 java -cp 'out:lib/*' biggym.BigGym"]
