package org.example;
import java.sql.*;

public class actualizarCiclista {
    public static void ejecutar(int idCiclista, int nuevaEdad, int idNuevoEquipo) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        String sqlCheckCiclista = "SELECT ID_CICLISTA FROM CICLISTA WHERE ID_CICLISTA = ?";
        String sqlCheckEquipo = "SELECT ID_EQUIPO FROM EQUIPO WHERE ID_EQUIPO = ?";
        String sqlUpdate = "UPDATE CICLISTA SET EDAD = ?, ID_EQUIPO = ? WHERE ID_CICLISTA = ?";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña)) {

            try (PreparedStatement psCheckC = conexion.prepareStatement(sqlCheckCiclista)) {
                psCheckC.setInt(1, idCiclista);
                if (!psCheckC.executeQuery().next()) {
                    System.out.println("Error: El ciclista con ID " + idCiclista + " no existe.");
                    return;
                }
            }

            try (PreparedStatement psCheckE = conexion.prepareStatement(sqlCheckEquipo)) {
                psCheckE.setInt(1, idNuevoEquipo);
                if (!psCheckE.executeQuery().next()) {
                    System.out.println("Error: El equipo con ID " + idNuevoEquipo + " no existe.");
                    return;
                }
            }

            try (PreparedStatement ps = conexion.prepareStatement(sqlUpdate)) {
                ps.setInt(1, nuevaEdad);
                ps.setInt(2, idNuevoEquipo);
                ps.setInt(3, idCiclista);
                ps.executeUpdate();
                System.out.println("Ciclista actualizado correctamente.");
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
