## Plantilla A3 (.md)

# Actividad 3 — Configuración de un Entorno de Desarrollo Integrado (IDE)

**Alumno:** Renata Martinez Espinoza 
**Grupo:** 1IRD-G1  
**Fecha:** 19/01/26  
**Unidad:** I

## 1. IDE seleccionado
- IDE:Visual Studio Code
- Versión: 1.108.1
- Sistema operativo: Windows

## 2. Justificación
Razón por la que elegi Visual Studio Code
- Criterio 1: Multilenguaje: Soporta Java y Python en el mismo entorno.
- Criterio 2: Ecosistema de extensiones: Marketplace amplio para depuración, linting y productividad.
- Criterio 3: Ligero y portable: Instalación rápida y bajo consumo comparado con IDEs más pesados.
- Criterio 4:  Integración con Git: Panel de control de cambios, staging y commits integrado.
Criterio 5:  Comunidad y documentación: Abundantes guías y ejemplos para resolver problemas.


## 3. Requisitos previos
- Requisito 1: Sistema: Windows 11.
- Requisito 2: Python: Python 3.10+ si usarás notebooks o scripts.
- Requisito 3: Java: JDK 17 (o versión requerida por el curso).
 Requisito 4:  Git: Cliente Git para Windows.
- Permisos: Se necesita permisos para instalar y ejecutar, tanto el IDE como el JDK, siempre y cuando sean compatibles con el sistema operativo Windows 11.

## 4. Instalación (paso a paso)
1.  Descarga e instalación: Instala VS Code desde su sitio oficial, ir a https://code.visualstudio.com
2.  Seleccionar la versión para Windows (User Installer recomendado).
3. Abrir VS Code.
4. Descarga e instala: JDK desde su sitio oficial, ir https://jdk.java.net
5. Descargar el instalador para Windows (x64).
6. Ejecutar el instalador y seguir el asistente.
7. Descarga e instala: GIT desde su sitio oficial, ir: git-scm.com/downloads
8. - Ejecutar el instalador.
    - Opciones recomendadas: Use Git from Git Bash only (para evitar conflictos).



### 4.1 Verificación
- ¿Cómo comprobé que funciona?
Primero se debieron crear aproximadamnete 4 carpetas en nuestro dispositivo, de manera que estas se agregaran a Visual Studio Code, donde se creo nuestro primer README, funcionando como introducción para la creación de este MD.
![Imagen secunadria](./img/imagen_secundaria.png "This is a sample image.")
Esta configuración fue escalando don el pasar de las clases ya que se verifico que estas carpetas realmente fueran utilizables, también se le agregaron algunas condficaiones en dos lenguajes de programación, siendo estos Python y Java.
![Imagen 3](./img/imagen_3.png "This is a sample image.")

## 5. Configuración inicial
Se debe identificar al usuario, para poder tener certeza de quien es el dueño del repositrio próximo a crear, el correo es el encargado de vincular dicha información con GitHub.
git config --global user.name "Ren"
git config --global user.email "renomar2000@gmails.com"
### 5.1 Ajustes básicos
-  Editor por defecto: git config --global core.editor "code --wait"
-  Verificación de configuración: git config --list
-  Ya posteriormente para checar el contenido de tu carpeta a asignar se utilizan los siguientes comandos: 
git init
git status
git add .
-  Y para limpiar la pantalla: clear

### 5.2 Extensiones / plugins

| Extensión/Plugin | Función | Por qué |
|---|---|---|
| Jupyter | Permite abrir, editar y ejecutar notebooks interactivos (.ipynb) directamente en VS Code | Facilita el trabajo con Python en entornos de datos, simulaciones y pruebas rápidas |
| VS Code Icons | Cambia los íconos de archivos y carpetas en el explorador de VS Code | Mejora la visualización y organización del proyecto, haciendo más intuitivo identificar tipos de archivos |
| Python | Proporciona soporte completo para Python: IntelliSense, depuración, linting y ejecución | Esencial para programar en Python, garantiza productividad y detección temprana de errores |
| Error Lens | Resalta errores y advertencias directamente en el editor, sin depender solo de la barra de problemas | Permite detectar y corregir errores más rápido, mejorando la calidad del código |

## 6. Prueba final (mini-ejercicio)
```C:\programacionIRD-G1\programasjavaide> javac HolaMundo.java
C:\programacionIRD-G1\programasjavaide> java HolaMundo
Hola mundo desde Java en VS Code

```

## 7. Conclusiones

- El uso de Markdown (MD) representa una herramienta nueva en tu proceso de aprendizaje, pero su sintaxis sencilla y práctica demuestra que, con un poco de experiencia, se convierte en un recurso accesible para documentar proyectos de manera clara y profesional.
- La configuración inicial de GitHub puede resultar tediosa en un primer acercamiento, especialmente al enlazar repositorios locales con remotos y comprender la lógica de staging y commits. Sin embargo, una vez que se adquiere familiaridad con los comandos básicos, el flujo de trabajo se vuelve más natural y eficiente.
- La creación de documentos en Markdown no es complicada cuando se practica de forma constante. La repetición y el uso de plantillas permiten generar reportes técnicos estructurados y fáciles de mantener.
- En conjunto, la experiencia evidencia que la curva de aprendizaje inicial puede ser desafiante, pero el dominio progresivo de Git y Markdown aporta orden, trazabilidad y profesionalismo al desarrollo de proyectos.
