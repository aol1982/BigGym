#!/bin/sh
# Arranca pantalla virtual, VNC protegido con contraseña, noVNC (puerto 8881) y la app BigGym.
set -e

if [ -z "$VNC_PASSWORD" ]; then
  echo "ERROR: define la variable de entorno VNC_PASSWORD (contraseña del visor web)." >&2
  exit 1
fi

Xvfb :99 -screen 0 "$SCREEN_RESOLUTION" -nolisten tcp &
sleep 2
fluxbox >/dev/null 2>&1 &

mkdir -p /root/.vnc
x11vnc -storepasswd "$VNC_PASSWORD" /root/.vnc/passwd >/dev/null 2>&1
x11vnc -display :99 -rfbauth /root/.vnc/passwd -localhost -rfbport 5900 -forever -shared -quiet &

websockify --web=/usr/share/novnc/ 8881 localhost:5900 &

# Si alguien cierra la ventana de la app, se vuelve a abrir sola.
while true; do
  java -cp "/app/out:/app/lib/*" biggym.BigGym || true
  echo "BigGym se cerró; reiniciando en 2 segundos..."
  sleep 2
done
