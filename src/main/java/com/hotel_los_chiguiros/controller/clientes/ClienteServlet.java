/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller.clientes;

/**
 *
 * @author cdieg
 */

import com.hotel_los_chiguiros.dao.ClienteDAO;
import com.hotel_los_chiguiros.model.Cliente;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ClienteServlet")
public class ClienteServlet  extends HttpServlet{
    @Override
    
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException{
            
        /* REcibimos lod datos desde el formulario
        de crearClientes.jsp*/
        
        String nombres= request.getParameter("nombres");
        
        String apellidos= request.getParameter("apellidos");
        
        String documento= request.getParameter("documento");
        
        String telefono= request.getParameter("telefono");
        
        String correo= request.getParameter("correo");
        
        Cliente cliente = new Cliente();
        
        cliente.setNombres(nombres);;
        cliente.setApellidos(apellidos);
        cliente.setDocumento(documento);
        cliente.setTelefono(telefono);
        cliente.setCorreo(correo);
        
        ClienteDAO dao=  new ClienteDAO();
        
        boolean resultado = dao.registrarCliente(cliente);
        /*
         * Si se guarda correctamente,
         * volvemos al formulario.
         */
        
        if(resultado){
            
            response.sendRedirect(
                request.getContextPath()+"/ListarClientesServlet?mensaje=agregadaa");
        }else{

            response.getWriter().println(
                    "<h1>❌ Error al registrar habitación</h1>"
            );
        }
        
    }
}
