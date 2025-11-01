package com.example.lab9_iweb_20222923.Daos;

import com.example.lab9_iweb_20222923.dto.listadoCarritoDTO;
import com.example.lab9_iweb_20222923.dto.creacionDTO;
import com.example.lab9_iweb_20222923.dto.listadoDTO;

import java.sql.*;
import java.util.ArrayList;

public class ProductoDao extends BaseDao{
    public ArrayList<listadoDTO> listarProductos() {
        ArrayList<listadoDTO> lista=new ArrayList();

        String sql= """
                    select p.id_producto as id,
                        p.nombre as nombre,
                        c.nombre as categoriaNombre,
                        p.precio as precio,
                        p.stock - IFNULL(help.total_en_carrito, 0) as stock
                    from producto p
                    join  categoria c on p.id_categoria = c.id_categoria
                    left join (select id_producto, SUM(cantidad) as total_en_carrito
                        from carrito_item
                        group by id_producto
                    ) as help on p.id_producto = help.id_producto;
                    """;

        try (Connection conn = this.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()){
                listadoDTO l = new listadoDTO();
                l.setId(rs.getInt(1));
                l.setNombre(rs.getString(2));
                l.setCategoriaNombre(rs.getString(3));
                l.setPrecio(rs.getDouble(4));
                l.setStock(rs.getInt(5));

                lista.add(l);
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return lista;

    }

    public void crearProducto(creacionDTO c) {
        String sql = """
                insert into producto(id_categoria, nombre, descripcion, precio,stock)
                values (?,?,?,?,?)
                """;
        try (Connection conn = this.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);){
            ps.setInt(1,c.getId_categoria());
            ps.setString(2,c.getNombre());
            ps.setString(3,c.getDescripcion());
            ps.setDouble(4,c.getPrecio());
            ps.setInt(5,c.getStock());
            ps.executeUpdate();
        }catch (SQLException ex){
            ex.printStackTrace();
        }
    }


    public ArrayList<listadoCarritoDTO> listaCarrito(int idUsuario) {
        ArrayList<listadoCarritoDTO> lista=new ArrayList();

        String sql = """
                select ci.id_item as idItem,
                    p.id_producto as idProducto,
                    p.nombre as nombreProducto,
                    u.nombres as nombreUsuario,
                    p.precio as precioUnit,
                    ci.cantidad as  cantidad,
                    p.precio*ci.cantidad as subtotal
                from carrito_item ci
                inner join producto p on ci.id_producto = p.id_producto
                inner join usuario u on ci.id_usuario = u.id_usuario
                where ci.id_usuario = ?;

                """;

        try (Connection conn = this.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);){
            ps.setInt(1,idUsuario);

            try (ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    listadoCarritoDTO l = new listadoCarritoDTO();
                    l.setIdItem(rs.getInt(1));
                    l.setIdProducto(rs.getInt(2));
                    l.setNombreProducto(rs.getString(3));
                    l.setNombreUsuario(rs.getString(4));
                    l.setPrecioUnit(rs.getDouble(5));
                    l.setCantidad(rs.getInt(6));
                    l.setSubtotal(rs.getDouble(7));
                    lista.add(l);
                }
            }
        }catch (SQLException ex){
            ex.printStackTrace();
        }

        return lista;
    }


    public boolean anhadirCarrito (int idUsuario, int idProducto) {
        String sql = """
                    insert into carrito_item (id_usuario,id_producto,cantidad) 
                    values (?,?,1)
                    on duplicate key update cantidad=cantidad+1;
                    
                   
                    """;

        try (Connection conn = this.getConnection();
        PreparedStatement ps = conn.prepareStatement(sql);){
            ps.setInt(1,idUsuario);
            ps.setInt(2,idProducto);
            ps.executeUpdate();
            return true;
        }catch (SQLException ex){
            ex.printStackTrace();
            return false;
        }
    }




}
