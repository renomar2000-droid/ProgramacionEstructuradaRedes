# Actividad 2 — Reporte de Buenas Prácticas y Documentación de Código

**Alumno:** Renata Martinez Espinoza   
**Grupo:** 2IRD-G1  
**Fecha:**14/01/26 
**Unidad:** 1

## 1. Objetivo del reporte
- El objetivo de este reporte es poner en practica los aprendido durante las seciones precenciales en la clase de programacion, mostrando asi dominio o conocimiemto sobre los temas dados por el profesor en anteriores seciones.
- 

## 2. Buenas prácticas de codificación
### 2.1 Nombres de variables
- Reglas:Nombres significativos: Usar nombres descriptivos para variables, funciones y clases

        Consistencia: Seguir las mismas convenciones en todo el proyecto

        Comentarios útiles: Explicar el "por qué", no el "qué" (el código ya dice lo que hace)

        Formato consistente: Usar la misma indentación y estilo de llaves
- Ejemplo:
 forma erronea int x;
 forma correcta int totalAlumnos;
### 2.2 Comentarios
- Cuándo comentar: Encontrar algunos simbolos en mi teclado se me dificulta, lo que hace que durante las clases me atrase en las explicaciones, todo es cuestion de practica.
- Qué evitar: el uso de inteligencia artificial, tal vez como motor de busqueda de informacion sea más eficiente, pero no es lo ideal apoyarse totalmente del mismo.

### 2.3 Estructura del código
- Indentación: ejemplo mal realizado: 
function calcular(precio,cantidad){
let total=precio*cantidad;
if(total>100){
console.log("Mucho");}else{
console.log("Poco");}
}
ejemplo correcto
function calcular(precio, cantidad) {
    let total = precio * cantidad;
    
    if (total > 100) {
        console.log("Mucho");
    } else {
        console.log("Poco");
    }
}
- Modularidad:
ejemplo erroneo
unction proceso() {
    // Leer datos
    let nombre = "Ana";
    let edad = 25;
    
    // Procesar
    if (edad > 18) {
        console.log("Mayor");
    }
    
    // Mostrar
    console.log(nombre);
}
ejemplo correcto: 
function leerDatos() {
    return {nombre: "Ana", edad: 25};
}

function verificarEdad(edad) {
    return edad > 18;
}

function mostrar(nombre, esMayor) {
    console.log(esMayor ? "Mayor" : "Menor");
    console.log(nombre);
}
- Evitar duplicidad:
repeticion de variables: 
let precio1 = 50;
let iva1 = precio1 * 0.16;
let total1 = precio1 + iva1;

let precio2 = 100;
let iva2 = precio2 * 0.16;  // ¡Mismo cálculo!
let total2 = precio2 + iva2;

ejemplo correcto: 
function calcularTotal(precio) {
    let iva = precio * 0.16;
    return precio + iva;
}

let total1 = calcularTotal(50);
let total2 = calcularTotal(100);


## 3. Documentación del código
### 3.1 Estándares
- Estándar elegido:
    * Legibilidad y estilo
    * Estructura y organización
    * Calidad del código
    * Manejo de errores 
    * Mantenibilidad
    * Seguridad y performance 
- Elementos recomendados:
    * Estructura de proyecto
    * Nombrado recomendado
    * Comentarios
    * Manejo de errores
    * Archivos de configuración

### 3.2 Herramientas / enfoque
- README / generadores / extensiones:
- Ventajas:  
README y Documentación
Un README bien estructurado es la carta de presentación de cualquier proyecto. Herramientas como readme.so permiten crear documentación interactiva, mientras que Shields.io ofrece badges visuales que muestran el estado del proyecto. Plantillas predefinidas en GitHub aceleran este proceso, asegurando que todos los proyectos mantengan un estándar documental mínimo.

Generadores de Proyectos
Herramientas como Create React App, Vue CLI y Next.js proporcionan estructuras de proyecto preconfiguradas que incluyen las mejores prácticas desde el inicio. Cookiecutter para Python y Express Generator para Node.js cumplen funciones similares, eliminando la configuración manual repetitiva y asegurando consistencia entre proyectos.

Extensiones VS Code
Extensiones esenciales como Prettier y ESLint automatizan el formateo y análisis de código. GitLens amplía las capacidades de Git dentro del editor, mientras que extensiones específicas por lenguaje como Python, Java o Volar para Vue proporcionan autocompletado inteligente y diagnóstico en tiempo real.

Herramientas CLI y Automatización
Nodemon permite recarga automática durante el desarrollo, mientras que nvm y pyenv gestionan versiones de runtime. Docker Compose crea entornos consistentes, y herramientas como eslint --fix y prettier --write automatizan la calidad del código sin intervención manual.

Enfoques Arquitectónicos Modernos
Los monorepos con herramientas como Nx y Turborepo permiten gestionar múltiples proyectos interdependientes eficientemente. Los microfrontends habilitan el desarrollo descentralizado, y las arquitecturas serverless eliminan la gestión de infraestructura, permitiendo enfocarse únicamente en la lógica de negocio.

Ventajas del Enfoque Integral
Este ecosistema de herramientas proporciona consistencia entre entornos de desarrollo, automatización de tareas repetitivas, detección temprana de problemas y escalabilidad en la gestión de proyectos complejos. La curva de aprendizaje inicial se compensa con el aumento exponencial en productividad y calidad a mediano plazo.

## 4. Ejemplos prácticos
### 4.1 Antes / Después (Ejemplo 1)
**Antes:**
```def calc(a,b):
    r=a*b
    if r>100:
        return r*0.9
    else:
        return r

# uso
print(calc(50,3))
```

**Después**
```def calcular_precio_con_descuento(precio_unitario: float, cantidad: int) -> float:
    """
    Calcula el precio total aplicando descuento si supera $100
    
    Args:
        precio_unitario (float): Precio de cada unidad
        cantidad (int): Cantidad de items
        
    Returns:
        float: Precio final con descuento aplicado si corresponde
        
    Example:
        >>> calcular_precio_con_descuento(50.0, 3)
        135.0
    """
    PRECIO_LIMITE_DESCUENTO = 100.0
    PORCENTAJE_DESCUENTO = 0.10
    
    precio_total = precio_unitario * cantidad
    
    if precio_total > PRECIO_LIMITE_DESCUENTO:
        descuento = precio_total * PORCENTAJE_DESCUENTO
        precio_total -= descuento
    
    return round(precio_total, 2)

# Uso documentado
precio_final = calcular_precio_con_descuento(50.0, 3)
print(f"Precio final: ${precio_final}")
```

### 4.2 Antes / Después (Ejemplo 2)

**Antes:**
```public class Calc {
    public static void main(String[] args) {
        int x = 10;
        int y = 5;
        int r = x + y;
        System.out.println(r);
    }
}
```

**Después**
```/**
 * Calculadora básica con operaciones matemáticas
 * @version 1.0
 * @author [Tu Nombre]
 */
public class Calculadora {
    
    /**
     * Suma dos números enteros
     * @param a Primer operando
     * @param b Segundo operando
     * @return Resultado de la suma
     */
    public static int sumar(int a, int b) {
        return a + b;
    }
    
    /**
     * Método principal para demostrar el uso de la calculadora
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        int numero1 = 10;
        int numero2 = 5;
        
        int resultado = sumar(numero1, numero2);
        
        System.out.printf("La suma de %d y %d es: %d%n", 
                         numero1, numero2, resultado);
    }
}
```

### 4.3 Ejemplo de documentación
# Análisis de Datos de Ventas

## Objetivo
Analizar las tendencias de ventas mensuales para identificar patrones y oportunidades de crecimiento.

## Datos
- **Fuente**: database_ventas.csv
- **Período**: Enero 2023 - Diciembre 2023
- **Variables**: fecha, producto, cantidad, precio_unitario, región

## Metodología
1. Carga y limpieza de datos
2. Cálculo de métricas clave
3. Visualización de tendencias
4. Análisis de resultados

## Código Principal

```python
# Importar bibliotecas
import pandas as pd
import matplotlib.pyplot as plt
import seaborn as sns

# Configurar estilo de visualizaciones
plt.style.use('seaborn-v0_8')
sns.set_palette("husl")

def cargar_datos(ruta_archivo: str) -> pd.DataFrame:
    """
    Carga y valida los datos de ventas
    
    Args:
        ruta_archivo (str): Ruta al archivo CSV
        
    Returns:
        pd.DataFrame: DataFrame con los datos limpios
        
    Raises:
        FileNotFoundError: Si el archivo no existe
        ValueError: Si los datos no tienen el formato esperado
    """
    # Implementación...
## 5. Recomendaciones finales

- Que funcione 

- Que sea legible 

- Que sea eficiente

- Que sea elegante 


## 6. Fuentes consultadas

PEP 8 - Style Guide for Python Code
Python Software Foundation
https://peps.python.org/pep-0008/

Google Style Guides
Google

Python: https://google.github.io/styleguide/pyguide.html

JavaScript: https://google.github.io/styleguide/jsguide.html

Java: https://google.github.io/styleguide/javaguide.html

Airbnb JavaScript Style Guide
Airbnb Engineering
https://github.com/airbnb/javascript
SOLID Principles
Robert C. Martin ("Uncle Bob")

Artículo original y libros sobre Clean Code

DRY, KISS, YAGNI Principles
Software Engineering Best Practices

Referencias de Extreme Programming (XP) y Agile Development