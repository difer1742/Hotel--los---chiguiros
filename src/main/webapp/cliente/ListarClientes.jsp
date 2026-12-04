<%-- 
    Document   : ListarClientes
    Created on : 21/11/2026, 8:24:49 p. m.
    Author     : cdieg
--%>
<%@page import="java.util.List"%>
<%@page import="com.hotel_los_chiguiros.model.Cliente"%>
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
                     <a href="<%= request.getContextPath() %>/dashboard/dashboard.jsp">
                Dashboard
                    </a>
                </li>

                <li>
                    <a href="<%= request.getContextPath() %>/cliente/crearClientes.jsp">
                        Nueva Habitación
                    </a>
                </li>

            </ul>

        </aside>

        <main class="contenido">

            <h1>Listado de Clientes</h1>
            
                <%
                    String mensaje = request.getParameter("mensaje");

                    if("eliminado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Cliente Eliminado  correctamente");
                    </script>

                    <%
                    }
                    if("conreservas".equals(mensaje)){
                        %>

                        <script>
                            alert(
                                "❌ No es posible eliminar el cliente porque tiene reservas registradas."
                            );
                        </script>

                        <%
}

                    if("actualizado".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Cliente Actualizado correctamente");
                    </script>

                    <%
                    }
                    if("agregada".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Cliente Creado  correctamente");
                    </script>

                    <%
                    }
                    %>
            <div class="acciones-superiores">

                <a href="<%= request.getContextPath() %>/cliente/crearClientes.jsp" class="btn-nueva">
                    ➕ Nuevo Cliente
                </a>

            </div>
            <table border="1" width="100%">

                <thead>

                    <tr>
                        <th>ID</th>
                        <th>Nombres</th>
                        <th>Apellidos</th>
                        <th>Documento</th>
                        <th>Telefomo</th>
                        <th>Correo</th>
                        <th>Acciones</th>
                    </tr>

                </thead>

                <tbody>

                    <!-- Aquí aparecerán las habitaciones -->
                   <%
                        List<Cliente> clientes =
                                (List<Cliente>)
                                request.getAttribute(
                                        "clientes");

                        if(clientes != null){

                            for(Cliente c : clientes){
                    %>

                        <tr>

                            <td>
                                <%= c.getId_cliente()%>
                            </td>

                            <td>
                                <%= c.getNombres()%>
                            </td>

                            <td>
                                <%= c.getApellidos()%>
                            </td>

                            <td>
                                <%= c.getDocumento()%>
                            </td>

                            <td>
                                <%= c.getTelefono()%>
                            </td>
                            <td>
                                <%= c.getCorreo()%>
                            </td>

                            <td>

                                <a href="<%= request.getContextPath() %>/EditarClienteServlet?id=<%= c.getId_cliente()%>">
                                    Editar
                                </a>

                                <button>
                                    <a href="<%= request.getContextPath() %>/EliminarClientesServlet?id=<%= c.getId_cliente()%>"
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
