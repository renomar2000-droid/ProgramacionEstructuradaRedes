import javax.swing.*;

public class fabricaCompuradoras {
    public static void main(String[] args) {

        //declaracion de variables
        int numeroComp=0;
        double precio =0.0, total=0.0, descuento=0.0, subtoal=0.0;
        String porvcentaje ="";

        //solicitar valores
        numeroComp= Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de compuadoras"));
        precio= Double.parseDouble(JOptionPane.showInputDialog("Precio de compuadoras"));

        total = precio *  numeroComp;

        if(numeroComp < 5) {
            descuento = total * 0.10;
            subtoal = total - descuento;
            total = subtoal - descuento;
            porvcentaje =  "10%";

        }else if (numeroComp>=5 && numeroComp<10) {
            descuento = total * 0.20;
            subtoal = total - descuento;
            total = subtoal - descuento;
            porvcentaje =  "20%";
        }else{
            descuento = total * 0.40;
            subtoal = total - descuento;
            total = subtoal - descuento;
            porvcentaje =  "40%";
        }

        String salida = "=====TICKET=====" +
                "\nSubtotal: $" + subtoal +
                "\nDescuento: $" + descuento +
                "\nPorcentaje: $" + porvcentaje +
                "\nTotal: $" + total;

        JOptionPane.showMessageDialog(null, salida);


    }
}
