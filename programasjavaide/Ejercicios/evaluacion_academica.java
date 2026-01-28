import javax.swing.*;
public class evaluacion_academica{
    public static void main(String[] args){

        //declaracion de variables 
        double calif1= 0.0, calif2= 0.0, calif3= 0.0, promF= 0.0;
        String Aprobado="", Extraordinario="", Reprobado="", Excelencia="", salida="";

        //solicitar valores
        calif1= Integer.parseInt(JOptionPane.showInputDialog("Ingresa la primer calificación"));
        calif2= Integer.parseInt(JOptionPane.showInputDialog("Ingresa la segunda calificación"));
        calif3= Integer.parseInt(JOptionPane.showInputDialog("Ingresa la calificación del proyecto final"));

        promF= calif1 + calif2 + calif3/3;

        if(promF=> 70.0 && promF=> 60.0){
            Aprobado= "El alumno acredita las materia";
        if(promF=> 50.0 && promF=< 69.0)
            Extraordinario= "El alumno necesita presentar un extraordinario ";
        }else if(promF=<50){
            Reprobado= "El alumno a reprobado la materia";

        }else{(promF=> 95.0)
            Excelencia="El alumno tiene calificaciones excelentes";
        }
        
        salida= = "=====Calificación final=====" +
                "\nEl promedio final es: " + promF;
                

        JOptionPane.showMessageDialog(null, salida);
    }
}