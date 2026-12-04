<%-- 
    Document   : EditarClientes
    Created on : 21/11/2026, 9:56:23 p. m.
    Author     : cdieg
--%>
<%@page import="com.hotel_los_chiguiros.model.Cliente"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
    Cliente c = (Cliente) request.getAttribute("cliente");

    if (c == null) {
        response.sendRedirect(
            request.getContextPath() + "/ListarClientesServlet");
        return;
    }
%>


<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">

    <title>Editar Clientes</title>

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
                <a href="<%= request.getContextPath() %>/ListarClientesServlet">
                    Gestión de Habitaciones
                </a>
            </li>

        </ul>

    </aside>
        <main class="contenido">

            <h1>Editar Cliente</h1>

          <form class="formulario"
                action="<%= request.getContextPath() %>/EditarClienteServlet"
                method="post">

                <input type="hidden"
                       name="idCliente"
                       value="<%= c.getId_cliente()%>">

                <label>Nombres</label>

                <input type="text"
                       name="nombres"
                       value="<%= c.getNombres()%>"
                       required>

                <br><br>

                <label>Apelllidos</label>

                <input type="text"
                       name="apellidos"
                       value="<%= c.getApellidos()%>"
                       required>

                <br><br>

                <label>Documento</label>

                <input type="text"
                       name="documento"
                       value="<%= c.getDocumento()%>"
                       required>

                <br><br>

                <label>Telefono</label>

                <input type="text"
                       name="telefono"
                       value="<%= c.getTelefono()%>"
                       required>

                <br><br>
                
                <label>Correo</label>

                <input type="email"
                       name="correo"
                       value="<%= c.getCorreo()%>"
                       required>
                <button type="submit">
                    Actualizar Cliente
                </button>

                <a href="<%= request.getContextPath() %>/ListarClientesServlet">
                    Cancelar
                </a>

            </form>

        </main>

    </div>

</body>
</html>
