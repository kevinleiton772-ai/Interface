package vista;

import com.mycompany.practica.modelo.Direccion;
import com.mycompany.practica.modelo.Pais;
import controlador.DireccionControlador;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Main1 {

    public static void main(String[] args) {

        DireccionControlador controlador = new DireccionControlador();

        int opcion = Integer.parseInt(
                JOptionPane.showInputDialog(
                        "1. Insertar\n"
                      + "2. Mostrar\n"
                      + "3. Actualizar\n"
                      + "4. Eliminar"));

        if (opcion == 1) {

            Direccion direccion = new Direccion();

            direccion.setCalle(JOptionPane.showInputDialog("Ingrese la calle"));
            direccion.setCiudad(JOptionPane.showInputDialog("Ingrese la ciudad"));
            direccion.setCodigoPostal(Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese el código postal")));

            Pais pais = new Pais();
            pais.setIdPais(Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese el ID del país")));

            direccion.setPais(pais);

            controlador.insertarDireccion(direccion);

        } else if (opcion == 2) {

            ArrayList<String[]> lista = controlador.obtenerDirecciones();

            for (String[] d : lista) {

                System.out.println("ID: " + d[0]);
                System.out.println("Calle: " + d[1]);
                System.out.println("Ciudad: " + d[2]);
                System.out.println("Código Postal: " + d[3]);
                System.out.println("ID País: " + d[4]);
                System.out.println("---------------------");
            }

        } else if (opcion == 3) {

            Direccion direccion = new Direccion();

            direccion.setIdDireccion(Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese el ID de la dirección")));

            direccion.setCalle(JOptionPane.showInputDialog("Nueva calle"));
            direccion.setCiudad(JOptionPane.showInputDialog("Nueva ciudad"));
            direccion.setCodigoPostal(Integer.parseInt(
                    JOptionPane.showInputDialog("Nuevo código postal")));

            Pais pais = new Pais();
            pais.setIdPais(Integer.parseInt(
                    JOptionPane.showInputDialog("Nuevo ID del país")));

            direccion.setPais(pais);

            controlador.actualizarDireccion(direccion);

        } else if (opcion == 4) {

            int id = Integer.parseInt(
                    JOptionPane.showInputDialog("Ingrese el ID de la dirección"));

            controlador.inhabilitarDireccion(id);

        } else {

            JOptionPane.showMessageDialog(null, "Opción incorrecta");

        }
    }
}