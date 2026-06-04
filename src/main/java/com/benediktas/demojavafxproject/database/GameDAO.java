package com.benediktas.demojavafxproject.database;

import com.benediktas.demojavafxproject.models.Game;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GameDAO {
    public int create(Game game){
        String sql = "INSERT INTO games (title, platform, type, description) VALUES (?,?,?,?)";

        try(Connection connection = DatabaseConfig.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            statement.setString(1, game.getTitle());
            statement.setString(2, game.getPlatform());
            statement.setString(3, game.getType());
            statement.setString(4, game.getDescription());
            statement.executeUpdate();

            try(ResultSet keys = statement.getGeneratedKeys()){
                if (keys.next()){
                    return keys.getInt(1);
                }
            }
            throw new RuntimeException("No ID generated");
        }catch (SQLException e){
            throw new RuntimeException("Game not saved", e);
        }
    }

    public List<Game> findAll(){
        String sql = "SELECT id, title, platform, type, description FROM games ORDER BY id";
        List<Game> games = new ArrayList<>();

        try(Connection connection = DatabaseConfig.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery()){

            while(resultSet.next()){
                games.add(new Game(
                        resultSet.getInt("id"),
                        resultSet.getString("title"),
                        resultSet.getString("platform"),
                        resultSet.getString("type"),
                        resultSet.getString("description")
                ));
            }

        }catch (SQLException e){
            throw new RuntimeException("Cannot return data");
        }

        return games;
    }

    public void update(Game game){
        String sql = "UPDATE games SET title = ?, platform = ? ,type = ? , description = ? WHERE id = ?";

        try(Connection connection = DatabaseConfig.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1, game.getTitle());
            statement.setString(2, game.getPlatform());
            statement.setString(3, game.getType());
            statement.setString(4, game.getDescription());

        }catch (SQLException e){
            throw new RuntimeException("Cannot update " + e);
        }
    }

    public void delete(int id){
        String sql = "DELETE FROM games WHERE id = ?";
        try(Connection connection = DatabaseConfig.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setInt(1, id);
        }catch (SQLException e){
            throw  new RuntimeException("Cannot delete" + e);
        }

    }
}
