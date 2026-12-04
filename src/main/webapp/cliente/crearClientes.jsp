<%-- 
    Document   : crearClientes
    Created on : 16/11/2026, 8:53:19 p. m.
    Author     : cdieg
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
       <meta charset="UTF-8">
         <meta name="viewport" content="width=device-width, initial-scale=1.0">

        <title>Registrar Cliente</title>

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

                <li><a href="#">
                    Reservas
                </a></li>

                <li><a href="#">
                    Clientes
                </a></li>

                <li><a href="#">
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
                        alert("✅ Cliente Creado correctamente");
                    </script>
                    <%
                    }
                    %>
                <form class="formulario" action="../ClienteServlet" method ="post">
                    <label>
                        Nombres
                    </label>
                        <input
                            type="text"
                            name="nombres"
                            placeholder="Nombres Cliente"
                            required>
                    <label>
                        Apellidos
                    </label>
                        <input
                            type="text"
                            name="apellidos"
                            placeholder="Apellidos Cliente"
                            required>
                        
                    <label>
                        Documento
                    </label>
                        <input
                            type="text"
                            name="documento"
                            placeholder="Documento Cliente"
                            required>  
                    <label>
                        Telefono
                    </label>
                        <input
                            type="text"
                            name="telefono"
                            placeholder="Telefono Cliente"
                            required>
                    <label>
                        Email
                    </label>
                        <input
                            type="email"
                            name="correo"
                            placeholder="Correo Cliente"
                            required>
                        
                     <button type="submit">
                        Guardar Cliente
                    </button>
                </form>
            </main>
            
        </div>
    </body>
</html>
