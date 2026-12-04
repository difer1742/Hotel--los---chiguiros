/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller;

/**
 *
 * @author cdieg
 */

import com.hotel_los_chiguiros.dao.ClienteDAO;
import com.hotel_los_chiguiros.dao.HabitacionDAO;
import com.hotel_los_chiguiros.dao.ReservaDAO;
import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/DashboardServlet")

public class DashboardServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException{
        
        ClienteDAO clienteDAO = new ClienteDAO();
        
        HabitacionDAO habitacionDAO = new HabitacionDAO();
        
        ReservaDAO reservaDAO = new ReservaDAO();
        
        request.setAttribute("total_clientes",clienteDAO.contarClientes());
        
        request.setAttribute("total_habitaciones",habitacionDAO.contarHabitaciones());
        
        request.setAttribute("total_reservas", reservaDAO.contarReservas());
        
        request.getRequestDispatcher("/dashboard/dashboard.jsp").forward(request, response);
    }
}
