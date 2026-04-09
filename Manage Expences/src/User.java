
public class User {
    
    private int id;
    private int amount;
    private String category;
    private String type;
    private String description;
    
    public User(int id, int amount, String category, String type, String description){
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.type = type;
        this.description = description;
    }

    User(int id, String Amount, String Catogery, String Type, String Description) {
         // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    

    
}
