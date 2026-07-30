package org.example.game.Database;

import java.net.ConnectException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Repository {
    public static Repository instance;
    public static Repository getInstance() {
        if(instance == null) {
            instance = new Repository();
        }
        return instance;
    }

    public void insertPlayer(String name) {
        String cmd = "INSERT INTO info (name) VALUES (?)";

        try(Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement s = con.prepareStatement(cmd);
            s.setString(1,name);

            s.executeUpdate();

        } catch (SQLException ex) {
            System.out.println("cant insert player in DB.");
        }
    }

    public boolean hasPlayer() {
        String sql = "SELECT 1 FROM info LIMIT 1";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateUsername(String username) {
        String cmd = "UPDATE info SET name = ? WHERE ID = 1";

        try(Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement s = con.prepareStatement(cmd);
            s.setString(1,username);

            s.executeUpdate();
            return true;

        } catch (SQLException ex) {
            System.out.println("cant update your username in DB.");
            return false;
        }
    }

    public String getCurrentUsername() {
        String cmd = "SELECT name FROM info WHERE ID = 1";

        try(Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement s = con.prepareStatement(cmd);

            ResultSet rs = s.executeQuery();
            if(rs.next()) {
                return rs.getString("name");
            }
            return "user123";
        }catch (SQLException ex) {
            System.out.println(ex.getMessage());
            return "user123";
        }
    }

    public void setMaxLevel(int maxLevel) {
        String cmd = "UPDATE info SET maxLevel = ? WHERE ID = 1";

        try(Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement s = con.prepareStatement(cmd);
            s.setInt(1,maxLevel);

            s.executeUpdate();
        } catch (SQLException ex) {
            System.out.println("cant insert player maxLevel in DB.");
        }
    }

    public int getMxLevel() {
        String cmd = "SELECT maxLevel FROM info WHERE ID = 1";

        try(Connection con = DatabaseConnection.getConnection()) {
            PreparedStatement s = con.prepareStatement(cmd);

            ResultSet rs = s.executeQuery();
            if(rs.next()) {
                return rs.getInt("maxLevel");
            }
            return 0;
        } catch (SQLException ex) {
            System.out.println("cant select maxLevel of user.");
            return 0;
        }
    }
}
