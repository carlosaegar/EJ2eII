package org.example;
import java.sql.*;

public class eliminarCiclista {
    public static void ejecutar(int idCiclista) {
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";

        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña)) {
            conexion.setAutoCommit(false);

            try {
                String sqlParticipacion = "DELETE FROM PARTICIPACION WHERE ID_CICLISTA = ?";
                try (PreparedStatement ps1 = conexion.prepareStatement(sqlParticipacion)) {
                    ps1.setInt(1, idCiclista);
                    ps1.executeUpdate();
                }

                String sqlCiclista = "DELETE FROM CICLISTA WHERE ID_CICLISTA = ?";
                try (PreparedStatement ps2 = conexion.prepareStatement(sqlCiclista)) {
                    ps2.setInt(1, idCiclista);
                    int filas = ps2.executeUpdate();

                    if (filas > 0) {
                        conexion.commit();
                        System.out.println("Ciclista eliminado con éxito.");
                    } else {
                        System.out.println("No se encontró ningún ciclista con ID: " + idCiclista);
                        conexion.rollback();
                    }
                }
            } catch (SQLException e) {
                conexion.rollback();
                System.out.println("Error durante la eliminación: " + e.getMessage());
            }

        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
    }
}
