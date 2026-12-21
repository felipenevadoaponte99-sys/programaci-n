package ejemplo.ejemplo3;

import ejemplo.ejemplo2.MaquinaException;


public class Maquina {
    /**
     * Preparo las constante staticas para que no se cambien y final para que no cambie el valor
     */
    public static final int NUMERO_CAFE_MAX = 50;
    public static final int NUMERO_LECHE_MAX = 50;
    public static final int NUMERO_VASO_MAX = 80;

    public static final double CAFE = 1.0;
    public static final double LECHE = 0.8;
    public static final double CAFE_LECHE = 1.5;

    /**
     * defino los parametros privados
     */
    private double monedero;
    private int nummeroCafe;
    private int nummeroLeche;
    private int nummeroVaso;

    /**
     * Construtor que asigna un saldo por defecto
     */
    public Maquina() {
        this.monedero = 20;
        recargaMaquina();

    }

    /**
     * Construtor que asigna el saldo de la maquina
     *
     * @param monedero dinero con el que se inicializa la maquina
     */
    public Maquina(double monedero) {
        this.monedero = monedero;
        recargaMaquina();

    }

    public void comprovarDisponivilidad(int tipo) throws MaquinaException {
        if (nummeroVaso < 0) {
            throw new MaquinaException("no quedan vasos");
        }
        if (tipo == 1) {
            if (nummeroCafe < 0) {
                throw new MaquinaException("no quedan caxulas de cafe");
            }
        } else if (tipo == 2) {
            if (nummeroLeche < 0) {
                throw new MaquinaException("no quedan caxulas de leche");
            }
        } else {
            if (nummeroCafe < 0) {
                throw new MaquinaException("no quedan caxulas de cafe");
            }
            if (nummeroLeche < 0) {
                throw new MaquinaException("no quedan caxulas de leche");
            }
        }
    }

    public void gestionarDinero(double pago, int tipo) throws MaquinaException {
        if (tipo == 1) {
            if (pago < CAFE) {
                throw new MaquinaException("El precio del producto es " + CAFE + " euro, no " + pago + " euros");
            } else if (CAFE == pago) {
                monedero += pago;
            } else {
                double resto = pago - CAFE;
                monedero -= resto;
                System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
            }
        } else if (tipo == 2) {
            if (pago < LECHE) {
                throw new MaquinaException("El precio del producto es " + LECHE + " euro, no " + pago + " euros");
            }else if (LECHE == pago) {
                monedero += pago;
            } else {
                double resto = pago - LECHE;
                monedero -= resto;
                System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
            }
        } else {
            if (pago < CAFE_LECHE) {
                throw new MaquinaException("El precio del producto es " + CAFE_LECHE + " euro, no " + pago + " euros");
            }else if (CAFE_LECHE == pago) {
                monedero += pago;
            } else {
                double resto = pago - CAFE_LECHE;
                monedero -= resto;
                System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
            }
        }
    }

    public void servir(double pago, int tipo) throws MaquinaException {
        comprovarDisponivilidad(tipo);
        gestionarDinero(pago, tipo);
                if (tipo == 1) {
                    nummeroCafe--;
                } else if (tipo == 2) {
                    nummeroLeche--;
                } else {
                    nummeroCafe--;
                    nummeroLeche--;
                }
                nummeroVaso--;

    }
    /**
     * devuelve la cantida de cambio que hay
     *
     * @return
     */
    public double getMonedero() {
        return monedero;
    }

    /**
     * devuelve la cantida de caxulas de cafe que hay
     *
     * @return
     */
    public int getNummeroCafe() {
        return nummeroCafe;
    }

    /**
     * devuelve la cantida de caxulas de leche que hay
     *
     * @return
     */
    public int getNummeroLeche() {
        return nummeroLeche;
    }

    /**
     * devuelve la cantida de vasos que hay
     *
     * @return
     */
    public int getNummeroVaso() {
        return nummeroVaso;
    }

    /**
     * resetea el camibio a 0
     */
    public void vaciarMonedero() {
        this.monedero = 0;
    }

    /**
     * resetea los servicios de la maquina por defecto
     */
    public void recargaMaquina() {
        nummeroCafe = NUMERO_CAFE_MAX;
        nummeroLeche = NUMERO_LECHE_MAX;
        nummeroVaso = NUMERO_VASO_MAX;
    }
}
