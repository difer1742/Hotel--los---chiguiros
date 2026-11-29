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
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ListarClientesServlet")
public class ListarClientesServlet  extends HttpServlet{
    
    protected void doGet (HttpServletRequest request, 
                          HttpServletResponse response)
            throws ServletException , IOException{
        
        ClienteDAO dao = new ClienteDAO();
        
        // obtenemos habitaciones desde MYSQL
        
        List<Cliente> clientes = dao.listarClientes();
        System.out.println("Clientes Encontradas" + clientes.size());
        
        System.out.println("Enviando Datos al JSP");
        request.setAttribute("clientes", clientes);
        
        request.getRequestDispatcher("cliente/ListarClientes.jsp").forward(request, response);
    }
}
