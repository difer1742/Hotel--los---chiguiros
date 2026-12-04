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

@WebServlet("/EliminarClientesServlet")
public class EliminarClientesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        request.getParameter("id"));

        Cliente cliente =
                new Cliente();

        cliente.setId_cliente(id);

        ClienteDAO dao =
                new ClienteDAO();

        boolean eliminado =
        dao.eliminarCliente(cliente);

            if(eliminado){

                response.sendRedirect(
                        request.getContextPath()
                        + "/ListarClientesServlet?mensaje=eliminado");

            }else{

                response.sendRedirect(
                        request.getContextPath()
                        + "/ListarClientesServlet?mensaje=conreservas");
            }
    }
}

