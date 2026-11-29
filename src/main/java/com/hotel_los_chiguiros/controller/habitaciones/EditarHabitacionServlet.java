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

@WebServlet(name = "EditarHabitacionServlet",
            urlPatterns = {"/EditarHabitacionServlet"})

public class EditarHabitacionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int id = Integer.parseInt(
                request.getParameter("id"));

        HabitacionDAO dao = new HabitacionDAO();

        Habitacion habitacion =
                dao.buscarPorId(id);

        if (habitacion != null) {

            request.setAttribute("habitacion", habitacion);

            request.getRequestDispatcher(
                    "/habitaciones/EditarHabitacion.jsp")
                    .forward(request, response);

        } else {

            response.sendRedirect(
                    request.getContextPath()
                    + "/ListarHabitacionesServlet");
        }
    }
    @Override
protected void doPost(HttpServletRequest request,
                      HttpServletResponse response)
        throws ServletException, IOException {

    int idHabitacion =
            Integer.parseInt(
                    request.getParameter(
                            "idHabitacion"));

    String numeroHabitacion =
            request.getParameter(
                    "numeroHabitacion");

    String tipo =
            request.getParameter(
                    "tipo");

    double precio =
            Double.parseDouble(
                    request.getParameter(
                            "precio"));

    String estado =
            request.getParameter(
                    "estado");

    Habitacion habitacion =
            new Habitacion();

    habitacion.setIdHabitacion(
            idHabitacion);

    habitacion.setNumeroHabitacion(
            numeroHabitacion);

    habitacion.setTipo(
            tipo);

    habitacion.setPrecio(
            precio);

    habitacion.setEstado(
            estado);

    HabitacionDAO dao =
            new HabitacionDAO();

    boolean actualizado =
            dao.actualizarHabitacion(
                    habitacion);

    if(actualizado){

         response.sendRedirect(
            request.getContextPath()
            + "/ListarHabitacionesServlet?mensaje=actualizado");

    }else{

        response.getWriter().println(
                "<h1>Error al actualizar habitación</h1>");
    }
}
}
