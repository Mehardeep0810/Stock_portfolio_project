package services;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Stock;
import model.User;

public class FileService {

    // JDBC connection details - change credentials if needed
    private static final String URL = "jdbc:mysql://localhost:3306/portfolio_db?useSSL=false&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASSWORD = "12345";

    private Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    // Create database tables if they don't exist
    public void initDatabase() {
        try (Connection con = getConnection(); Statement stmt = con.createStatement()) {
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (" +
                    "username VARCHAR(50) PRIMARY KEY," +
                    "password VARCHAR(50)," +
                    "name VARCHAR(100)," +
                    "address VARCHAR(200)," +
                    "phone VARCHAR(20)," +
                    "email VARCHAR(100))");

            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS stocks (" +
                    "id INT AUTO_INCREMENT PRIMARY KEY," +
                    "username VARCHAR(50)," +
                    "stockName VARCHAR(50)," +
                    "quantity INT," +
                    "buyPrice DOUBLE," +
                    "currentPrice DOUBLE," +
                    "alertPrice DOUBLE," +
                    "FOREIGN KEY (username) REFERENCES users(username) ON DELETE CASCADE)");

            System.out.println("Database initialized successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean registerUser(String username, String password, String name,
                                String address, String phone, String email) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO users(username, password, name, address, phone, email) VALUES (?, ?, ?, ?, ?, ?)");
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, name);
            ps.setString(4, address);
            ps.setString(5, phone);
            ps.setString(6, email);
            ps.executeUpdate();
            return true;
        } catch (SQLIntegrityConstraintViolationException e) {
            System.out.println("Username already exists.");
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public User login(String username, String password) {
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM users WHERE username=? AND password=?");
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                    rs.getString("username"),
                    rs.getString("password"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("phone"),
                    rs.getString("email")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void savePortfolio(String username, List<Stock> stocks) {
        try (Connection con = getConnection()) {
            PreparedStatement del = con.prepareStatement("DELETE FROM stocks WHERE username=?");
            del.setString(1, username);
            del.executeUpdate();

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO stocks(username, stockName, quantity, buyPrice, currentPrice, alertPrice) VALUES (?, ?, ?, ?, ?, ?)");
            for (Stock s : stocks) {
                ps.setString(1, username);
                ps.setString(2, s.getStockName());
                ps.setInt(3, s.getQuantity());
                ps.setDouble(4, s.getBuyPrice());
                ps.setDouble(5, s.getCurrentPrice());
                ps.setDouble(6, s.getAlertPrice());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Stock> loadPortfolio(String username) {
        List<Stock> list = new ArrayList<>();
        try (Connection con = getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM stocks WHERE username=?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new Stock(
                    rs.getString("stockName"),
                    rs.getInt("quantity"),
                    rs.getDouble("buyPrice"),
                    rs.getDouble("currentPrice"),
                    rs.getDouble("alertPrice")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
