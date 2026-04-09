

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.List;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;


public class Manager extends javax.swing.JFrame {

//To track the select user for update and delete
    private int selectedUserId = -1;
    
    public Manager() throws SQLException {
        initComponents();
        loadUserData();
        calculateTotals();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        amount = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        category = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        type = new javax.swing.JTextField();
        description = new javax.swing.JTextField();
        incom = new javax.swing.JTextField();
        expences = new javax.swing.JTextField();
        total = new javax.swing.JTextField();
        Deletebtn = new javax.swing.JButton();
        Updatebtn = new javax.swing.JButton();
        Addbtn = new javax.swing.JButton();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setLocation(new java.awt.Point(0, 0));
        setPreferredSize(new java.awt.Dimension(850, 500));

        jPanel1.setBackground(new java.awt.Color(255, 165, 86));
        jPanel1.setPreferredSize(new java.awt.Dimension(850, 350));
        jPanel1.setLayout(null);

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setText("Amount (Rs.)");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(40, 80, 110, 20);

        amount.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        amount.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                amountActionPerformed(evt);
            }
        });
        jPanel1.add(amount);
        amount.setBounds(160, 70, 181, 31);

        jLabel9.setFont(new java.awt.Font("Segoe UI Black", 1, 24)); // NOI18N
        jLabel9.setText("Money Tracker");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(340, 0, 202, 55);

        category.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        category.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoryActionPerformed(evt);
            }
        });
        jPanel1.add(category);
        category.setBounds(160, 130, 181, 31);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("Category");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(40, 140, 69, 20);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setText("Type(in or ex)");
        jPanel1.add(jLabel6);
        jLabel6.setBounds(40, 200, 100, 20);

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Description");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(40, 260, 85, 20);

        type.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        type.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                typeActionPerformed(evt);
            }
        });
        jPanel1.add(type);
        type.setBounds(160, 190, 181, 31);

        description.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        description.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                descriptionActionPerformed(evt);
            }
        });
        jPanel1.add(description);
        description.setBounds(160, 250, 181, 31);

        incom.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jPanel1.add(incom);
        incom.setBounds(380, 120, 121, 68);

        expences.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jPanel1.add(expences);
        expences.setBounds(540, 120, 121, 68);

        total.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jPanel1.add(total);
        total.setBounds(700, 120, 121, 68);

        Deletebtn.setBackground(new java.awt.Color(255, 51, 51));
        Deletebtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Deletebtn.setForeground(new java.awt.Color(204, 255, 255));
        Deletebtn.setText("DELETE");
        Deletebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Deletebtn);
        Deletebtn.setBounds(560, 230, 90, 31);

        Updatebtn.setBackground(new java.awt.Color(0, 222, 8));
        Updatebtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Updatebtn.setForeground(new java.awt.Color(204, 255, 255));
        Updatebtn.setText("UPDATE");
        Updatebtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatebtnActionPerformed(evt);
            }
        });
        jPanel1.add(Updatebtn);
        Updatebtn.setBounds(680, 230, 90, 31);

        Addbtn.setBackground(new java.awt.Color(0, 0, 255));
        Addbtn.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        Addbtn.setForeground(new java.awt.Color(204, 255, 255));
        Addbtn.setText("ADD");
        Addbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddbtnActionPerformed(evt);
            }
        });
        jPanel1.add(Addbtn);
        Addbtn.setBounds(440, 230, 80, 31);

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setText("TOTAL (Rs.)");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(700, 100, 120, 20);

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setText("INCOME (Rs.)");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(380, 100, 120, 20);

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setText("EXPENCES (Rs.)");
        jPanel1.add(jLabel13);
        jLabel13.setBounds(540, 100, 120, 20);

        Table.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4", "Title 5"
            }
        ));
        Table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 850, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(jScrollPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 292, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void typeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_typeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_typeActionPerformed

    private void categoryActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoryActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_categoryActionPerformed

    private void amountActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_amountActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_amountActionPerformed

    private void descriptionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_descriptionActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_descriptionActionPerformed

    private void loadUserData() throws SQLException{
        UserDAO userDAO = new UserDAO();
        List<User> manager = userDAO.getUsers();
        
        String [][] data = new String[manager.size()][5];
        int in =0,out = 0;
        for(int i=0;i < manager.size(); i++){
            
         //   if(type.getText()== "incom"){
         //   in = in + manager.get(i).getAmount(); //calculation
         //   }else{
         //   out = out - manager.get(i).getAmount();
         //   }
            
            data[i][0] = String.valueOf(manager.get(i).getId());
            data[i][1] = String.valueOf(manager.get(i).getAmount());
            data[i][2] = manager.get(i).getCategory();
            data[i][3] = manager.get(i).getType();
            data[i][4] = manager.get(i).getDescription();
        }
        String[] columName = {"T_id","Amount","Category","Type","Description"};
        Table.setModel(new javax.swing.table.DefaultTableModel(data, columName));
        
      //  String IN = String.valueOf(in);
       // incom.setText(IN);
        
       // String OUT = String.valueOf(out);
       // expences.setText(OUT);
    }
    
    private void clearForm(){
        amount.setText("");
        category.setText("");
        type.setText("");
        description.setText("");
    }
    
    private void AddbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddbtnActionPerformed
        //System.out.println("OKEY");
        
        String amut = amount.getText();
        int Amt = Integer.parseInt(amut);
        
        String cato = category.getText();
        String typ = type.getText();
        String des = description.getText();
        
        if(cato.isEmpty() || typ.isEmpty() || amut.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill all ","Input Error",JOptionPane.ERROR_MESSAGE);
        }else{
        
            User newUser = new User(0, Amt, cato, typ, des);
            UserDAO userDAO;
            try {

                userDAO = new UserDAO();
                int res = userDAO.insertUser(newUser);

                if(res == 1){
                    JOptionPane.showMessageDialog(this, "USER Create successful","SUCCESSFUL",JOptionPane.INFORMATION_MESSAGE);
                    this.clearForm();
                    loadUserData();
                    calculateTotals();
                }else{
                    JOptionPane.showMessageDialog(this, "ERROR occured while inserting","Error",JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException ex) {
                //Logger.getLogger(Manager.class.getName()).log(Level.SEVERE, null, ex);
                JOptionPane.showMessageDialog(this, "ERROR occured while inserting","Error",JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_AddbtnActionPerformed

    private void UpdatebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdatebtnActionPerformed
       
        String amut = amount.getText();
        int Amt = Integer.parseInt(amut);
        
        String cato = category.getText();
        String typ = type.getText();
        String des = description.getText();
        
        if(cato.isEmpty() || typ.isEmpty() || amut.isEmpty()){
            JOptionPane.showMessageDialog(this, "Please fill all ","Input Error",JOptionPane.ERROR_MESSAGE);
        }else{
        
            if(selectedUserId != -1){
                    User updateUser = new User(selectedUserId, Amt, cato, typ, des);
                    UserDAO userDAO;
                    try {

                        userDAO = new UserDAO();
                        int res = userDAO.updateUser(updateUser);

                        if(res == 1){
                            JOptionPane.showMessageDialog(this, "USER Updated Successful","SUCCESSFUL",JOptionPane.INFORMATION_MESSAGE);
                            this.clearForm();
                            loadUserData();
                            selectedUserId = -1;
                            calculateTotals();
                        }else{
                            JOptionPane.showMessageDialog(this, "ERROR occured while updating","Error",JOptionPane.ERROR_MESSAGE);
                        }

                    } catch (SQLException ex) {
                        //Logger.getLogger(Manager.class.getName()).log(Level.SEVERE, null, ex);
                        JOptionPane.showMessageDialog(this, "ERROR occured while updating","Error",JOptionPane.ERROR_MESSAGE);
                    }
            }else{
                    JOptionPane.showMessageDialog(this, "No user Selected for update","Error",JOptionPane.ERROR_MESSAGE);
            }
   
        }
    }//GEN-LAST:event_UpdatebtnActionPerformed
        // set data to text field from the table when it selected
    private void TableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableMouseClicked
        
        int selectedRow = Table.getSelectedRow();
        if(selectedRow != -1){
            selectedUserId = Integer.parseInt(Table.getValueAt(selectedRow, 0).toString());
            
            amount.setText(Table.getValueAt(selectedRow, 1).toString());
            category.setText(Table.getValueAt(selectedRow, 2).toString());
            type.setText(Table.getValueAt(selectedRow, 3).toString());
            description.setText(Table.getValueAt(selectedRow, 4).toString());
        }
    }//GEN-LAST:event_TableMouseClicked
 
// DELETE user data
    private void DeletebtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeletebtnActionPerformed
       
        if(selectedUserId != -1){
            int confirmation = JOptionPane.showConfirmDialog(this, "Are your sure you want to DELETE this User","Confirm deletion",JOptionPane.YES_NO_OPTION);
                    if(confirmation == JOptionPane.YES_NO_OPTION){
                        UserDAO userDao;
                        try{
                            userDao = new UserDAO();
                            userDao.deleteUser(selectedUserId);
                            JOptionPane.showMessageDialog(this, "USER Delete successful","SUCCESSFUL",JOptionPane.INFORMATION_MESSAGE);
                            this.clearForm();
                            loadUserData();
                            calculateTotals();
                        }catch(SQLException ex){
                            JOptionPane.showMessageDialog(this, "ERROR occured while Deleting","Error",JOptionPane.ERROR_MESSAGE);
                        }
                    }else{
                             JOptionPane.showMessageDialog(this, "No user Selected for update","Error",JOptionPane.ERROR_MESSAGE);
                    }
        }
}   
       
    //Calculate the INCOME/EXPENS/TOTAL
    public void calculateTotals(){
        int totalIncome = 0;
        int totalExpense = 0;
        int balance = 0;
            try {
                Connection connection = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/java_user_database", "root", "");

                // ---- Income Total ----
                PreparedStatement psIncome = connection.prepareStatement(
                        "SELECT IFNULL(SUM(amount),0) FROM manager WHERE type='incom'");
                ResultSet rsIncome = psIncome.executeQuery();

                //int totalIncome = 0;
                if (rsIncome.next()) {
                    totalIncome = rsIncome.getInt(1);
                    incom.setText(String.valueOf(totalIncome));
                }

                //  Expense Total 
                PreparedStatement psExpense = connection.prepareStatement(
                        "SELECT IFNULL(SUM(amount),0) FROM manager WHERE type='ex'");
                ResultSet rsExpense = psExpense.executeQuery();

                //int totalExpense = 0;
                if (rsExpense.next()) {
                    totalExpense = rsExpense.getInt(1);
                    expences.setText(String.valueOf(totalExpense));
                }

                // Final Balance
                    balance = totalIncome - totalExpense;
                    total.setText(String.valueOf(balance));

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e);
            }
     

 //incom.setText(String.valueOf(totalIncome));
 //expences.setText(String.valueOf(totalExpense)); 
 //total.setText(String.valueOf(balance));

    }//GEN-LAST:event_DeletebtnActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Manager.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Manager.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Manager.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Manager.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    //i put the try catch
                    new Manager().setVisible(true);
                } catch (SQLException ex) {
                    Logger.getLogger(Manager.class.getName()).log(Level.SEVERE, null, ex);
                }
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Addbtn;
    private javax.swing.JButton Deletebtn;
    private javax.swing.JTable Table;
    private javax.swing.JButton Updatebtn;
    private javax.swing.JTextField amount;
    private javax.swing.JTextField category;
    private javax.swing.JTextField description;
    private javax.swing.JTextField expences;
    private javax.swing.JTextField incom;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField total;
    private javax.swing.JTextField type;
    // End of variables declaration//GEN-END:variables
}
