<%--
  Created by IntelliJ IDEA.
  User: Usuario
  Date: 30/10/2025
  Time: 17:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<jsp:useBean id="usuario"
             class="com.example.lab9_iweb_20222923.Beans.Usuario"
             scope="session"/>
<%
    String ctx = request.getContextPath();
%>
<nav class="navbar navbar-expand-lg bg-body-tertiary">
    <div class="container-fluid">

        <a class="navbar-brand" href="#">Tienda -
            <%

                if (usuario != null && usuario.getNombres() != null) {
            %>
            <%= usuario.getNombres() %>
            <%
            } else {
            %>
            Invitado
            <%
                }
            %>
        </a>

        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarTogglerDemo03" aria-controls="navbarTogglerDemo03" aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarTogglerDemo03">
            <ul class="navbar-nav me-auto mb-2 mb-lg-0">
                <li class="nav-item">
                    <a class="nav-link" href="<%=ctx%>/ProductoServlet">Productos</a> </li>
                <li class="nav-item">
                    <a class="nav-link" href="<%=ctx%>/CarritoServlet">Carrito</a> </li>
            </ul>

            <form method="POST" action="<%=ctx%>/LoginServlet?accion=logout">
                <button class="btn btn-outline-danger" type="submit">Cerrar Sesión</button>
            </form>

        </div>
    </div>
</nav>
