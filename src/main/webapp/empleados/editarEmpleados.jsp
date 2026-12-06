<%-- 
    Document   : editarEmpleados
    Created on : 5/12/2026, 6:12:25 p. m.
    Author     : cdieg
--%>

<%@page import="com.hotel_los_chiguiros.model.Empleado"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Empleado  e = (Empleado) request.getAttribute("empleado");

    if (e == null) {
        response.sendRedirect(
            request.getContextPath() + "/ListarEmpleadosServlet");
        return;
    }
%>


<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Editar Empleados</title>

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
                <a href="<%= request.getContextPath() %>/ListarEmpleadosServlet">
                    Gestión de Empleados
                </a>
            </li>

        </ul>

    </aside>
        <main class="contenido">

            <h1>Editar Empleado</h1>

          <form class="formulario"
                action="<%= request.getContextPath() %>/EditarEmpleadosServlet"
                method="post">

                <input type="hidden"
                       name="id_empleado"
                       value="<%= e.getId_empleado()%>">

                <label>Nombres</label>

                <input type="text"
                       name="nombres"
                       value="<%= e.getNombres()%>"
                       required>

                <br><br>

                <label>Apelllidos</label>

                <input type="text"
                       name="apellidos"
                       value="<%= e.getApellidos()%>"
                       required>

                <br><br>

                <label>Documento</label>

                <input type="text"
                       name="documento"
                       value="<%= e.getDocumento()%>"
                       required>

                <br><br>

                <label>Telefono</label>

                <input type="text"
                       name="telefono"
                       value="<%= e.getTelefono()%>"
                       required>

                <br><br>
                
                <label>Correo</label>

                <input type="email"
                       name="correo"
                       value="<%= e.getCorreo()%>"
                       required>
                
                 <label>Cargo</label>

                <input type="text"
                       name="cargo"
                       value="<%= e.getCargo()%>"
                       required>
                
                 <label>Correo</label>

                <input type="number"
                       name="salario"
                       value="<%= e.getSalario()%>"
                       required>
                <button type="submit">
                    Actualizar Cliente
                </button>

                <a href="<%= request.getContextPath() %>/ListarEmpleadosServlet">
                    Cancelar
                </a>

            </form>

        </main>

    </div>

</body>
</html>

