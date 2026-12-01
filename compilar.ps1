# Compila BigGym (incluidos los reportes JasperReports) y opcionalmente lo ejecuta.
#   .\compilar.ps1            -> compila
#   .\compilar.ps1 -Ejecutar  -> compila y abre la aplicación
param([switch]$Ejecutar)

# 'Continue': javac escribe avisos en stderr que no son errores; se valida con $LASTEXITCODE
$ErrorActionPreference = 'Continue'
Set-Location $PSScriptRoot

# Buscar un JDK 17+ (JAVA_HOME, el JDK de NetBeans o javac del PATH)
$candidatos = @()
if ($env:JAVA_HOME) { $candidatos += (Join-Path $env:JAVA_HOME 'bin') }
$candidatos += 'C:\Program Files\Apache NetBeans\jdk\bin'
$bin = $candidatos | Where-Object { Test-Path (Join-Path $_ 'javac.exe') } | Select-Object -First 1
$javac = if ($bin) { Join-Path $bin 'javac.exe' } else { 'javac' }
$java  = if ($bin) { Join-Path $bin 'java.exe' }  else { 'java' }

$cp  = 'lib\*;lib\jasperreports\*'
$out = 'out\production\BigGym'
$tmp = 'out\herramientas'

Write-Host '1) Compilando diseños de reportes (.jrxml -> .jasper)...' -ForegroundColor Yellow
New-Item -ItemType Directory -Force $tmp | Out-Null
& $javac -encoding UTF-8 -cp $cp -d $tmp herramientas\CompilarReportes.java
if ($LASTEXITCODE -ne 0) { throw 'Error compilando la herramienta de reportes' }
& $java -cp "$tmp;$cp" CompilarReportes src\reportes
if ($LASTEXITCODE -ne 0) { throw 'Error compilando los reportes' }

Write-Host '2) Compilando código Java...' -ForegroundColor Yellow
$fuentes = Get-ChildItem -Recurse src -Filter *.java | Resolve-Path -Relative | ForEach-Object { '"' + ($_ -replace '\\', '/') + '"' }
$fuentes | Set-Content -Encoding ascii "$tmp\fuentes.txt"
& $javac --release 17 -encoding UTF-8 -nowarn -cp $cp -d $out "@$tmp\fuentes.txt"
if ($LASTEXITCODE -ne 0) { throw 'Error de compilación' }

Write-Host '3) Copiando recursos (imágenes y reportes)...' -ForegroundColor Yellow
Copy-Item -Recurse -Force src\imgs $out
Copy-Item -Recurse -Force src\reportes $out

Write-Host 'Compilación terminada correctamente.' -ForegroundColor Green

if ($Ejecutar) {
    & $java -cp "$out;$cp" biggym.BigGym
}
