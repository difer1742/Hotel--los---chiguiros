/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_los_chiguiros.controller.reservas;

/**
 *
 * @author cdieg
 */
import com.hotel_los_chiguiros.dao.ClienteDAO;
import com.hotel_los_chiguiros.dao.HabitacionDAO;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/CrearReservaServlet")
public class CrearReservaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        ClienteDAO clienteDAO =
                new ClienteDAO();

        HabitacionDAO habitacionDAO =
                new HabitacionDAO();

        request.setAttribute(
                "clientes",
                clienteDAO.listarClientes());

        request.setAttribute(
                "habitaciones",
                habitacionDAO.listarHabitaciones());

        request.getRequestDispatcher(
                "/reservas/CrearReserva.jsp")
                .forward(request, response);
    }
}
