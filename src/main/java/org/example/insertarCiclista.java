package org.example;
import java.sql.*;
import java.util.Scanner;

public class insertarCiclista {
    public static void ejecutar(String nombre, String nacionalidad, int edad, int idEquipo){
        Scanner sc = new Scanner(System.in);
        String url = "jdbc:oracle:thin:@localhost:1521:xe";
        String usuario = "RIBERA";
        String contraseña = "ribera";


        try (Connection conexion = DriverManager.getConnection(url, usuario, contraseña);Statement statement = conexion.createStatement()) {
            String id ="SELECT MAX(ID_CICLISTA) AS mas_id FROM CICLISTA";
            int idCiclista = 0;
            
     
            ResultSet resultSet = statement.executeQuery(id);
            if (resultSet.next()){
                idCiclista = resultSet.getInt("max-id")+1;
            }
            
            String insertar = "INSERT INTO CICLISTA (ID_CICLISTA, NOMBRE, NACIONALIDAD, EDAD, ID_EQUIPO) VALUES (?,?,?,?,?)";
            String SQLinsertar;
            PreparedStatement ps = conexion.prepareStatement(insertar);
            ps.setInt(1, idCiclista);
            ps.setString(2, nombre);
            ps.setString(3,nacionalidad);
            ps.setInt(4, edad);
            ps.setInt(5,idEquipo);

            ps.executeUpdate();
        }catch (SQLException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
}
