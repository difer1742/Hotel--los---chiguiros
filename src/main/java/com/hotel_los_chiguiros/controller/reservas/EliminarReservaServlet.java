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

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EliminarReservaServlet")
public class EliminarReservaServlet  extends HttpServlet{
    @Override
    
    protected void doGet (HttpServletRequest request, 
            HttpServletResponse response)
            throws ServletException , IOException{
        
        int id=Integer.parseInt(request.getParameter("id"));
        
        Reserva reserva = new Reserva();
        
        reserva.setIdReserva(id);
        
        ReservaDAO dao= new ReservaDAO();
        
        dao.eliminarReserva(reserva);
        
        response.sendRedirect(request.getContextPath()+"/ListarReservasServlet?mensaje=eliminado");
    }
}
