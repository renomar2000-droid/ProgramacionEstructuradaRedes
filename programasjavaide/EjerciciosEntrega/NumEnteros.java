/**
 * Solicita números enteros hasta que el usuario ingrese un número negativo. Muestra la
 * suma total y cuántos números válidos se ingresaron.
 */

public class NumerosEnteros {
    public static void main(String[] args) {

        //Declaración de variables
        int num=0, suma=0, numValidos=0;

        //Solicitar variables enteros positivos
        num= Integer.parseInt(JOptionPane.showInputDialog("Introduce un número positivo cualquiera"));

        //validar si en numero ingresado es entero positivo
        while (num >= 0){
            suma+=num;
            numValidos++;

            num= Integer.parseInt(JOptionPane.showInputDialog("Introduce un número cualquiera, si deseas terminar introduce un num negativo"));
        }
            //si el número ingresado es negativo se muestra lo siguiente
            JOptionPane.showMessageDialog(null,
                    " Números válidos: " + numValidos + "\n" +
                            " Suma total: " + suma);
   
    }
        }