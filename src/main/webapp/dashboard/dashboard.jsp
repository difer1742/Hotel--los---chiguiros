<%-- 
    Document   : dashboard
    Created on : 3/12/2026, 7:14:16 p. m.
    Author     : cdieg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<%

System.out.println(
        "SESSION USUARIO = "
        + session.getAttribute("usuario"));
   
if(session.getAttribute("usuario") == null){

    response.sendRedirect(
        request.getContextPath()
        + "/login/login.jsp");

    return;
}
%>
<<html>
    <head>
        <title>DASHBOARD</title>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <link rel="stylesheet" href="<%= request.getContextPath() %>/css/dashboard.css">
    </head>
    <body>
         <div class="contenedor">

        <aside class="sidebar">

            <h2>🏨 Hotel Los Chigüiros</h2>

            <ul>
                <li><a href="#">Dashboard</a></li>
                <li><a href="<%= request.getContextPath()%>/ListarHabitacionesServlet">Gestion de Habitaciones</a></li>
                <li><a href="<%= request.getContextPath()%>/ListarReservasServlet">Gestion de Reservas</a></li>
                <li><a href="<%= request.getContextPath()%>/ListarClientesServlet">Gestion de Clientes</a></li>
                <li><a href="<%= request.getContextPath()%>/ListarEmpleadosServlet">Gestion de Empleados</a></li>
                <li><a href="#">Turnos</a></li>
                <li><a href="#">Nómina</a></li>
                <li><a href="#">Reportes</a></li>
                <li><a href="<%= request.getContextPath() %>/CerrarSesionServlet">
                    Cerrar Sesión
                </a></li>
            </ul>

        </aside>

        <main class="contenido">

            <h1>Bienvenido al Sistema Hotel Los Chigüiros</h1>

            <div class="cards">

                <div class="card">
                    <h3>Habitaciones</h3>
                    <p><%= request.getAttribute(
                        "total_habitaciones") %>
                    </p>
                </div>

                <div class="card">
                    <h3>Reservas</h3>
                    <p><%= request.getAttribute(
                        "total_reservas") %>
                    </p>
                </div>

                <div class="card">
                    <h3>Clientes</h3>
                    <p><%= request.getAttribute(
                        "total_clientes") %>
                    </p>
                </div>

                <div class="card">
                    <h3>Empleados</h3>
                    <p><%=request.getAttribute(
                            "total_empleados")%>
                     </p>
                </div>

            </div>

        </main>

    </div>

    </body>
</html>
