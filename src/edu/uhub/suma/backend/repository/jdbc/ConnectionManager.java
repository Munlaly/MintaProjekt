package edu.uhub.suma.backend.repository.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;

public class ConnectionManager {
    private static ConnectionManager instance;

    private List<Connection> pool;
    private ConnectionManager(){
        this.pool = new LinkedList<>();
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }

        for (int i = 0; i < 10; ++i){
            try {
                pool.add(DriverManager.getConnection("jdbc:sqlite:suma_database.sqlite"));
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public static synchronized ConnectionManager getInstance(){
        if (instance == null){
            instance = new ConnectionManager();
        }

        return instance;
    }

    public Connection getConnection(){
        if (!pool.isEmpty()) {
            return pool.removeLast();
        }
        return null;
    }

    public void returnConnection(Connection connection){
        if (pool.size() < 10){
            pool.add(connection);
        }
    }


}
