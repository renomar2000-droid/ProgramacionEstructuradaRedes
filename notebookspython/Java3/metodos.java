package mx.edu.uttt.metodos;
import javax.swing.JOptionPane;
public class metodos {
    public static void main(String[] args) {
        //DECLARACION DE VARIABLES
        int num1=0;
        int num2=0, suma=0;

        saludar();
        num1=salicitarnumeros();
        num2=salicitarnumeros();

        suma =sumar(num1,num2);
    }
    public static void saludar (){
        JOptionPane.showMessageDialog(null, "BIENVENIDO A LAS FUNCIONES EN JAVA ");
    }
    public static int salicitarnumeros(){
        return  Integer.parseInt(JOptionPane.showInputDialog("INTRODUCE EL NUMERO"));
    }
    public static int sumar(int a, int b){
        return a+b;

    }
}