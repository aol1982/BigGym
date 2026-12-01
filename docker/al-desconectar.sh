#!/bin/sh
# x11vnc lo ejecuta cuando un usuario cierra la conexión.
# Si ya no queda nadie conectado, reinicia BigGym para que vuelva al login.
(
  sleep 5
  n=$(cat /proc/net/tcp /proc/net/tcp6 2>/dev/null | grep -cE ':170C [0-9A-F:]+ 01 ')
  if [ "$n" -eq 0 ]; then
    pkill -f 'biggym.BigGym'
  fi
) >/dev/null 2>&1 &
