<%-- 
    Document   : ListarReservas.jsp
    Created on : 22/11/2026, 8:54:26 p. m.
    Author     : cdieg
--%>

<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Reserva"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listado de Clientes</title>
        <link rel="stylesheet"href="<%= request.getContextPath() %>/css/dashboard.css">
    </head>
    <body>
        <div class="contenedor">

        <aside class="sidebar">

            <h2>🏨 Hotel Los Chigüiros</h2>

            <ul>

                <li>
                    <a href="<%= request.getContextPath() %>/cliente/../dashboard/dashboard.html">
                        Dashboard
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/CrearReservaServlet">
                        Nueva Reserva
                    </a>
                </li>

            </ul>

        </aside>

        <main class="contenido">

            <h1>Listado de Reservas</h1>
            
                <%
                    String mensaje = request.getParameter("mensaje");

                    if("eliminado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Reserva Eliminado  correctamente");
                    </script>

                    <%
                    }

                    if("actualizado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Reserva Actualizado correctamente");
                    </script>

                    <%
                    }
                    if("agregada".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Reserva Creado  correctamente");
                    </script>

                    <%
                    }
                    %>
            <div class="acciones-superiores">

                <a href="<%= request.getContextPath() %>/CrearReservaServlet" class="btn-nueva">
                    ➕ Nueva Reserva
                </a>

            </div>
            <table border="1" width="100%">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Nombres Cliente</th>
                        <th>Numero Habitacion </th>
                        <th>Fecha Ingreso</th>
                        <th>Fecha Salida </th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>

                </thead>

                <tbody>

                    <!-- Aquí aparecerán las habitaciones -->
                   <%
                        List<Reserva> reservas =
                                (List<Reserva>)
                                request.getAttribute(
                                        "reservas");

                        if(reservas != null){

                            for(Reserva r : reservas){
                    %>

                        <tr>

                            <td>
                                <%= r.getIdReserva()%>
                            </td>

                            <td>
                                <%= r.getNombreCliente() %>
                                <%= r.getApellidoCliente() %>
                            </td>

                            <td>
                                <%= r.getNumeroHabitacion() %>
                            </td>

                            <td>
                                <%= r.getFechaIngreso()%>
                            </td>

                            <td>
                                <%= r.getFechaSalida()%>
                            </td>
                            <td>
                                <%= r.getEstado()%>
                            </td>

                            <td>

                                <a href="<%= request.getContextPath() %>/EditarReservaServlet?id=<%= r.getIdReserva()%>">
                                    Editar
                                </a>

                                <button>
                                    <a href="<%= request.getContextPath() %>/EliminarReservaServlet?id=<%= r.getIdReserva()%>"
                                        onclick="return confirm('¿Desea eliminar esta cliente')"> Eliminar
                                    </a>
                                </button>

                            </td>

                        </tr>

                       <%
                            }
                        }
                        %>
                </tbody>

            </table>

        </main>

    </div>
    </body>
</html>
