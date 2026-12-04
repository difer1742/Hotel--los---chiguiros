/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.dao;

/*
 * Esta clase se encarga de hablar con MySQL.
 * Toda operación relacionada con clientes irá aquí.
 */

import com.hotel_los_chiguiros.config.Conexion;
import com.hotel_los_chiguiros.model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;


public class ClienteDAO {
    // metodo para poder crear clientes//
    public boolean registrarCliente (Cliente cliente){
        try{
            Connection con = Conexion.conectar();
            
            String sql = "INSERT INTO Clientes "
                         +"(nombres, apellidos, documento, telefono, correo)"
                         +" VALUES (?,?,?,?,?)";
            
            PreparedStatement ps= con.prepareStatement(sql);
            
            ps.setString(1, cliente.getNombres());
            
            ps.setString(2, cliente.getApellidos());
            
            ps.setString(3, cliente.getDocumento());
            
            ps.setString(4, cliente.getTelefono());
            
            ps.setString(5, cliente.getCorreo());
            
            ps.executeUpdate();
            
            return true;
        }catch (Exception e ){
            System.out.println("Error al Registrar al Cliente " + e.getMessage());
            return false;
        }
    }
    // metodo para listar clientes 
    public List<Cliente> listarClientes(){
        List<Cliente> clientes = new ArrayList<>();
        
        try{
            Connection con = Conexion.conectar();
            
            String sql= "SELECT *from clientes";
            
            PreparedStatement ps = con.prepareStatement(sql);
            
            ResultSet rs= ps.executeQuery();
            
            while (rs.next()){
                Cliente cliente = new Cliente();
                
                cliente.setId_cliente(rs.getInt("id_cliente"));
                
                cliente.setNombres(rs.getString("nombres"));
                
                cliente.setApellidos(rs.getString("apellidos"));
                
                cliente.setDocumento(rs.getString("documento"));
                
                cliente.setTelefono(rs.getString("telefono"));
                
                cliente.setCorreo(rs.getString("correo"));
                
                clientes.add(cliente);
                
            }
            
        }catch(Exception e){

        System.out.println( "Error al listar clientes: "+ e.getMessage());
                    }
            return clientes;
    }
    
            /*
         * Buscar un cliente por ID.
         */
         public Cliente buscarPorId(int idCliente){
         
         Cliente cliente = null;
         
         try{
         
                Connection con = Conexion.conectar();

                String sql =
                "SELECT * FROM clientes "
                + "WHERE id_cliente = ?";

                PreparedStatement ps =
                con.prepareStatement(sql);

                ps.setInt(1, idCliente);

                ResultSet rs =
                ps.executeQuery();

                if(rs.next()){

                cliente = new Cliente();

                cliente.setId_cliente(
                   rs.getInt("id_cliente"));

                cliente.setNombres(
                   rs.getString("nombres"));

                cliente.setApellidos(
                   rs.getString("apellidos"));

                cliente.setDocumento(
                   rs.getString("documento"));

                cliente.setTelefono(
                   rs.getString("telefono"));
                cliente.setCorreo(
                   rs.getString("correo"));
            }
         
         }catch(Exception e){
         
                System.out.println(
                "Error al buscar cliente: "+ e.getMessage());
            }
         
         return cliente;
    } 
        /*
     * Actualiza los datos de una habitación.
     */
    public boolean actualizarCliente(Cliente cliente){

        try{

            Connection con =
                    Conexion.conectar();

            String sql =
                    "UPDATE clientes "
                    + "SET nombres = ?, "
                    + "apellidos = ?, "
                    + "documento = ?, "
                    + "telefono = ?, "
                    + "correo = ? "
                    + "WHERE id_cliente = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setString(1,
                    cliente.getNombres());

            ps.setString(2,
                    cliente.getApellidos());

            ps.setString(3,
                    cliente.getDocumento());

            ps.setString(4,
                    cliente.getTelefono());
            
             ps.setString(5,
                    cliente.getCorreo());

            ps.setInt(6,
                    cliente.getId_cliente());

            ps.executeUpdate();

            return true;

        }catch(Exception e){

            System.out.println(
                    "Error al actualizar cliente: "
                    + e.getMessage());

            return false;
        }
    }
     public boolean eliminarCliente (Cliente cliente){

        try{

            Connection con =
                    Conexion.conectar();

            String sql =
                    "DELETE FROM clientes "
                    + "WHERE id_cliente = ?";

            PreparedStatement ps =
                    con.prepareStatement(sql);

            ps.setInt(1, cliente.getId_cliente());

            ps.executeUpdate();

            return true;

        }catch(Exception e){

            if(e.getMessage().contains(
            "foreign key constraint")){

                        System.out.println(
                            "Cliente con reservas asociadas");

                    }else{

                    System.out.println(
                        "Error al eliminar Cliente "
                        + e.getMessage());
               }
            return false;
        }
    }
     public int contarClientes(){
        int total=0;
        
        try{
            Connection con= Conexion.conectar();
            
            String sql="select count(*) as total from clientes";
            
            PreparedStatement ps= con.prepareStatement(sql);
            
            ResultSet rs= ps.executeQuery();
            
            if(rs.next()){
                total=rs.getInt("total");
            }
        }catch(Exception e){
            System.out.println("Error al contar Clientes"+e.getMessage());
        }
        return total;
    }
}
