package com.example.lab9_iweb_20222923.Servlets;

import com.example.lab9_iweb_20222923.Beans.Usuario;
import com.example.lab9_iweb_20222923.Daos.ProductoDao;
import com.example.lab9_iweb_20222923.dto.listadoCarritoDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "CarritoServlet", value = "/CarritoServlet")
public class CarritoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html;charset=UTF-8");
        Usuario u = (Usuario) req.getSession().getAttribute("usuario");
        ProductoDao pdao = new ProductoDao();
        ArrayList<listadoCarritoDTO> items = pdao.listaCarrito(u.getIdUsuario());
        req.setAttribute("items",items);
        req.getRequestDispatcher("/views/carrito.jsp").forward(req,resp);
    }

}
