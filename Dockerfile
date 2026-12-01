# ---------- Etapa 1: compilación ----------
FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /src
COPY src ./src
COPY lib ./lib
RUN find src -name "*.java" > sources.txt \
 && javac --release 17 -encoding UTF-8 -cp "lib/*" -d out @sources.txt \
 && cp -r src/imgs out/

# ---------- Etapa 2: ejecución (Swing visible por navegador vía noVNC) ----------
FROM eclipse-temurin:17-jre-jammy
ENV DEBIAN_FRONTEND=noninteractive \
    DISPLAY=:99 \
    SCREEN_RESOLUTION=1500x900x24 \
    TZ=America/Tegucigalpa
RUN apt-get update && apt-get install -y --no-install-recommends \
      xvfb x11vnc fluxbox novnc websockify fontconfig fonts-dejavu-core tzdata procps \
 && rm -rf /var/lib/apt/lists/*

WORKDIR /app
COPY --from=build /src/out ./out
COPY lib ./lib
COPY docker/start.sh docker/al-desconectar.sh /usr/local/bin/
COPY docker/fluxbox/ /root/.fluxbox/
COPY docker/index.html /usr/share/novnc/index.html
RUN chmod +x /usr/local/bin/start.sh /usr/local/bin/al-desconectar.sh

EXPOSE 8881
CMD ["/usr/local/bin/start.sh"]
