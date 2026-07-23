package edu.uhub.suma.backend.repository.jdbc;

import edu.uhub.suma.backend.model.User;
import edu.uhub.suma.backend.repository.UserRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JDBCRepository implements UserRepository {
    @Override
    public User findByUsername(String username) {

        String sql = "select * from users where username = ?";
        Connection conn = ConnectionManager.getInstance().getConnection();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, username);
            ResultSet res = pstmt.executeQuery();

            User user = null;
            if(res.next()){
                user = new User(res.getString("username"), res.getString("password"));
                user.setId(res.getLong("id"));
                user.setUid(res.getString("uid"));
            }
            return user;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (conn != null){
                ConnectionManager.getInstance().returnConnection(conn);
            }
        }
    }

    @Override
    public User save(User entity) {
        String sql = "insert into users (uid, username, password) values (?, ?, ?)";
        Connection conn = ConnectionManager.getInstance().getConnection();
        try{
            PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setString(1, entity.getUid());
            pstmt.setString(2, entity.getUsername());
            pstmt.setString(3, entity.getPassword());
            pstmt.executeUpdate();

            ResultSet rs = pstmt.getGeneratedKeys();
            if(rs.next()){
                entity.setId(rs.getLong(1));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        finally {
            if (conn != null){
                ConnectionManager.getInstance().returnConnection(conn);
            }
        }
        return entity;
    }

    @Override
    public User update(User entity) {

        if (entity.getId() == null || entity.getUid() == null){
            return null;
        }

        String sql = "update users set username = ?, password = ? where id = ?";
        Connection conn = ConnectionManager.getInstance().getConnection();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, entity.getUsername());
            pstmt.setString(2, entity.getPassword());
            pstmt.setLong(3, entity.getId());

            pstmt.executeUpdate();
            return entity;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            ConnectionManager.getInstance().returnConnection(conn);
        }
    }

    @Override
    public void delete(User entity) {
        String sql = "delete from users where id = ? and uid = ?";
        Connection conn = ConnectionManager.getInstance().getConnection();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1, entity.getId());
            pstmt.setString(2, entity.getUid());
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            if(conn != null){
                ConnectionManager.getInstance().returnConnection(conn);
            }
        }

    }

    @Override
    public User findById(Long id) {
        String sql = "select * from users where id = ?";
        Connection conn = ConnectionManager.getInstance().getConnection();
        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setLong(1,id);
            ResultSet res = pstmt.executeQuery();

            User user = null;
            if(res.next()){
                user = new User(res.getString("username"), res.getString("password"));
                user.setId( res.getLong("id"));
                user.setUid(res.getString("uid"));

            }
            return user ;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            if (conn != null){
                ConnectionManager.getInstance().returnConnection(conn);
            }
        }

    }

    @Override
    public List<User> findAll() {

        String sql = "select * from users";
        Connection conn = ConnectionManager.getInstance().getConnection();

        try {
            PreparedStatement pstmt = conn.prepareStatement(sql);
            ResultSet res = pstmt.executeQuery();
            List<User> users = new ArrayList<>(res.getFetchSize());
            while(res.next()){
                User user = new User(res.getString("username"), res.getString("password"));
                user.setId(res.getLong("id"));
                user.setUid(res.getString("uid"));
                users.add(user);
            }
            return users;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        finally {
            if(conn != null){
                ConnectionManager.getInstance().returnConnection(conn);
            }
        }
    }
}
