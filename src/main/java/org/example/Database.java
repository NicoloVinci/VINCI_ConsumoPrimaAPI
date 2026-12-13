package org.example;

import java.sql.*;

public class Database implements AutoCloseable {
    private static Database instance;
    private final Connection connection;

    private Database() throws SQLException {
        String url = "jdbc:sqlite:database/database.db";
        try {
            java.nio.file.Files.createDirectories(java.nio.file.Paths.get("database"));
            connection = DriverManager.getConnection(url);
            creaTabelle();
        } catch (SQLException | java.io.IOException e) {
            throw new SQLException("Errore nella connessione al database.", e);
        }
        System.out.println("Connected to database");
    }

    private void creaTabelle() throws SQLException {
        String sqlPokemon = """
                
                    CREATE TABLE IF NOT EXISTS pokemon (
                    id INTEGER PRIMARY KEY,
                    name TEXT NOT NULL,
                    type1 TEXT NOT NULL,
                    type2 TEXT
                );
                """;

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sqlPokemon);
        }
    }

    public static Database getInstance() throws SQLException {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public Pokemon selectPokemon(String name) throws SQLException {
        //Controlliamo che il database sia ancora collegato
        checkConnection();

        String query = "SELECT * FROM pokemon WHERE name = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setString(1, name);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new SQLException("Error in query: " + query, e);
        }
        return null;
    }

    public Pokemon selectPokemon(int id) throws SQLException {
        //Controlliamo che il database sia ancora collegato
        checkConnection();

        String query = "SELECT * FROM pokemon WHERE id = ?";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, id);
            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        } catch (SQLException e) {
            throw new SQLException("Error in query: " + query, e);
        }
        return null;
    }

    public boolean insertPokemon(Pokemon pokemon) throws SQLException {
        //Controlliamo che il database sia ancora collegato
        checkConnection();

        String query = "INSERT OR IGNORE INTO pokemon(id, name, type1, type2) VALUES ( ?, ?, ?, ?)";

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, pokemon.id());
            statement.setString(2, pokemon.name());
            statement.setString(3, pokemon.type1());
            statement.setString(4, pokemon.type2());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new SQLException("Error in query: " + query + "\n" + e.getMessage());
        }
        return true;
    }

    private boolean checkConnection() throws SQLException {
        try {
            if (connection == null || !connection.isValid(5)) {
                throw new SQLException("Connection is null or invalid");
            }
        } catch (SQLException e) {
            throw new SQLException("Connection is null or invalid");
        }
        return true;
    }

    private Pokemon mapRow(ResultSet rs) throws SQLException {
        return new Pokemon(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("type1"),
                rs.getString("type2")
        );
    }

    @Override
    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
        instance = null;
    }
}