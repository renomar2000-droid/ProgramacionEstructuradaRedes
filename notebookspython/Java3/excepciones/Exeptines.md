#Exepciones en Java

#Qué es una excepción?
>Una excepcion es un error que ocurre durante la ejecución 
del programa y que interrumpe el flujo normal.

**Ejemplos comunes**
-Dividir entre cero
-Convertir Hola a numero
-Son ejemplos a acceder a una posición inexistente de un arreglo

##Estructura básica 
'''java 
try{
    //código que puede generar error
    
    }cath(TipoDeExcepción){
    //Código que maneja el error
   
    }finally{
    //Opcion: Siempre se ejecuta
}
'''

#Tipos de excepciones 
-Checked (Obligatorias)
    Java obliga a manejaralas. Ejemplo:
    1. IOException
    2. SQLException

-UnChecked (RuntimeException)
    No es oligatorio manejarlas. Ejemplo:

    1. ArithmeticException
    2. NullPointerException
    3. NumberFormatException

## Ejemplo 1: División entre cero

'''java
import javax.swing.*;

public class DivisionCeroException {
    public static void main(String[] args) {
        int n1, n2,r;
        try{
            
        n1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de n1"));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el valor de n2"));
        r= n1/n2;
        System.out.println("El valor es: "+r);
    }catch(ArithmeticException){
        System.out.println("Error:"+e.getMessage());
    }
    System.out.println("Fin del Programa");
}
}
'''