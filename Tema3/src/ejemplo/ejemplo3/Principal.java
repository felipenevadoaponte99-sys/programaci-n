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
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;
                case 2:
                    double pagoLeche = ejemplo.Chetos.Cheats.leerDouble("$$Inserte el dinero");
                    try {
                        maquina1.servir(pagoLeche, opcion);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;
                case 3:
                    double pagoCafeConLeche = ejemplo.Chetos.Cheats.leerDouble("$$Inserte el dinero");
                    try {
                        maquina1.servir(pagoCafeConLeche, opcion);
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
                            break;
                        case 2:
                            maquina1.vaciarMonedero();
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
