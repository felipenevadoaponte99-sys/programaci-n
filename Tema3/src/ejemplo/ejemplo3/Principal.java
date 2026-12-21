package ejemplo.ejemplo3;

import ejemplo.ejemplo2.MaquinaException;

public class Principal {
    static void main(String[] args) {
        /**
         * recojemos el valor del cambio de la maquina
         */
        Maquina maquina1 = new Maquina(ejemplo.Chetos.Cheats.leerDouble("introduce la cantidad de cambio"));
        /**
         * Maquinas sin introducir el cambio*
         * /
        // Maquina maquina1 = new Maquina();
        /**
         * creamos las variables para salir del buble y para las opciones
         */
        int opcion;
        boolean salir = false;
        do {
            System.out.println("=====> Maquina de Supercafes <=====");
            System.out.println("1. Servir café solo (" + Maquina.CAFE + " euro)");
            System.out.println("2. Servir leche (" + Maquina.LECHE + " euros)");
            System.out.println("3. Servir café con leche (" + Maquina.CAFE_LECHE + " euros)");
            System.out.println("4. Consultar estado máquina. Aparecen los datos de los depósitos y\n" +
                    "del monedero");
            System.out.println("5. Apagar máquina y salir");

            opcion = ejemplo.Chetos.Cheats.leerEntero("|>¿Que opción deseas?<|");

            switch (opcion) {
                case 1:
                    double pagoCafe = ejemplo.Chetos.Cheats.leerDouble("$$Inserte el dinero");
                    try {
                        maquina1.servir(pagoCafe, opcion);
                        //maquina1.servirCafe(pagoCafe);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    //double dineroInsetado = ejemplo.Chetos.Cheats.leerDouble("Cuanto dinero desea retirar?");
                    break;
                case 2:
                    double pagoLeche = ejemplo.Chetos.Cheats.leerDouble("$$Inserte el dinero");
                    try {
                        maquina1.servir(pagoLeche, opcion);
                        //maquina1.servirLeche(pagoLeche);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;
                case 3:
                    double pagoCafeConLeche = ejemplo.Chetos.Cheats.leerDouble("$$Inserte el dinero");
                    try {
                        maquina1.servir(pagoCafeConLeche, opcion);
                        //maquina1.servirCafeLeche(pagoCafeConLeche);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;

                case 4:
                    System.out.println("-!-El deposito de la maquita tiene:");
                    System.out.println("-!-Cartuchos de cafe: " + maquina1.getNummeroCafe());
                    System.out.println("-!-Cartuchos de leche: " + maquina1.getNummeroLeche());
                    System.out.println("-!-Vasos: " + maquina1.getNummeroVaso());
                    System.out.printf("-!-El cambio actual es: %.2f euros\n", maquina1.getMonedero());


                    System.out.println("<=> Mantenimiento <=>");
                    System.out.println("1. Llenar depósitos");
                    System.out.println("2. Vaciar monedero");
                    System.out.println("3. No hacer nada");
                    opcion = ejemplo.Chetos.Cheats.leerEntero("|>¿Que opción deseas?<|");

                    switch (opcion) {
                        case 1:
                            maquina1.recargaMaquina();
                            //maquina1.setRecarga(50,50,80);
                            break;
                        case 2:
                            maquina1.vaciarMonedero();
                            //maquina1.setMonedero(0);
                            break;
                        case 3:
                            System.out.println("#no se a realizado cambios#");
                            break;
                        default:
                            System.out.println("La opción introducida no es válida");
                            break;
                    }
                    break;

                case 5:
                    salir = true;
                    System.out.println("gracias por tomar su cafe en Supercafes");

                    break;

                default:
                    System.out.println("La opción introducida no es válida");
                    break;
            }

        } while (!salir);
    }
}
