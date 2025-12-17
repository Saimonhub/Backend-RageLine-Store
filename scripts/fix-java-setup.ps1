<#
  Script para preparar la sesión PowerShell localmente y compilar el proyecto.
  Uso: Ejecutar desde PowerShell en la raíz del repo: .\scripts\fix-java-setup.ps1
#>
param()

$jdk21 = 'C:\Program Files\Java\jdk-21'
if (-Not (Test-Path $jdk21)) {
    Write-Warning "No se encontró JDK21 en '$jdk21'. Instálalo o edita este script con la ruta correcta."
    Write-Host "Si ya lo tienes pero en otra ruta, asigna la variable `\$jdk21` a la ruta correcta en este script."
} else {
    Write-Host "Asignando JAVA_HOME a: $jdk21"
    $env:JAVA_HOME = $jdk21
    $env:Path = "$($env:JAVA_HOME)\bin;${env:Path}"
}

Write-Host "Versión de Java activa:" -ForegroundColor Cyan
try { java -version } catch { Write-Warning "java no está en PATH o hay un problema con la instalación." }

Write-Host "Ejecutando build Maven (skip tests) para descargar dependencias y compilar..." -ForegroundColor Cyan
cd "${PSScriptRoot}\..\demo"
& .\mvnw -DskipTests package

Write-Host "Terminó. Si el build es SUCCESS, recarga VS Code y usa: 'Java: Clean the Java language server workspace'" -ForegroundColor Green
