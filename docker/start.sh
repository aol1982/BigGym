#!/bin/sh
# Pantalla virtual + VNC interno + página web (puerto 8881) + app BigGym.
# El acceso lo protege el login propio de BigGym.
set -e

Xvfb :99 -screen 0 "$SCREEN_RESOLUTION" -nolisten tcp &
sleep 2
fluxbox >/dev/null 2>&1 &

x11vnc -display :99 -nopw -localhost -rfbport 5900 -forever -shared -quiet \
       -gone /usr/local/bin/al-desconectar.sh &

websockify --web=/usr/share/novnc/ 8881 localhost:5900 &

# Si la app se cierra (o se reinicia al quedar sin usuarios), vuelve a abrirse en el login.
while true; do
  java -cp "/app/out:/app/lib/*:/app/lib/jasperreports/*" biggym.BigGym || true
  sleep 1
done
