# Quitar errores rojos en el editor (Guía rápida)

Sigue estos pasos rápidos para eliminar las marcas rojas en VS Code (y otros IDEs) tras la migración a Java 21.

1) Instala JDK 21
   - Descárgalo de Adoptium/Temurin o del proveedor que prefieras.
   - Instalación típica en Windows: C:\Program Files\Java\jdk-21

2) Ejecuta el script que preparé (PowerShell, desde la raíz del repo):

```powershell
cd 'C:\Users\simon\Desktop\Backend RAGELINE'
.\scripts\fix-java-setup.ps1
```

El script hace dos cosas: apunta la sesión actual a JDK21 (si existe) y ejecuta `mvnw -DskipTests package` dentro de `demo` para descargar dependencias y compilar.

3) Abre (o recarga) VS Code en la carpeta raíz del repo:
   - Si ves la notificación para instalar extensiones, instala las recomendadas (Java pack, Lombok, Red Hat Java).
   - Comando: "Developer: Reload Window" para recargar la ventana.

4) Limpia el lenguaje Java (VS Code):
   - Paleta de comandos: "Java: Clean the Java language server workspace" → aceptar y esperar reinicio del LS.

5) Si usas IntelliJ o Eclipse:
   - IntelliJ: File → Project Structure → SDKs → añade JDK21. Project SDK = JDK21. Habilita Annotation Processors.
   - Eclipse: Window → Preferences → Java → Installed JREs → añade JDK21. Project → Maven → Update Project.

Notas
- Ya actualicé `demo/pom.xml` para usar Java 21, añadí Lombok y configuré el `maven-compiler-plugin`.
- Si después de estos pasos sigues viendo errores, reinicia VS Code y asegúrate de que la extensión de Lombok esté instalada.

Si quieres, puedo añadir un commit con la configuración de `settings.json` que prefieras para VS Code (p. ej. rutas personalizadas de JDK) o generar instrucciones específicas para IntelliJ.
