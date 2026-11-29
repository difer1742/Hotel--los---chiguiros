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
import java.sql.Date;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ReservaServlet")
public class ReservaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        /*
         * Recuperamos los datos enviados
         * desde CrearReserva.jsp
         */

        int idCliente =
                Integer.parseInt(
                        request.getParameter(
                                "idCliente"));

        int idHabitacion =
                Integer.parseInt(
                        request.getParameter(
                                "idHabitacion"));

        /*
         * Convertimos las fechas
         * del formulario a Date
         */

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

        /*
         * Creamos el objeto Reserva
         */

        Reserva reserva =
                new Reserva();

        reserva.setIdCliente(
                idCliente);

        reserva.setIdHabitacion(
                idHabitacion);

        reserva.setFechaIngreso(
                fechaIngreso);

        reserva.setFechaSalida(
                fechaSalida);

        reserva.setEstado(
                estado);

        /*
         * Guardamos la reserva
         * utilizando el DAO
         */

        ReservaDAO dao =
                new ReservaDAO();

        boolean resultado =
                dao.registrarReserva(
                        reserva);

        /*
         * Si se registra correctamente
         * volvemos al formulario
         */

        if(resultado){

            response.sendRedirect(
                request.getContextPath()
                + "/ListarReservasServlet?mensaje=agregada");

        }else{

            response.getWriter().println(
                "<h1>Error al registrar reserva</h1>");
        }
    }
}
