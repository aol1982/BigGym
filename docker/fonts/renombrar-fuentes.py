"""Copia las fuentes Selawik cambiando su nombre interno a "Segoe UI".

Selawik (Microsoft, licencia SIL OFL 1.1) tiene las mismas medidas que
Segoe UI; así Java en Linux dibuja los textos con el mismo ancho que en Windows.
Uso: python3 renombrar.py <carpeta_origen> <carpeta_destino>
"""
import glob
import os
import sys

from fontTools.ttLib import TTFont

origen, destino = sys.argv[1], sys.argv[2]
archivos = [f for ext in ("ttf", "otf")
            for f in glob.glob(os.path.join(origen, "**", "*." + ext), recursive=True)]
if not archivos:
    sys.exit("No se encontraron fuentes en " + origen)

os.makedirs(destino, exist_ok=True)
for ruta in archivos:
    fuente = TTFont(ruta)
    for registro in fuente["name"].names:
        if registro.nameID in (1, 3, 4, 6, 16, 18):
            texto = registro.toUnicode()
            reemplazo = "SegoeUI" if registro.nameID == 6 else "Segoe UI"
            registro.string = texto.replace("Selawik", reemplazo)
    fuente.save(os.path.join(destino, os.path.basename(ruta)))
    print("OK", os.path.basename(ruta), "->", fuente["name"].getDebugName(4))
