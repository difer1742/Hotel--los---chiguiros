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
import com.hotel_los_chiguiros.dao.HabitacionDAO;
import com.hotel_los_chiguiros.model.Habitacion;

import java.io.IOException;
import java.sql.Date;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet (name="EditarReservaServlet" , urlPatterns = {"/EditarReservaServlet"})
        

public class EditarReservaServlet  extends HttpServlet{
    @Override
    
    protected void doGet (HttpServletRequest request, HttpServletResponse response)
            throws ServletException , IOException{
        
        int idReserva = Integer.parseInt(request.getParameter("id"));
        
        ReservaDAO reservaDAO = new ReservaDAO();
        
        HabitacionDAO habitacionDAO = new HabitacionDAO();
        
        
        Reserva reserva = reservaDAO.buscarPorId(idReserva);
        
        List<Habitacion> habitaciones = habitacionDAO.listarHabitaciones();
        
        request.setAttribute(
                "reserva",
                reserva);

        request.setAttribute(
                "habitaciones",
                habitaciones);

        request.getRequestDispatcher(
                "/reservas/EditarReserva.jsp")
                .forward(request, response);
        }
    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int idReserva =
                Integer.parseInt(
                        request.getParameter(
                                "idReserva"));

        int idHabitacion =
                Integer.parseInt(
                        request.getParameter(
                                "idHabitacion"));

        Date fechaIngreso =
                Date.valueOf(
                        request.getParameter(
                                "fechaIngreso"));

        Date fechaSalida =
                Date.valueOf(
                        request.getParameter(
                                "fechaSalida"));

        String estado =
                request.getParameter(
                        "estado");

        Reserva reserva =
                new Reserva();

        reserva.setIdReserva(
                idReserva);

        reserva.setIdHabitacion(
                idHabitacion);

        reserva.setFechaIngreso(
                fechaIngreso);

        reserva.setFechaSalida(
                fechaSalida);

        reserva.setEstado(
                estado);

        ReservaDAO dao =
                new ReservaDAO();

        boolean actualizado =
                dao.actualizarReserva(reserva);
                       

        if(actualizado){

            response.sendRedirect(
                request.getContextPath()
                + "/ListarReservasServlet?mensaje=actualizado");

        }else{

            response.getWriter().println(
                "<h1>Error al actualizar reserva</h1>");
        }
    }

}