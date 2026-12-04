<%-- 
    Document   : ListarHabitaciones
    Created on : 10/11/2026, 5:34:47 p. m.
    Author     : cdieg
--%>
<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Habitacion"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Listado de Habitaciones</title>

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
                    <a href="<%= request.getContextPath() %>/habitaciones/crearHabitacion.jsp">
                        Nueva Habitación
                    </a>
                </li>

            </ul>

        </aside>

        <main class="contenido">

            <h1>Listado de Habitaciones</h1>
            
                <%
                    String mensaje = request.getParameter("mensaje");

                    if("eliminado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Habitación eliminada correctamente");
                    </script>

                    <%
                    }
                     if("conreservas".equals(mensaje)){
                        %>

                        <script>
                            alert(
                                "❌ No es posible eliminar la habitacion  porque tiene reservas registradas."
                            );
                        </script>

                        <%
                            }
                    if("actualizado".equals(mensaje)){
                    %>
                    }
                    <script>
                        alert("✅ Habitación actualizada correctamente");
                    </script>

                    <%
                    }
                    if("agregada".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Habitación creada correctamente");
                    </script>

                    <%
                    }
                    %>
            <div class="acciones-superiores">

                <a href="<%= request.getContextPath() %>/habitaciones/crearHabitacion.jsp" class="btn-nueva">
                    ➕ Nueva Habitación
                </a>

            </div>
            <table border="1" width="100%">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Número</th>
                        <th>Tipo</th>
                        <th>Precio</th>
                        <th>Estado</th>
                        <th>Acciones</th>
                    </tr>

                </thead>

                <tbody>

                    <!-- Aquí aparecerán las habitaciones -->
                   <%
                        List<Habitacion> habitaciones =
                                (List<Habitacion>)
                                request.getAttribute(
                                        "habitaciones");

                        if(habitaciones != null){

                            for(Habitacion h : habitaciones){
                    %>

                        <tr>

                            <td>
                                <%= h.getIdHabitacion() %>
                            </td>

                            <td>
                                <%= h.getNumeroHabitacion() %>
                            </td>

                            <td>
                                <%= h.getTipo() %>
                            </td>

                            <td>
                                <%= h.getPrecio() %>
                            </td>

                            <td>
                                <%= h.getEstado() %>
                            </td>

                            <td>

                                <a href="<%= request.getContextPath() %>/EditarHabitacionServlet?id=<%= h.getIdHabitacion() %>">
                                    Editar
                                </a>

                                <button>
                                    <a href="<%= request.getContextPath() %>/EliminarHabitacionServlet?id=<%= h.getIdHabitacion() %>"
                                        onclick="return confirm('¿Desea eliminar esta habitación?')"> Eliminar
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
