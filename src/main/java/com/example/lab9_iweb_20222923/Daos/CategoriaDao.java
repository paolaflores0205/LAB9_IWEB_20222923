package com.example.lab9_iweb_20222923.Daos;

import com.example.lab9_iweb_20222923.Beans.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class CategoriaDao extends BaseDao{
    public ArrayList<Categoria> listar(){
        ArrayList<Categoria> lista = new ArrayList<>();
        String sql = "select * from categoria";
        try(Connection conn = this.getConnection();
            PreparedStatement ps  = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Categoria cat = new Categoria();
                cat.setIdCategoria(rs.getInt(1));
                cat.setNombre(rs.getString(2));
                cat.setDescripcion(rs.getString(3));
                lista.add(cat);

            }
        }catch(SQLException e){
            e.printStackTrace();
            return null;
        }
        return lista;
    }
}
