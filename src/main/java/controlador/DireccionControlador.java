package controlador;

import com.mycompany.practica.modelo.Direccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class DireccionControlador {

    ConexionBDD conectar = new ConexionBDD();
    PreparedStatement ejecutar;
    ResultSet resultado;

    // insertar
    public void insertarDireccion(Direccion d) {

        try {

            Connection conectado = conectar.conectar();

            String sql = "INSERT INTO Direccion(calle, ciudad, codigoPostal, idPais) VALUES(?,?,?,?)";

            ejecutar = conectado.prepareStatement(sql);

            ejecutar.setString(1, d.getCalle());
            ejecutar.setString(2, d.getCiudad());
            ejecutar.setInt(3, d.getCodigoPostal());
            ejecutar.setInt(4, d.getPais().getIdPais());

            int res = ejecutar.executeUpdate();

            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección registrada correctamente.");
            }

            ejecutar.close();
            conectado.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }

    }

    // ver
    public ArrayList<String[]> obtenerDirecciones() {

        ArrayList<String[]> lista = new ArrayList<>();

        try {

            Connection conectado = conectar.conectar();

            String sql = "SELECT * FROM Direccion WHERE estado=1";

            ejecutar = conectado.prepareStatement(sql);

            resultado = ejecutar.executeQuery();

            while (resultado.next()) {

                String[] registro = new String[5];

                registro[0] = resultado.getInt("idDireccion") + "";
                registro[1] = resultado.getString("calle");
                registro[2] = resultado.getString("ciudad");
                registro[3] = resultado.getInt("codigoPostal") + "";
                registro[4] = resultado.getInt("idPais") + "";

                lista.add(registro);

            }

            ejecutar.close();
            conectado.close();

        } catch (SQLException e) {
            System.out.println(e);
        }

        return lista;

    }

    // modificar
    public void actualizarDireccion(Direccion d) {

        try {

            Connection conectado = conectar.conectar();

            String sql = "UPDATE Direccion SET calle=?, ciudad=?, codigoPostal=?, idPais=? WHERE idDireccion=?";

            ejecutar = conectado.prepareStatement(sql);

            ejecutar.setString(1, d.getCalle());
            ejecutar.setString(2, d.getCiudad());
            ejecutar.setInt(3, d.getCodigoPostal());
            ejecutar.setInt(4, d.getPais().getIdPais());
            ejecutar.setInt(5, d.getIdDireccion());

            int res = ejecutar.executeUpdate();

            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección actualizada correctamente.");
            }

            ejecutar.close();
            conectado.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

    }

    // inabilitar
    public void inhabilitarDireccion(int idDireccion) {

        try {

            Connection conectado = conectar.conectar();

            String sql = "UPDATE Direccion SET estado=0 WHERE idDireccion=?";

            ejecutar = conectado.prepareStatement(sql);

            ejecutar.setInt(1, idDireccion);

            int res = ejecutar.executeUpdate();

            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Dirección eliminada correctamente.");
            }

            ejecutar.close();
            conectado.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e.getMessage());
        }

    }

}
