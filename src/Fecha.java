/**
 * Clase Fecha que almacena y muestra una fecha en formato mes/dia/anio.
 * Contiene metodos para establecer y obtener cada atributo.
 */
public class Fecha {

    /** Atributos */
    private int mes;
    private int dia;
    private int anio;

    /**Constructor */
    public Fecha(int mes, int dia, int anio) {
        this.mes = mes;
        this.dia = dia;
        this.anio = anio;
    }

    /**Metodos de encapsulamiento get y set */
    public void setMes(int mes) {
        this.mes = mes;
    }
    public void setDia(int dia) {
        this.dia = dia;
    }
    public void setAnio(int anio) {
        this.anio = anio;
    }
    public int getMes() {
        return mes;
    }
    public int getDia() {
        return dia;
    }
    public int getAnio() {
        return anio;
    }

    /** Metodos del programador*/

    public void mostrarFecha() {
        System.out.println("La fecha ingresada es: " + dia + "/" + mes + "/" + anio);
    }
}
