<%-- 
    Document   : listarEmpleados
    Created on : 5/12/2026, 4:00:48 p. m.
    Author     : cdieg
--%>

<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Empleado"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Listado de Empleados</title>
        <link rel="stylesheet"href="<%= request.getContextPath() %>/css/dashboard.css">
    </head>
    <body>
        <div class="contenedor">

        <aside class="sidebar">

            <h2>🏨 Hotel Los Chigüiros</h2>

            <ul>

                <li>
                     <a href="<%= request.getContextPath() %>/DashboardServlet">
                Dashboard
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/empleados/crearEmpleados.jsp">
                        Nuevo Empleado
                    </a>
                </li>

            </ul>

        </aside>

        <main class="contenido">

            <h1>Listado de Empleados</h1>
            
                <%
                    String mensaje = request.getParameter("mensaje");

                    if("eliminado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Empleado Eliminado  correctamente");
                    </script>
                                       
                        <%
                    }

                    if("actualizado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Empleado Actualizado correctamente");
                    </script>

                    <%
                    }
                    if("agregada".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Empleado Creado  correctamente");
                    </script>

                    <%
                    }
                    %>
            <div class="acciones-superiores">

                <a href="<%= request.getContextPath() %>/empleados/crearEmpleados.jsp" class="btn-nueva">
                    ➕ Nuevo Empleado
                </a>

            </div>
            <table border="1" width="100%">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Nombres</th>
                        <th>Apellidos</th>
                        <th>Documento</th>
                        <th>Telefono</th>
                        <th>Correo</th>
                        <th>Cargo</th>
                        <th>Salario</th>
                        <th>Acciones</th>
                    </tr>

                </thead>

                <tbody>

                    <!-- Aquí aparecerán las habitaciones -->
                   <%
                        List<Empleado> empleados =
                                (List<Empleado>)
                                request.getAttribute(
                                        "empleados");

                        if(empleados != null){

                            for(Empleado e : empleados){
                    %>

                        <tr>

                            <td>
                                <%= e.getId_empleado()%>
                            </td>

                            <td>
                                <%= e.getNombres()%>
                            </td>

                            <td>
                                <%= e.getApellidos()%>
                            </td>

                            <td>
                                <%= e.getDocumento()%>
                            </td>

                            <td>
                                <%= e.getTelefono()%>
                            </td>
                            <td>
                                <%= e.getCorreo()%>
                            </td>
                            <td>
                                <%= e.getCargo()%>
                            </td>
                            <td>
                                <%= e.getSalario()%>
                            </td>

                            <td>

                                <a href="<%= request.getContextPath() %>/EditarEmpleadosServlet?id=<%= e.getId_empleado()%>">
                                    Editar
                                </a>

                                <button>
                                    <a href="<%= request.getContextPath() %>/EliminarEmpleadoServlet?id=<%= e.getId_empleado()%>"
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
