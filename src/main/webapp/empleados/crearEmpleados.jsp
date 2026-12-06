<%-- 
    Document   : crearEmplleados
    Created on : 4/12/2026, 7:36:39 p. m.
    Author     : cdieg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>>
<html>
    <head>
       <meta charset="UTF-8">
         <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Registrar Empleado</title>

        <!-- Hoja de estilos -->
        <link rel="stylesheet" href="../css/dashboard.css">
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

                <li><a href="../ListarHabitacionesServlet">
                    Habitaciones
                </a></li>

                <li><a href="../ListarReservasServlet">
                    Reservas
                </a></li>

                <li><a href="../ListarClientesServlet">
                    Clientes
                </a></li>

                <li><a href="../ListarEmpleadosServlet">
                    Empleados
                </a></li>

            </ul>

        </aside>
            
            <main class="contenido">
                <h1>Registrar Cliente</h1>
                <%
                    String mensaje = request.getParameter("mensaje");

                    if("agregada".equals(mensaje)){
                    %>

                    <script>
                        alert("✅ Empleado Creado correctamente");
                    </script>
                    <%
                    }
                    %>
                <form class="formulario" action="../EmpleadoServlet" method ="post">
                    <label>
                        Nombres
                    </label>
                        <input
                            type="text"
                            name="nombres"
                            placeholder="Nombres Empleado"
                            required>
                    <label>
                        Apellidos
                    </label>
                        <input
                            type="text"
                            name="apellidos"
                            placeholder="Apellidos Empleado"
                            required>
                        
                    <label>
                        Documento
                    </label>
                        <input
                            type="text"
                            name="documento"
                            placeholder="Documento Empleado"
                            required>  
                    <label>
                        Telefono
                    </label>
                        <input
                            type="text"
                            name="telefono"
                            placeholder="Telefono Empleado"
                            required>
                    <label>
                        Email
                    </label>
                        <input
                            type="email"
                            name="correo"
                            placeholder="Correo Empleado"
                            required>
                        
                     <label>
                        Cargo
                    </label>
                        <input
                            type="text"
                            name="cargo"
                            placeholder="Cargo Empleado"
                            required>
                        
                     <label>
                        SAlario
                    </label>
                        <input
                            type="number"
                            name="salario"
                            placeholder="Salario Empleado"
                            required>
                        
                     <button type="submit">
                        Guardar Empleado
                    </button>
                </form>
            </main>
            
        </div>
    </body>
</html>

