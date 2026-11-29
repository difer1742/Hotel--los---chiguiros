/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller.reservas;

/**
 *
 * @author cdieg
 */

import com.hotel_los_chiguiros.dao.ReservaDAO;
import com.hotel_los_chiguiros.model.Reserva;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ListarReservasServlet")
public class ListarReservasServlet extends HttpServlet{
    
    protected void doGet (HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException , IOException{
        
        ReservaDAO dao = new ReservaDAO();
        
        List<Reserva> reservas = dao.listarReservas();
        
        System.out.println("Reservas Encontradas "+ reservas.size());
        
        System.out.println("Enviando Datos al jsp");
        
        request.setAttribute("reservas", reservas);
        
        
        
        request.getRequestDispatcher("reservas/ListarReservas.jsp").forward(request, response);
        
    }
}
