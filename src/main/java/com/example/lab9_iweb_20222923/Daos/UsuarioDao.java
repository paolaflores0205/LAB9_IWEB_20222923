package com.example.lab9_iweb_20222923.Daos;

import com.example.lab9_iweb_20222923.Beans.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDao extends BaseDao{
    public Usuario validarUsuario (String correo, String password){
        String sql = """
                select u.id_usuario,
                    u.nombres,
                    u.apellidos,
                    u.email,
                    u.password_hash,
                    u.estado
                from usuario u
                where u.email = ? and  u.password_hash = sha2(?,256);
                """;

        Usuario usuario = null;

        try(Connection conn = this.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setString(1, correo);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    usuario = new Usuario();
                    usuario.setIdUsuario(rs.getInt(1));
                    usuario.setNombres(rs.getString(2));
                    usuario.setApellidos(rs.getString(3));
                    usuario.setEmail(rs.getString(4));
                    usuario.setPassword_hash(rs.getString(5));
                    usuario.setEstado(rs.getString(6));
                }
            }

        }catch (SQLException e){
            e.printStackTrace();
            return null;
        }
        return usuario;
    }
}
