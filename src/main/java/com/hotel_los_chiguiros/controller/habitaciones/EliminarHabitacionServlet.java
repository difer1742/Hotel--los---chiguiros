/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller.habitaciones;

/**
 *
 * @author cdieg
 */
import com.hotel_los_chiguiros.dao.HabitacionDAO;
import com.hotel_los_chiguiros.model.Habitacion;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/EliminarHabitacionServlet")
public class EliminarHabitacionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id =
                Integer.parseInt(
                        request.getParameter("id"));

        Habitacion habitacion =
                new Habitacion();

        habitacion.setIdHabitacion(id);

        HabitacionDAO dao =
                new HabitacionDAO();

        boolean eliminado =
        dao.eliminarHabitacion(habitacion);

            if(eliminado){

                response.sendRedirect(
                        request.getContextPath()
                        + "/ListarHabitacionesServlet?mensaje=eliminado");

            }else{

                response.sendRedirect(
                        request.getContextPath()
                        + "/ListarHabitacionesServlet?mensaje=conreservas");
            }

    }
}
