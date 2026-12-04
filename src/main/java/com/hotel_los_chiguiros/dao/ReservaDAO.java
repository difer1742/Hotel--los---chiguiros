/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.dao;

/**
 *
 * @author cdieg
 */

import com.hotel_los_chiguiros.config.Conexion;
import com.hotel_los_chiguiros.model.Reserva;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.sql.Date;

public class ReservaDAO {
    //metodo para crear Reservas 
    public boolean registrarReserva (Reserva reserva){
        
        try{
            Connection con = Conexion.conectar();
            
            String sql = "INSERT INTO reservas"
                    + "(id_cliente, id_habitacion, fecha_ingreso, fecha_salida, estado)"
                    +"VALUES (? , ? , ? , ? , ?)";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setInt(1, reserva.getIdCliente());
            
            ps.setInt(2, reserva.getIdHabitacion());
            
            ps.setDate(3, reserva.getFechaIngreso());
            
            ps.setDate(4, reserva.getFechaSalida());
            
            ps.setString(5, reserva.getEstado());
            
            ps.executeUpdate();
            
            return true;   
        }catch(Exception e){
            System.out.println("Error al registrar Reserva :" 
                    + e.getMessage());
            
            return false;
        }
    }
    
    // metodo para listar Reservas
    public List<Reserva> listarReservas(){
        List<Reserva> reservas = new ArrayList<>();
        
        try{
            Connection con = Conexion.conectar();
            
            String sql ="SELECT\n" +
                        "    r.id_reserva,\n" +
                        "    c.nombres,\n" +
                        "    c.apellidos,\n" +
                        "    h.numero_habitacion,\n" +
                        "    r.fecha_ingreso,\n" +
                        "    r.fecha_salida,\n" +
                        "    r.estado\n" +
                        "FROM reservas r\n" +
                        "INNER JOIN clientes c\n" +
                        "    ON r.id_cliente = c.id_cliente\n" +
                        "INNER JOIN habitaciones h\n" +
                        "    ON r.id_habitacion = h.id_habitacion";
            
            PreparedStatement ps= con.prepareStatement(sql);
            
            ResultSet rs= ps.executeQuery();
            
            
            
            while (rs.next()){
                Reserva reserva = new Reserva();
                
                reserva.setNombreCliente(rs.getString("nombres"));

                reserva.setApellidoCliente(rs.getString("apellidos"));

                reserva.setNumeroHabitacion(rs.getString("numero_habitacion"));
                
                reserva.setIdReserva(rs.getInt("id_reserva"));
                                
                reserva.setFechaIngreso(rs.getDate("fecha_ingreso"));
                
                reserva.setFechaSalida(rs.getDate("fecha_salida"));
                
                reserva.setEstado(rs.getString("estado"));
                
                reservas.add(reserva);              
                
            }
            
         }catch (Exception e){
              System.out.println("Error al listar Reservas"+ e.getMessage());
            
            }
           return reservas;  
    }
    
    //  buscar resrervas 
    
    public Reserva buscarPorId (int idReserva){
        Reserva reserva = null;
        {
            try{
                Connection con = Conexion.conectar();
                
                String sql =
                 "SELECT r.*, "
                 + "c.nombres, "
                 + "c.apellidos, "
                 + "c.documento, "
                 + "c.correo, "
                 + "h.numero_habitacion "
                 + "FROM reservas r "
                 + "INNER JOIN clientes c "
                 + "ON r.id_cliente = c.id_cliente "
                 + "INNER JOIN habitaciones h "
                 + "ON r.id_habitacion = h.id_habitacion "
                 + "WHERE r.id_reserva = ?";
                
                PreparedStatement ps= con.prepareStatement(sql);
                
                ps.setInt(1, idReserva);
                
                ResultSet rs= ps.executeQuery();
                
                if (rs.next()){
                    reserva = new Reserva();
                    
                    reserva.setIdReserva(rs.getInt("id_reserva"));
                    
                    reserva.setIdCliente(rs.getInt("id_cliente"));
                    
                    reserva.setIdHabitacion(rs.getInt("id_habitacion"));
                    
                    reserva.setFechaIngreso(rs.getDate("fecha_ingreso"));
                    
                    reserva.setFechaSalida(rs.getDate("fecha_salida"));
                    
                    reserva.setEstado(rs.getString("estado")); 
                    
                    reserva.setNombreCliente(rs.getString("nombres"));
                    
                    reserva.setApellidoCliente(rs.getString("apellidos"));
                    
                    reserva.setDocumentoCliente(rs.getString("documento"));
                    
                    reserva.setCorreoCliente(rs.getString("correo"));
                    
                    reserva.setNumeroHabitacion(rs.getString("numero_habitacion"));                  
                    
                }
                
            }catch(Exception e ){
                System.out.println("Error al buscar Reservas" + e.getMessage());
            }
        }return reserva;
    }
    // actualizar los datos de la reserva 
    
    public boolean actualizarReserva (Reserva reserva){
        try{
            Connection con = Conexion.conectar();
            
            String sql = "UPDATE reservas "
                        + "SET id_habitacion = ?, "
                        + "fecha_ingreso = ?, "
                        + "fecha_salida = ?, "
                        + "estado = ? "
                        + "WHERE id_reserva = ?";
            
            PreparedStatement ps= con.prepareStatement(sql);
            
           ps.setInt(1, reserva.getIdHabitacion());

           ps.setDate(2, reserva.getFechaIngreso());

           ps.setDate(3, reserva.getFechaSalida());

           ps.setString(4, reserva.getEstado());

           ps.setInt(5, reserva.getIdReserva());
            
            ps.executeUpdate();
            
            return true; 
        }catch(Exception e ){
            System.out.println("Error al actualizar la reserva"+ e.getMessage());
            
            return false;
        }
    }
    public boolean eliminarReserva( Reserva reserva){
        try {
            Connection con = Conexion.conectar();
            
            String sql = "delete from reservas where id_reserva =?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ps.setInt(1, reserva.getIdReserva());
            
            ps.executeUpdate();
            
            return true;          
            
        }catch(Exception e){
            System.out.println("Error al eliminar la reserva" + e.getMessage());
            
            return false;
        }
    }
    public int contarReservas(){
        int total=0;
        
        try{
            Connection con=Conexion.conectar();
            
            String sql="select count(*) as total from reservas";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ResultSet rs= ps.executeQuery();
            
            if(rs.next()){
                total=rs.getInt("total");
            }
        }catch (Exception e){
            System.out.println("Error al Contar Reservas" + e.getMessage());
        }
        return total;
    }
    
}
