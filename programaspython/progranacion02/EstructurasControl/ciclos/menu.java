public class Menu {
    public static void main(String[] args) {
            String menu="", opcion="";
        boolean sentinel=true;

        menu = "======MENU GENERAL=====\n" +
                "1/A) Opcion 1\n" +
                "2/D) Opcion 2\n" +
                "3/C) Opcion 3\n" +
                "4/S) Salir\n" +
                "4/S) Eelgir opcion \n" ;
        do {
       opcion= JOptionPane.showInputDialog(null, "");

        switch (opcion.toUpperCase()){
            case "1":
            case "A":
                    JOptionPane.showMessageDialog( null,"Opcion 1" );
                break;
            case "2":
            case "B":
                JOptionPane.showMessageDialog( null,"Opcion 2" );
                break;
            case "3":
            case "C":
                JOptionPane.showMessageDialog( null,"Opcion 3" );
                break;
            case "4":
            case "S":
                JOptionPane.showMessageDialog( null,"Salir" );
                sentinel=false;
                break;
                default:
                JOptionPane.showMessageDialog( null,"Opcion no valida" );

        }
    }while (sentinel);


    }
}