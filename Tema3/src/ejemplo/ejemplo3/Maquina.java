package ejemplo.ejemplo3;

import ejemplo.ejemplo2.MaquinaException;


public class Maquina {
    /**
     * defino los parametros privados
     */
    private double monedero;
    private int nummeroCafe;
    private int nummeroLeche;
    private int nummeroVaso;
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
     * Construtor que asigna un saldo por defecto
     */
    public Maquina() {
        this.monedero = 20;
        nummeroCafe = NUMERO_CAFE_MAX;
        nummeroLeche = NUMERO_LECHE_MAX;
        nummeroVaso = NUMERO_VASO_MAX;
    }

    /**
     * Construtor que asigna el saldo de la maquina
     *
     * @param monedero dinero con el que se inicializa la maquina
     */
    public Maquina(double monedero) {
        this.monedero = monedero;
        nummeroCafe = NUMERO_CAFE_MAX;
        nummeroLeche = NUMERO_LECHE_MAX;
        nummeroVaso = NUMERO_VASO_MAX;
    }

    /**
     * una unica consulta donde realizamos todo el calculo para servi al cliente y dar las respuestas
     *
     * @param pago //el dinero del cleinte
     * @param tipo // que tipo de cafe quiere
     * @throws MaquinaException //las ventanas de excesione en caso de que aya un error que podamos controlar
     */

    public void servir(double pago, int tipo) throws MaquinaException {
        /**
         * en esta zona preparamos los parametros para poder reutilizar el codigo para cada variable
         */
        int tipoServicio = 0;
        double precio = 0.0;
        String respuesta = "?";
        if (tipo == 1) {
            tipoServicio = nummeroCafe;
            precio = CAFE;
            respuesta = " cafe ";
        } else if (tipo == 2) {
            tipoServicio = nummeroLeche;
            precio = LECHE;
            respuesta = " leche ";
        } else {
            if (nummeroCafe != 0 && nummeroLeche != 0) {
                tipoServicio = nummeroCafe;
            } else {
                tipoServicio = 0;
            }
            precio = CAFE_LECHE;
            respuesta = " cafe con leche ";
        }
        /**
         * aqui se inicia el codigo del servicio
         */
        if (tipoServicio > 0) {// ¿hay caxulas?
            if (nummeroVaso > 0) {//¿hay vasos?
                if (pago < precio) {//¿As insertado el suficiente dinero?
                    throw new MaquinaException("El precio de la caxula de" + respuesta + "cuestesta " + precio + " euro, no " + pago + " euros");
                    //System.out.println("el cafe solo cuestesta 1 euro, no " + pago + " euros");
                } else if (pago >= precio) {//si el pago es exato o es superior de lo requerid, teniendo encuenta el cambio exitente
                    if (precio == pago) {
                        monedero += precio;
                        if (tipo == 1) {
                            nummeroCafe--;
                        } else if (tipo == 2) {
                            nummeroLeche--;
                        } else {
                            nummeroCafe--;
                            nummeroLeche--;
                        }
                        nummeroVaso--;
                    } else if (monedero > pago) {
                        double resto = pago - precio;
                        monedero -= resto;
                        if (tipo == 1) {
                            nummeroCafe--;
                        } else if (tipo == 2) {
                            nummeroLeche--;
                        } else {
                            nummeroCafe--;
                            nummeroLeche--;
                        }
                        nummeroVaso--;
                        System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
                    } else {
                        throw new MaquinaException("no hay suficiente cambio");
                        //System.out.println("no hay suficiente cambio");
                    }
                }
            } else {
                throw new MaquinaException("no quedan vasos");
                //System.out.println("no quedan vasos");
            }
        } else {
            throw new MaquinaException("no quedan caxulas de" + respuesta);
            //System.out.println("no quedan caxulas de cafe");
        }
    }
/*
    public void servirCafe(double pago) throws MaquinaException {
        if (nummeroCafe > 0) {
            if (nummeroVaso > 0) {
                if (pago < CAFE) {
                    throw new MaquinaException("el cafe solo cuestesta 1 euro, no " + pago + " euros");
                    //System.out.println("el cafe solo cuestesta 1 euro, no " + pago + " euros");
                } else if (pago >= CAFE) {
                    if (CAFE == pago) {
                        monedero += CAFE;
                        nummeroCafe--;
                        nummeroVaso--;
                    } else if (monedero > pago) {
                        double resto = pago - CAFE;
                        monedero -= resto;
                        nummeroCafe--;
                        nummeroVaso--;
                        System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
                    } else {
                        throw new MaquinaException("no hay suficiente cambio");
                        //System.out.println("no hay suficiente cambio");
                    }
                }
            } else {
                throw new MaquinaException("no quedan vasos");
                //System.out.println("no quedan vasos");
            }
        } else {
            throw new MaquinaException("no quedan caxulas de cafes");
            //System.out.println("no quedan caxulas de cafe");
        }
    }

    public void servirLeche(double pago) throws MaquinaException {
        if (nummeroLeche > 0) {
            if (nummeroVaso > 0) {
                if (pago < LECHE) {
                    throw new MaquinaException("la leche solo cuestesta 0.8 euro, no " + pago + " euros");
                    //System.out.println("la leche solo cuestesta 0.8 euro, no " + pago + " euros");
                } else if (pago >= LECHE) {
                    if (LECHE == pago) {
                        monedero += LECHE;
                        nummeroLeche--;
                        nummeroVaso--;
                    } else if (monedero > pago) {
                        double resto = pago - LECHE;
                        monedero -= resto;
                        nummeroLeche--;
                        nummeroVaso--;
                        System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
                    } else {
                        throw new MaquinaException("no hay suficiente cambio");
                        //System.out.println("no hay suficiente cambio");
                    }
                }
            } else {
                throw new MaquinaException("no quedan vasos");
                //System.out.println("no quedan vasos");
            }
        } else {
            throw new MaquinaException("no quedan caxulas de leche");
            //System.out.println("no quedan caxulas de leche");
        }
    }

    public void servirCafeLeche(double pago) throws MaquinaException {
        if (nummeroCafe > 0) {
            if (nummeroLeche > 0) {
                if (nummeroVaso > 0) {
                    if (pago < CAFE_LECHE) {
                        throw new MaquinaException("el cafe con leche solo cuestesta 1.5 euro, no " + pago + " euros");
                        //System.out.println("el cafe con leche solo cuestesta 1.5 euro, no " + pago + " euros");
                    } else if (pago >= CAFE_LECHE) {
                        if (CAFE_LECHE == pago) {
                            monedero += CAFE_LECHE;
                            nummeroLeche--;
                            nummeroCafe--;
                            nummeroVaso--;
                        } else if (monedero > pago) {
                            double resto = pago - CAFE_LECHE;
                            monedero -= resto;
                            nummeroLeche--;
                            nummeroCafe--;
                            nummeroVaso--;
                            System.out.printf("Recoge tu cambio de %.2f euros\n", resto);
                        } else {
                            throw new MaquinaException("no hay suficiente cambio");
                            //System.out.println("no hay suficiente cambio");
                        }
                    }
                } else {
                    throw new MaquinaException("no quedan vasos");
                    //System.out.println("no quedan vasos");
                }
            } else {
                throw new MaquinaException("no quedan caxulas de leche");
                //System.out.println("no quedan caxulas de leche");
            }
        } else {
            throw new MaquinaException("no quedan caxulas de cafe");
            //System.out.println("no quedan caxulas de cafe");
        }
    }
*/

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
    /*public void setMonedero(double monedero) {
        this.monedero = monedero;
    }

    public void setRecarga(int nummeroCafe, int nummeroLeche, int nummeroVaso) {
        this.nummeroCafe = nummeroCafe;
        this.nummeroLeche = nummeroLeche;
        this.nummeroVaso = nummeroVaso;
    }*/
}
