<%-- 
    Document   : ActulizarHabitacion.jsp
    Created on : 12/11/2026, 5:29:23 p. m.
    Author     : cdieg
--%>
<%@page import="com.hotel_los_chiguiros.model.Habitacion"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Habitacion h = (Habitacion) request.getAttribute("habitacion");

    if (h == null) {
        response.sendRedirect(
            request.getContextPath() + "/ListarHabitacionesServlet");
        return;
    }
%>



<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Editar Habitación</title>

    <link rel="stylesheet"
          href="<%= request.getContextPath() %>/css/dashboard.css">

</head>

<body>

    <div class="contenedor">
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
                    Gestión de Habitaciones
                </a>
            </li>

        </ul>

    </aside>
        <main class="contenido">

            <h1>Editar Habitación</h1>

          <form class="formulario"
                action="<%= request.getContextPath() %>/EditarHabitacionServlet"
                method="post">

                <input type="hidden"
                       name="idHabitacion"
                       value="<%= h.getIdHabitacion() %>">

                <label>Número de habitación</label>

                <input type="text"
                       name="numeroHabitacion"
                       value="<%= h.getNumeroHabitacion() %>"
                       required>

                <br><br>

                <label>Tipo de habitación</label>

                <input type="text"
                       name="tipo"
                       value="<%= h.getTipo() %>"
                       required>

                <br><br>

                <label>Precio</label>

                <input type="number"
                       name="precio"
                       value="<%= h.getPrecio() %>"
                       min="0"
                       step="0.01"
                       required>

                <br><br>

                <label>Estado</label>

                <select name="estado" required>

                    <option value="Disponible"
                        <%= "Disponible".equals(h.getEstado()) ? "selected" : "" %>>
                        Disponible
                    </option>

                    <option value="Ocupada"
                        <%= "Ocupada".equals(h.getEstado()) ? "selected" : "" %>>
                        Ocupada
                    </option>

                    <option value="Mantenimiento"
                        <%= "Mantenimiento".equals(h.getEstado()) ? "selected" : "" %>>
                        Mantenimiento
                    </option>

                </select>

                <br><br>

                <button type="submit">
                    Actualizar Habitación
                </button>

                <a href="<%= request.getContextPath() %>/ListarHabitacionesServlet">
                    Cancelar
                </a>

            </form>

        </main>

    </div>

</body>
</html>
