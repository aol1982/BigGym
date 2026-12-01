# ---------- Etapa 1: compilación ----------
FROM eclipse-temurin:17-jdk-jammy AS build
WORKDIR /src
COPY src ./src
COPY lib ./lib

# Fuente Selawik (Microsoft, SIL OFL 1.1) con nombre interno "Segoe UI":
# misma métrica que la fuente que usa la app en Windows, para que no se corten los textos.
RUN apt-get update && apt-get install -y --no-install-recommends python3-fonttools unzip \
 && rm -rf /var/lib/apt/lists/*
ADD https://github.com/microsoft/Selawik/releases/download/1.01/Selawik_Release.zip /tmp/selawik.zip
COPY docker/fonts/renombrar-fuentes.py /tmp/
RUN mkdir -p /tmp/selawik && unzip -q /tmp/selawik.zip -d /tmp/selawik \
 && python3 /tmp/renombrar-fuentes.py /tmp/selawik /fonts

RUN find src -name "*.java" > sources.txt \
 && javac --release 17 -encoding UTF-8 -cp "lib/*:lib/jasperreports/*" -d out @sources.txt \
 && cp -r src/imgs src/reportes out/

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
COPY --from=build /fonts /usr/share/fonts/truetype/segoe-compat/
RUN fc-cache -f
COPY docker/start.sh docker/al-desconectar.sh /usr/local/bin/
COPY docker/fluxbox/ /root/.fluxbox/
COPY docker/index.html /usr/share/novnc/index.html
# Carpeta donde la app deja los PDF de reportes para que el navegador los descargue.
# El index.html vacío evita que se pueda listar su contenido.
ENV BIGGYM_DESCARGAS_DIR=/usr/share/novnc/descargas
RUN mkdir -p /usr/share/novnc/descargas && : > /usr/share/novnc/descargas/index.html
RUN chmod +x /usr/local/bin/start.sh /usr/local/bin/al-desconectar.sh

EXPOSE 8881
CMD ["/usr/local/bin/start.sh"]
