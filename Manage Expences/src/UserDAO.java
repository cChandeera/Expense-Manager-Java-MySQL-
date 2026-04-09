

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {
    
    private Connection connection;
    
    
    
    public UserDAO() throws SQLException{
        connection = DBConnection.getConnection();
    }
    
    //create user
    public int insertUser(User user){
        
        try{
            String sql = "INSERT INTO manager (amount, category, type, description) VALUES (?,?,?,?)";
            
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, user.getAmount());
            stmt.setString(2, user.getCategory());
            stmt.setString(3, user.getType());
            stmt.setString(4, user.getDescription());
            
            stmt.executeUpdate();
            return 1;
            
        }catch (SQLException e){
            return 0;
        }
    }
    
    //select/read user
    public List<User> getUsers(){
     List<User> manager =  new ArrayList<>();   
        try{
            String sql = "SELECT * FROM manager";
            
            PreparedStatement stmt = connection.prepareStatement(sql);
            
            ResultSet rs = stmt.executeQuery();
            
            while(rs.next()){
                int id = rs.getInt("T_id");
                int Amount = rs.getInt("amount");
                String Catogery = rs.getString("category");
                String Type = rs.getString("type");
                String Description = rs.getString("description");
                
                manager.add(new User(id, Amount, Catogery, Type, Description));
            }
            
        }catch (SQLException e){
            e.printStackTrace();
        }   
        return manager;
    }
    
    //Update User
     public int updateUser(User user){
        
        try{
            String sql = "UPDATE manager SET amount=?, category=?, type=?, description=? WHERE T_id=?";
            
            PreparedStatement stmt = connection.prepareStatement(sql);

            stmt.setInt(1, user.getAmount());
            stmt.setString(2, user.getCategory());
            stmt.setString(3, user.getType());
            stmt.setString(4, user.getDescription());
            stmt.setInt(5, user.getId());
            
            stmt.executeUpdate();
            return 1;
            
        }catch (SQLException e){
            return 0;
        }
    }
     
    //Delete User 
     public void deleteUser(int id){
        
        try{
            String sql = "DELETE FROM manager WHERE T_id=?";
            
            PreparedStatement stmt = connection.prepareStatement(sql);
            stmt.setInt(1, id);
            stmt.executeUpdate();
           
            
        }catch (SQLException e){
          e.printStackTrace();
        }
    }
     

}
