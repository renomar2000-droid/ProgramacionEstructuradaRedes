import javax.swing.*;
public class banco {
    private static double saldo=0.0; //a saldo lo inicializa

    public static void iniciar(){
        menu();

    }

    private static void menu(){
        String menu = "", opcion = "";
        boolean salir = true;
        double monto=0.0;

        menu=  "======MENU====\n" +
            "1) Consultar saldo \n " +
            "2) Despositar \n " +
            "3) Retirar \n " +
            "4) Salida \n " +
                "Elegir opción: " ;

        while(true){
            opcion = JOptionPane.showInputDialog( menu.toUpperCase()); //toUpper convierte a mausculas

            switch(opcion){
                case "1":
                case "C":
                    JOptionPane.showMessageDialog(null, "Tu saldo es: " + consultarSaldo());
                    break;
                case "2":
                case "D":
                    //depositar
                    JOptionPane.showInputDialog(null, "El depsoisto d e realizo correctamente tu nuevo saldo es: " + depositar(solicitarMonto()));
                    break;
                case "3":
                case "R":
                    //RETIRAR
                    monto=solicitarMonto();
                    if(validarFondos(monto)){
                        JOptionPane.showMessageDialog(null, "El retiro se realizo correctamente. Tu nuevo salso es: " + retirar(monto));
                    }else{
                        JOptionPane.showMessageDialog(null,
                                "No tiene saldo suficiente");
                    }
                    break;
                case "4":
                case "S":
                    //caso salir
                    salir = false;
                    break;

                    default:
                        JOptionPane.showInputDialog(null, "Elegir una opción válida");


            }

        }//cierra el metodo menu
    }
        private static double consultarSaldo(){
            return saldo;
        }


    private static boolean esPositivo(double monto){
        return (monto > 0.0)?true:false;

    }

    private static double solicitarMonto(){
        double monto=0.0;
        while(true){
            try{
                monto = Double.parseDouble(JOptionPane.showInputDialog("Ingresa un monto"));

                if(esPositivo(monto)){
                    break;
                }else {
                    JOptionPane.showMessageDialog(null, "El monto debe ser positivo");
                }

            }catch(Exception e){
                JOptionPane.showInputDialog(null, "El monto debe ser un número");
            }
        }

        return monto;
    }
    private static double depositar(double monto){
        saldo +=monto;
        return saldo;
    }
    private static boolean validarFondos(double monto){
        return (monto>=0.0)?true:false;
    }
    private static double retirar(double monto){
        saldo-=monto;
        return saldo;
    }



}