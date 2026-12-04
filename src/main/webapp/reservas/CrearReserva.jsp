r<%-- 
    Document   : CrearReserva
    Created on : 22/11/2026, 7:18:50 p. m.
    Author     : cdieg
--%>

<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Cliente"%>
<%@page import="com.hotel_los_chiguiros.model.Habitacion"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    // Recuperamos las listas enviadas
    // desde CrearReservaServlet
    List<Cliente> clientes =
            (List<Cliente>) request.getAttribute("clientes");

    List<Habitacion> habitaciones =
            (List<Habitacion>) request.getAttribute("habitaciones");
%>

<!DOCTYPE html>

<html>
<head>

    <meta charset="UTF-8">
    <meta name="viewport"
          content="width=device-width, initial-scale=1.0">

    <title>Registrar Reserva</title>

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
                <a href="<%= request.getContextPath() %>/ListarHabitacionesServlet">
                    Habitaciones
                </a>
            </li>

            <li>
                <a href="<%= request.getContextPath() %>/ListarClientesServlet">
                    Clientes
                </a>
            </li>

            <li>
                <a href="#">
                    Reservas
                </a>
            </li>

        </ul>

    </aside>

    <!-- CONTENIDO -->
    <main class="contenido">

        <h1>Registrar Reserva</h1>

        <!--
            El formulario enviará los datos
            al futuro ReservaServlet
        -->
        <form class="formulario"
              action="<%= request.getContextPath() %>/ReservaServlet"
              method="post">

            <!-- CLIENTE -->
            <label>Cliente</label>

            <select name="idCliente" required>

                <option value="">
                    Seleccione un cliente
                </option>

                <%
                    if(clientes != null){

                        for(Cliente c : clientes){
                %>

                    <option value="<%= c.getId_cliente() %>">

                        <%= c.getNombres() %>
                        <%= c.getApellidos() %>

                    </option>

                <%
                        }
                    }
                %>

            </select>

            <br><br>

            <!-- HABITACIÓN -->
            <label>Habitación</label>

            <select name="idHabitacion" required>

                <option value="">
                    Seleccione una habitación
                </option>

                <%
                    if(habitaciones != null){

                        for(Habitacion h : habitaciones){
                %>

                    <option value="<%= h.getIdHabitacion() %>">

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

            <input type="date"
                   name="fechaIngreso"
                   required>

            <br><br>

            <!-- FECHA SALIDA -->
            <label>Fecha de salida</label>

            <input type="date"
                   name="fechaSalida"
                   required>

            <br><br>

            <!-- ESTADO -->
            <label>Estado</label>

            <select name="estado" required>

                <option value="Activa">
                    Activa
                </option>

                <option value="Finalizada">
                    Finalizada
                </option>

                <option value="Cancelada">
                    Cancelada
                </option>

            </select>

            <br><br>

            <button type="submit">

                Guardar Reserva

            </button>

        </form>

    </main>

</div>

</body>
</html>