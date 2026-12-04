<%-- 
    Document   : EditarReserva
    Created on : 24/11/2026, 8:32:23 p. m.
    Author     : cdieg
--%>

<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Reserva"%>
<%@page import="com.hotel_los_chiguiros.model.Habitacion"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    /*
     * Recuperamos la reserva enviada
     * desde EditarReservaServlet
     */
    Reserva r =
            (Reserva) request.getAttribute("reserva");

    /*
     * Recuperamos la lista de habitaciones
     * para llenar el select
     */
    List<Habitacion> habitaciones =
            (List<Habitacion>)
            request.getAttribute("habitaciones");

    /*
     * Si no existe la reserva
     * retornamos al listado
     */
    if (r == null) {

        response.sendRedirect(
                request.getContextPath()
                + "/ListarReservasServlet");

        return;
    }
%>

<!DOCTYPE html>

<html>

<head>

    <meta charset="UTF-8">

    <title>Editar Reserva</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/dashboard.css">

</head>

<body>

<div class="contenedor">

    <!-- MENÚ LATERAL -->
    <aside class="sidebar">

        <h2>🏨 Hotel Los Chigüiros</h2>

        <ul>

            <li>
                 <a href="<%= request.getContextPath() %>/dashboard/dashboard.jsp">
                Dashboard
             </a>
            </li>

            <li>
                <a href="<%= request.getContextPath() %>/ListarReservasServlet">
                    Gestión Reservas
                </a>
            </li>

        </ul>

    </aside>

    <!-- CONTENIDO PRINCIPAL -->
    <main class="contenido">

        <h1>Editar Reserva</h1>

        <!-- ========================= -->
        <!-- DATOS DEL CLIENTE         -->
        <!-- SOLO VISUALIZACIÓN        -->
        <!-- ========================= -->

        <h3>Información del Cliente</h3>

        <label>Cliente</label>

        <input
            type="text"
            value="<%= r.getNombreCliente() %> <%= r.getApellidoCliente() %>"
            readonly>

        <br><br>

        <label>Documento</label>

        <input
            type="text"
            value="<%= r.getDocumentoCliente() %>"
            readonly>

        <br><br>

        <label>Correo</label>

        <input
            type="text"
            value="<%= r.getCorreoCliente() %>"
            readonly>

        <br><br>

        <!-- ========================= -->
        <!-- FORMULARIO DE ACTUALIZAR  -->
        <!-- ========================= -->

        <form class="formulario"
              action="<%= request.getContextPath() %>/EditarReservaServlet"
              method="post">

            <!-- ID OCULTO -->

            <input
                type="hidden"
                name="idReserva"
                value="<%= r.getIdReserva() %>">

            <!-- HABITACIÓN -->

            <label>Habitación</label>

            <select name="idHabitacion" required>

                <%
                    if(habitaciones != null){

                        for(Habitacion h : habitaciones){
                %>

                <option
                    value="<%= h.getIdHabitacion() %>"

                    <%= h.getIdHabitacion()
                        == r.getIdHabitacion()
                        ? "selected"
                        : "" %>>

                    Habitación
                    <%= h.getNumeroHabitacion() %>

                    -

                    <%= h.getTipo() %>

                </option>

                <%
                        }
                    }
                %>

            </select>

            <br><br>

            <!-- FECHA INGRESO -->

            <label>Fecha de ingreso</label>

            <input
                type="date"
                name="fechaIngreso"
                value="<%= r.getFechaIngreso() %>"
                required>

            <br><br>

            <!-- FECHA SALIDA -->

            <label>Fecha de salida</label>

            <input
                type="date"
                name="fechaSalida"
                value="<%= r.getFechaSalida() %>"
                required>

            <br><br>

            <!-- ESTADO -->

            <label>Estado</label>

            <select name="estado" required>

                <option
                    value="Activa"

                    <%= "Activa".equals(
                            r.getEstado())
                    ? "selected"
                    : "" %>>

                    Activa

                </option>

                <option
                    value="Finalizada"

                    <%= "Finalizada".equals(
                            r.getEstado())
                    ? "selected"
                    : "" %>>

                    Finalizada

                </option>

                <option
                    value="Cancelada"

                    <%= "Cancelada".equals(
                            r.getEstado())
                    ? "selected"
                    : "" %>>

                    Cancelada

                </option>

            </select>

            <br><br>

            <!-- BOTONES -->

            <button type="submit">

                Actualizar Reserva

            </button>

            <a href="<%= request.getContextPath() %>/ListarReservasServlet">

                Cancelar

            </a>

        </form>

    </main>

</div>

</body>

</html>
