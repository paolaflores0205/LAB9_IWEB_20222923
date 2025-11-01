package com.example.lab9_iweb_20222923.Servlets;

import com.example.lab9_iweb_20222923.Beans.Usuario;
import com.example.lab9_iweb_20222923.Daos.CategoriaDao;
import com.example.lab9_iweb_20222923.Daos.ProductoDao;
import com.example.lab9_iweb_20222923.dto.creacionDTO;
import com.example.lab9_iweb_20222923.dto.listadoDTO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

@WebServlet(name="ProductoServlet", value="/ProductoServlet")
public class ProductoServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String accion = request.getParameter("accion");



        if(accion ==null || accion.isEmpty() || "verProductos".equals(accion)){
            ProductoDao pdao = new ProductoDao();
            ArrayList<listadoDTO> listaProductos = pdao.listarProductos();
            request.setAttribute("listaProductos", listaProductos);
            request.getRequestDispatcher("/views/productos.jsp").forward(request, response);
            return;

        } else if ("crear".equals(accion)) {
            CategoriaDao cdao = new CategoriaDao();

            request.setAttribute("categorias",cdao.listar());
            request.getRequestDispatcher("/views/crearProducto.jsp").forward(request, response);

        }


        response.sendRedirect(request.getContextPath()+"/ProductoServlet?accion=verProductos");


    }
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String accion = request.getParameter("accion");
        Usuario uLogin = (Usuario)request.getSession().getAttribute("usuario");
        if (uLogin == null) {

            response.sendRedirect(request.getContextPath() + "/index.jsp");
            return;
        }
        int idUsuario = uLogin.getIdUsuario();
            // int idProducto = Integer.parseInt(request.getParameter("idProducto"));
        String msg="";
        if(accion.equals("crear")){
            creacionDTO pNew = new creacionDTO();
            ProductoDao pdao = new ProductoDao();
            pNew.setId_categoria(Integer.parseInt(request.getParameter("idCategoria")));
            pNew.setNombre(request.getParameter("nombre"));
            pNew.setDescripcion(request.getParameter("descripcion"));
            pNew.setPrecio(Double.parseDouble(request.getParameter("precio")));
            pNew.setStock(Integer.parseInt(request.getParameter("stock")));
            pdao.crearProducto(pNew);

        }else if(accion.equals("add")){

            String idProductoStr = request.getParameter("idProducto");
            try {
                int idProducto = Integer.parseInt(idProductoStr);
                ProductoDao pdao = new ProductoDao();
                boolean exitoAdd = pdao.anhadirCarrito(idUsuario, idProducto);

                if(exitoAdd){
                    msg = "success|Producto "+request.getParameter("nombreProd")+" añadido exitosamente";
                }else{
                    msg = "error|Error al añadir producto";
                }
            } catch (NumberFormatException e) {
                msg = "error|ID de producto inválido.";
            }
        }

        response.sendRedirect(request.getContextPath()+"/ProductoServlet?accion=verProductos&statusMessage="+
                URLEncoder.encode(msg, StandardCharsets.UTF_8.toString()));


    }
}
