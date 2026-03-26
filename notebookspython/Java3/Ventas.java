import javax.swing.*;

/***
 * Crear un programa que solicite:
 * -el nombre del cliente
 * -debe pedir la cantidad de productios compradoss,
 * que pida
 * el precio de cada producto, que clacule el total
 * aplique un descuento del 10% si el total es MAYOR a 1000 5% si el total es mayor mostrar el total final
 * Debe :
 * validar que cantidaees y precios sean positivos
 * Repetir hasta que los datos sean correcto y usar metodos
 */
public class Ventas {
    public static void iniciar() {
        String nombre = solicitarNombreCliente();
        int cantidad = validarEnteroPositivo("Ingrese su cantidad de productos");

        double total = calcularTotal(cantidad);
        double totalConDesconto = aplicarDescuento(total);
    }

    public static void imprimir(String nombre, double total, double totalConDesconto) {
        JOptionPane.showMessageDialog(null,
                "Cliente" + nombre +
                "\nççTotal sin Descuento: "
                + totalConDesconto +
                "\nTotal: " + total);
    }

    }

    private static String  solicitarNombreCliente(){

        String nombre= "";
        while(true){
            nombre= JOptionPane.showInputDialog("ingrese el nombre");
            if (nombre != null){
                nombre = nombre.trim().toUpperCase();
                if (!nombre.equals("")){

                    if (nombre.length() >0 && nombre.length()<=10){
                        JOptionPane.showMessageDialog(null, "El nombre no puede ser nulo");
                    }else{
                        return nombre;
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No se puede ingresar el nombre");
                    System.out.println("Esta vacio");
                }

                }else{
                        System.out.println("No esta vacio");
                    }
            }else{
                JOptionPane.showMessageDialog(null, "El nombre no puede ser nulo");
            }
                                            //return regresa el control a quien lo invoco
        }
        private static boolean validarNumerosNombre(String nombre){
        for (int i = 0; i < nombre.length(); i++){ //empieza en cero
            if(Character.isDigit(nombre.charAt(i))){  //es para saber si es un dijito, estos son numericos
                if(validarNumerosNombre(nombre)){
                    JOptionPane.showMessageDialog(null, "El nombre no puede conectar numeros");
                } else {


                return true;

            }

        }
        return false;

        }

}

private static int validarEnteroPositivo(String mensaje){
        int numero = 0;
        while(true){
            try {
                numero = Integer.parseInt(JOptionPane.showInputDialog(mensaje));
                if(numero>0){
                    return numero;

                }else{
                    JOptionPane.showMessageDialog(null, "Debe ser mayor a cero");
                }
            }catch (NumberFormatException e){
                JOptionPane.showMessageDialog(null, "Dato invalido");

            }
        }
}
private static double validarDoubleNegativo(String mensaje){
        double numero= 0.0;
        while(true){

        try {
            numero = Double.parseDouble(JOptionPane.showInputDialog(mensaje));
            if(numero<0){
                return numero;
            }else {
                JOptionPane.showMessageDialog(null, "Debe ser mayor a cero");
            }

    }catch (NumberFormatException ex){
        JOptionPane.showMessageDialog(null, "Dato invalido" + ex.getMessage());
        }
        }

}
private static double calcularTotal(int cantidad){
        double total = 0.0;
        double precio = 0.0;
        for (int i=1;i<cantidad;i++){
            precio= validarEnteroPositivo("Precio del producto: " + i + ":");
            total += precio;

        }
        return total;

}
private static double aplicarDescuento(double total){
    

     if(total >1110){
         return total* 0.90;
     } else if (total>500) {
         return total * 0.9;

     }else {
    return total;
}

}