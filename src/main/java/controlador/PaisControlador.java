
package controlador;

import com.mycompany.practica.modelo.Pais;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;


public class PaisControlador {

    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQ
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    //MÉTODOS DE TRANSACCIONABILIDAD
    public void insertarPais(Pais p) {
        //1.- UTILIZAR EXCEPCIÓN
        try {//LANZAR TESTEAR UN CONJUNTO DE CÓDIGO 
            Connection conectado = conectar.conectar();

        String sentenciaSQL = "INSERT INTO Pais(nombre,capital)values "
                + "('" + p.getNombre() + "','" + p.getCapital() + "');";

        ejecutar = conectado.prepareCall(sentenciaSQL);

        int res = ejecutar.executeUpdate();

        if (res > 0) {
            JOptionPane.showMessageDialog(null,
                    "País Creado con éxito");
        }

        ejecutar.close();
        conectado.close();


        } catch (SQLException e) {
            //CAPTURAR PARA DARLE UN TRATAMIENTO 
            JOptionPane.showMessageDialog(null,
                    "ERROR:Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }

    }

    public ArrayList<String[]> obtenerPaises() {
        ArrayList<String[]> lregistros = new ArrayList<>();

        try {
            Connection conectado = conectar.conectar();
            String sentenciaSQL = "SELECT * FROM Pais WHERE estado=1";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] listaPaises = new String[3];
                listaPaises[0] = res.getInt("idPais") + "";
                listaPaises[1] = res.getString("nombre");
                listaPaises[2] = res.getString("capital");
                lregistros.add(listaPaises);

            }

            ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lregistros;
    }
    
    public void inhabilitarPais(int idPais) {

    try {

        Connection conectado = conectar.conectar();

        String sentenciaSQL = 
                "UPDATE Pais SET estado=0 WHERE idPais=?";

        ejecutar = conectado.prepareStatement(sentenciaSQL);

        ejecutar.setInt(1, idPais);

        int res = ejecutar.executeUpdate();

        if (res > 0) {
            JOptionPane.showMessageDialog(null,
                    "País inhabilitado correctamente");
        }

        ejecutar.close();
        conectado.close();

    } catch (SQLException e) {
        System.out.println(e);
    }
}
    
    public void actualizarPais(Pais p) {

    try {

        Connection conectado = conectar.conectar();

        String sentenciaSQL = 
                "UPDATE Pais SET nombre=?, capital=? WHERE idPais=?";

        ejecutar = conectado.prepareStatement(sentenciaSQL);

        ejecutar.setString(1, p.getNombre());
        ejecutar.setString(2, p.getCapital());
        ejecutar.setInt(3, p.getIdPais());

        int res = ejecutar.executeUpdate();

        if (res > 0) {
            JOptionPane.showMessageDialog(null,
                    "País actualizado correctamente");
        }

        ejecutar.close();
        conectado.close();

    } catch (SQLException e) {

        JOptionPane.showMessageDialog(null,
                "Error al actualizar país: " + e.getMessage());

        System.out.println(e);
    }
}
  
}
