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


    @WebServlet(name = "EditarClienteServlet",
            urlPatterns = {"/EditarClienteServlet"})

public class EditarClienteServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        ClienteDAO dao = new ClienteDAO();

        Cliente cliente  =
                dao.buscarPorId(id);

        if (cliente != null) {

            request.setAttribute("cliente", cliente);

            request.getRequestDispatcher(
                    "/cliente/EditarClientes.jsp")
                    .forward(request, response);

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ListarClientesServlet");
        }
    }
    @Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    int idCliente =
            Integer.parseInt(
                    request.getParameter(
                            "idCliente"));

    String nombres =
            request.getParameter(
                    "nombres");

    String apellidos =
            request.getParameter(
                    "apellidos");

    String documento =
            request.getParameter("documento");
                    

    String telefono =
            request.getParameter(
                    "telefono");
    
    String correo =
            request.getParameter("correo");

    Cliente cliente =
            new Cliente();

    cliente.setId_cliente(idCliente);
            

    cliente.setNombres(nombres);
            

    cliente.setApellidos(apellidos);
            

    cliente.setDocumento(documento);
            
    cliente.setTelefono(telefono);
            
    cliente.setCorreo(correo);
    
    ClienteDAO dao =
            new ClienteDAO();

    boolean actualizado =
            dao.actualizarCliente(
                    cliente);

    if(actualizado){

         response.sendRedirect(
            request.getContextPath()
            + "/ListarClientesServlet?mensaje=actualizado");

    }else{

        response.getWriter().println(
                "<h1>Error al actualizar habitación</h1>");
    }
}
}


