import javax.swing.*;
import java.util.Scanner;
/**
 * Clase principal que prueba la funcionalidad de la clase Fecha.
 * Permite al usuario ingresar un dia, mes y anio por consola
 * y luego muestra la fecha ingresada utilizando un metodo de la clase Fecha.
 */
public class Main {
    public static void main(String[] args) {

        // Pedimos los datos de la fecha al usuario
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el anio"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el mes"));
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el dia"));

        /**Instanciacion de clase Fecha */
        Fecha prueba = new Fecha(mes, dia, anio);

        // LLamamos al metodo para mostrar los datos
        prueba.mostrarFecha();

    }
}
