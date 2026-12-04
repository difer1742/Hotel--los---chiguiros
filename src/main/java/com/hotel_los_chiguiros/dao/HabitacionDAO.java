/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.dao;


/*
 * Esta clase se encarga de hablar con MySQL.
 * Toda operación relacionada con habitaciones irá aquí.
 */

import com.hotel_los_chiguiros.config.Conexion;
import com.hotel_los_chiguiros.model.Habitacion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class HabitacionDAO {
    public boolean registrarHabitacion(Habitacion habitacion) {

        try {

            // Obtener conexión con la BD
            Connection con = Conexion.conectar();

            // Consulta SQL parametrizada
            String sql =
                    "INSERT INTO habitaciones "
                    + "(numero_habitacion, tipo, precio, estado) "
                    + "VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            // Asignar valores a los ?
            ps.setString(1,
                    habitacion.getNumeroHabitacion());

            ps.setString(2,
                    habitacion.getTipo());

            ps.setDouble(3,
                    habitacion.getPrecio());

            ps.setString(4,
                    habitacion.getEstado());

            // Ejecutar INSERT
            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error al registrar habitación: "
                    + e.getMessage());

            return false;
        }
    }
    /*
 * Obtener todas las habitaciones
 * almacenadas en la base de datos.
 */
    public List<Habitacion> listarHabitaciones(){

    List<Habitacion> habitaciones =
            new ArrayList<>();

    try{

        Connection con =
                Conexion.conectar();

        String sql =
                "SELECT * FROM habitaciones";

        PreparedStatement ps =
                con.prepareStatement(sql);

        ResultSet rs =
                ps.executeQuery();

        while(rs.next()){

            Habitacion habitacion =
                    new Habitacion();

            habitacion.setIdHabitacion(
                    rs.getInt("id_habitacion"));

            habitacion.setNumeroHabitacion(
                    rs.getString("numero_habitacion"));

            habitacion.setTipo(
                    rs.getString("tipo"));

            habitacion.setPrecio(
                    rs.getDouble("precio"));

            habitacion.setEstado(
                    rs.getString("estado"));

            habitaciones.add(habitacion);
        }

    }catch(Exception e){

        System.out.println(
                "Error al listar habitaciones: "
                + e.getMessage());
    }

    return habitaciones;
}
            /*
         * Buscar una habitación por ID.
         */
         public Habitacion buscarPorId(int idHabitacion){
         
         Habitacion habitacion = null;
         
         try{
         
                Connection con = Conexion.conectar();

                String sql =
                "SELECT * FROM habitaciones "
                + "WHERE id_habitacion = ?";

                PreparedStatement ps =
                con.prepareStatement(sql);

                ps.setInt(1, idHabitacion);

                ResultSet rs =
                ps.executeQuery();

                if(rs.next()){

                habitacion = new Habitacion();

                habitacion.setIdHabitacion(
                   rs.getInt("id_habitacion"));

                habitacion.setNumeroHabitacion(
                   rs.getString("numero_habitacion"));

                habitacion.setTipo(
                   rs.getString("tipo"));

                habitacion.setPrecio(
                   rs.getDouble("precio"));

                habitacion.setEstado(
                   rs.getString("estado"));
            }
         
         }catch(Exception e){
         
                System.out.println(
                "Error al buscar habitación: "+ e.getMessage());
            }
         
         return habitacion;
    } 
        /*
     * Actualiza los datos de una habitación.
     */
    public boolean actualizarHabitacion(Habitacion habitacion){

        try{

            Connection con =
                    Conexion.conectar();

            String sql =
                    "UPDATE habitaciones "
                    + "SET numero_habitacion = ?, "
                    + "tipo = ?, "
                    + "precio = ?, "
                    + "estado = ? "
                    + "WHERE id_habitacion = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    habitacion.getNumeroHabitacion());

            ps.setString(2,
                    habitacion.getTipo());

            ps.setDouble(3,
                    habitacion.getPrecio());

            ps.setString(4,
                    habitacion.getEstado());

            ps.setInt(5,
                    habitacion.getIdHabitacion());

            ps.executeUpdate();

            return true;

        }catch(Exception e){

            System.out.println(
                    "Error al actualizar habitación: "
                    + e.getMessage());

            return false;
        }
    }
    public boolean eliminarHabitacion (Habitacion habitacion){

        try{

            Connection con =
                    Conexion.conectar();

            String sql =
                    "DELETE FROM habitaciones "
                    + "WHERE id_habitacion = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, habitacion.getIdHabitacion());

            ps.executeUpdate();

            return true;

        }catch(Exception e){

           if(e.getMessage().contains(
            "foreign key constraint")){

                        System.out.println(
                            "Habitacion con reservas asociadas");

                    }else{

                    System.out.println(
                        "Error al eliminar Habitacion "
                        + e.getMessage());
               }
            return false;
        }
    }
    public int contarHabitaciones(){
        int total=0;
        
        try{
            Connection con= Conexion.conectar();
            
            String sql="Select count(*) as total from habitaciones";
            
            PreparedStatement ps= con.prepareStatement(sql);
            
            ResultSet rs= ps.executeQuery();
            
            if(rs.next()){
                total=rs.getInt("total");
            }
        }catch(Exception e){
         System.out.println("error al contar las habitacion" +e.getMessage());
        }
        return total;
    }
}
