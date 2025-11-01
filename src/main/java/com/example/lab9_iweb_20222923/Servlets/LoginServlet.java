package com.example.lab9_iweb_20222923.Servlets;

import com.example.lab9_iweb_20222923.Beans.Usuario;
import com.example.lab9_iweb_20222923.Daos.UsuarioDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet(name="LoginServlet", value="/LoginServlet")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");

        if(accion == null) accion = "login";

        switch (accion){
            case "login":
            default:
                String correo = request.getParameter("correo");
                String password = request.getParameter("password");

                UsuarioDao udao = new UsuarioDao();
                Usuario uFind = udao.validarUsuario(correo, password);

                if(uFind != null && uFind.getEstado().equals("ACTIVO")){
                    HttpSession session = request.getSession(true);
                    session.setAttribute("usuario", uFind);
                    session.setMaxInactiveInterval(60*60);
                    response.sendRedirect(request.getContextPath()+"/ProductoServlet");
                }else {
                    request.setAttribute("error", "Credenciales inválidas o usuario inactivo.");
                    request.setAttribute("correo", correo);


                    request.getRequestDispatcher("/index.jsp").forward(request, response);
                }
                break;
            case "logout":
                HttpSession session = request.getSession(false);
                if(session != null) session.invalidate();
                response.sendRedirect(request.getContextPath()+"/index.jsp");
                break;


        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //si es que la sesion esta activa
        Usuario u = (Usuario) request.getSession().getAttribute("usuario");
        if(u!=null){
            response.sendRedirect(request.getContextPath()+"/ProductoServlet");
        }else{
            request.getRequestDispatcher("/index.jsp").forward(request, response);
        }


    }
}
