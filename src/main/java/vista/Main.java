package vista;


import com.mycompany.practica.modelo.Direccion;
import com.mycompany.practica.modelo.Pais;
import controlador.ConexionBDD;
import controlador.DireccionControlador;
import controlador.PaisControlador;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {

        ConexionBDD conexion = new ConexionBDD();
        conexion.conectar();

        // OBJETO PAIS
        Pais p = new Pais();

        p.setNombre(JOptionPane.showInputDialog(
                "Ingrese el nombre del País"));

        p.setCapital(JOptionPane.showInputDialog(
                "Ingrese el nombre de la Capital"));

        PaisControlador pc = new PaisControlador();

        // INSERTAR PAIS
        pc.insertarPais(p);
  
        
        
        
        
        
        
        
        

        // ACTUALIZAR PAIS
        Pais modificar = new Pais();

        modificar.setNombre(JOptionPane.showInputDialog(
            "Ingrese el nombre del país a modificar"));

        modificar.setCapital(JOptionPane.showInputDialog(
            "Ingrese la nueva capital"));

    pc.actualizarPais(modificar);

        // OBTENER PAISES
        ArrayList<String[]> pais = pc.obtenerPaises();

        Object[] nombrePaise = new Object[pais.size()];

        for (int i = 0; i < pais.size(); i++) {

            nombrePaise[i] = pais.get(i)[1];

            System.out.println("Nombre: " + pais.get(i)[1]);
            System.out.println("Capital: " + pais.get(i)[2]);
        }


        // LISTA DESPLEGABLE
        if (nombrePaise.length > 0) {

            JOptionPane.showInputDialog(
                    null,
                    "Selecciona tu país de residencia:",
                    "Lista Desplegable",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    nombrePaise,
                    nombrePaise[0]
            );

        } else {

            JOptionPane.showMessageDialog(
                    null,
                    "No existen países registrados"
            );
        }


    }
}