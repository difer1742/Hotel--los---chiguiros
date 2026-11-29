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
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/*
 * Este servlet obtiene todas las habitaciones
 * y las envía a la vista JSP.
 */

@WebServlet("/ListarHabitacionesServlet")
public class ListarHabitacionesServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // Crear DAO
        HabitacionDAO dao =
                new HabitacionDAO();

        // Obtener habitaciones desde MySQL
        List<Habitacion> habitaciones =
                dao.listarHabitaciones();
                System.out.println("Habitaciones encontradas: " +
        habitaciones.size());
        /*
         * Guardamos la lista dentro del request
         * para enviarla a la JSP
         */
        System.out.println("Enviando datos a la JSP...");
        request.setAttribute(
                "habitaciones",
                habitaciones);

        /*
         * Enviar a listarHabitaciones.jsp
         */
        request.getRequestDispatcher(
                "habitaciones/ListarHabitaciones.jsp")
                .forward(request, response);
    }
}
