package ejemplo.ejemplo2;

public class Principal {
    static void main(String[] args) {

        Cuenta cuenta1 = new Cuenta(ejemplo.Chetos.Cheats.leerDouble("Introduce el saldo inicial"));

        int opcion;
        boolean salir = false;

        do {

            System.out.println("===== CUENTA CORRIENTE =====");
            System.out.println("1. Hacer un reintegro");
            System.out.println("2. Hacer un ingreso");
            System.out.println("3. Consultar saldo y operaciones");
            System.out.println("4. Finalizar operaciones");

            opcion = ejemplo.Chetos.Cheats.leerEntero("Que opción deseas?");

            switch (opcion) {

                case 1:
                    double dineroRetirado = ejemplo.Chetos.Cheats.leerDouble("Cuanto dinero desea retirar?");
                    try {
                        cuenta1.reintegro(dineroRetirado);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;


                case 2:
                    double dineroIngresado = ejemplo.Chetos.Cheats.leerDouble("Cuanto dinero desea ingresar");
                    try {
                        cuenta1.ingreso(dineroIngresado);
                    } catch (MaquinaException e) {
                        throw new RuntimeException(e.getMessage());
                    }
                    break;

                case 3:
                    System.out.println("Saldo actual: " + cuenta1.getSaldo());
                    System.out.println("Operaciones de ingreso totales: " + cuenta1.getContadorIngreso());
                    System.out.println("Operaciones de reintegro totales: " + cuenta1.getContadorReintegro());
                    break;

                case 4:
                    int cofirmar = ejemplo.Chetos.Cheats.leerEntero("Desea salir? 1. Si / 2. No");
                    if (cofirmar == 1) {
                        System.out.println("Saldo Final: " + cuenta1.getSaldo());
                        salir = true;
                        System.out.println("Adios :)");
                    }
                    break;

                default:
                    System.out.println("La opción introducida no es válida");
                    break;
            }

        } while (!salir);

    }
}
