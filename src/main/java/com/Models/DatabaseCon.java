package com.Models;
import java.sql.*;
import java.time.LocalDate;

public class DatabaseCon {

    private static final String Database_name="bms";
    private static final String URL="jdbc:mysql://localhost:3308/"+ Database_name;
    private static final String USER="root";
    private static final String PASSWORD="Root@gmail.com";

    public static Connection getCon(){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            return DriverManager.getConnection(URL,USER,PASSWORD);

        } catch (Exception e) {
            System.out.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

//    Client Section

    public ResultSet getClientData(String pAddress,String password){
        ResultSet resultSet =null;
        String sql ="Select *from clients where PayeeAddress=? and  Password=?";
        try{
            PreparedStatement preparedStatement = getCon().prepareStatement(sql);
            preparedStatement.setString(1,pAddress);
            preparedStatement.setString(2,password);
            resultSet = preparedStatement.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return resultSet;
    }

public ResultSet getTransactions(String pAddress,int limit){
        ResultSet resultSet = null;
        try{
            String sql;
            if (limit > 0){
                sql = "SELECT * FROM transactions WHERE Sender=? OR Receiver=? LIMIT ?";
            }else{
                sql = "SELECT * FROM transactions WHERE Sender=? OR Receiver=?";
            }
            PreparedStatement ps = getCon().prepareStatement(sql);
            ps.setString(1,pAddress);
            ps.setString(2,pAddress);
            if (limit>0){
                ps.setInt(3,limit);
            }
            resultSet = ps.executeQuery();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return resultSet;
}
// Send Money section

    public double getSavingsAccountBalance(String pAddress){
        String sql = "SELECT Balance FROM savingaccount WHERE Owner = ?";

        try(Connection conn = this.getCon();
            PreparedStatement statement = conn.prepareStatement(sql))
        {
            statement.setString(1,pAddress);
            try(ResultSet resultSet = statement.executeQuery()){
                if (resultSet.next()){
                    return resultSet.getDouble("Balance");
                }else {
                    throw new IllegalArgumentException("Account not found for:"+ pAddress);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

public void newTransaction(String sender, String receiver,double amount,String message){
        String sql = "INSERT INTO transactions(Sender,Receiver, Amount,Date,Message) VALUES (?,?,?,?,?)";

        try(Connection conn = this.getCon(); PreparedStatement st = conn.prepareStatement(sql)){

            st.setString(1, sender);
            st.setString(2, receiver);
            st.setDouble(3, amount);
            st.setDate(4, java.sql.Date.valueOf(LocalDate.now()));
            st.setString(5, message);

            st.executeUpdate();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

}



// Send Money

    public void updateBalance(String pAddress, double amount, String operation) {
        String selectSQL = "SELECT Balance FROM savingaccount WHERE Owner = ?";
        String updateSQL = "UPDATE savingaccount SET Balance = ? WHERE Owner = ?";

        try (Connection conn = this.getCon();
             PreparedStatement selectStmt = conn.prepareStatement(selectSQL);
             PreparedStatement updateStmt = conn.prepareStatement(updateSQL)) {

            selectStmt.setString(1, pAddress);
            try (ResultSet rs = selectStmt.executeQuery()) {
                if (rs.next()) {
                    double currentBalance = rs.getDouble("Balance");
                    double newBalance;

                    if ("ADD".equals(operation)) {
                        newBalance = currentBalance + amount;
                    } else {
                        if (currentBalance >= amount) {
                            newBalance = currentBalance - amount;
                        } else {
                            throw new IllegalArgumentException("Insufficient funds");
                        }
                    }
                    updateStmt.setDouble(1, newBalance);
                    updateStmt.setString(2, pAddress);
                    updateStmt.executeUpdate();
                } else {
                    throw new IllegalArgumentException("Account not found");
                }
            }
        } catch (SQLException e) {
            // Proper error handling and logging
            throw new RuntimeException("Database error occurred", e);
        }
    }


//    Admin Section

    public ResultSet getAdminData(String userName,String password){
        ResultSet resultSet =null;
        String sql ="Select *from admin where Name=? and  password=?";
        try{
            PreparedStatement preparedStatement = getCon().prepareStatement(sql);
            preparedStatement.setString(1,userName);
            preparedStatement.setString(2,password);
            resultSet = preparedStatement.executeQuery();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return resultSet;
    }

    public  void createClient(String fName,String lName, String pAddress, String password, LocalDate date){
        String sql = "Insert into clients(FirstName, LastName, PayeeAddress, Password, Date) values(?,?,?,?,?)";
        try(Connection con = DatabaseCon.getCon()){

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,fName);
            ps.setString(2,lName);
            ps.setString(3,pAddress);
            ps.setString(4,password);
            ps.setDate(5,java.sql.Date.valueOf(date));

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public  void createCheckingAccount(String owner,String number, double tLimit, double balance){
        String sql = "Insert into checkingaccounts(Owner, AccountNumber, TransactionLimit, Balance) values(?,?,?,?)";
        try(Connection con = DatabaseCon.getCon()){

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,owner);
            ps.setString(2,number);
            ps.setDouble(3,tLimit);
            ps.setDouble(4,balance);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void createSavingAccount(String owner,String number, double wLimit, double balance){
        String sql = "Insert into savingaccount(Owner, AccountNumber, WithdrawalLimit, Balance) values(?,?,?,?)";
        try(Connection con = DatabaseCon.getCon()){

            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,owner);
            ps.setString(2,number);
            ps.setDouble(3,wLimit);
            ps.setDouble(4,balance);

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }


    public int getLastClientID(){
        int id=0;
        String sql = "Select ID From clients order by ID DESC limit 1";
        try {
            PreparedStatement ps = getCon().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()){
                id = rs.getInt("id");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return id;
    }

    public ResultSet getAllClientData(){
        Statement statement;
        ResultSet resultSet = null;
        String allData = "SELECT * FROM clients;";

        try {
            statement = getCon().createStatement();
            resultSet = statement.executeQuery(allData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return resultSet;
    }


    public ResultSet getCheckingAccountData(String pAddress){
        Statement statement;
        ResultSet resultSet = null;
        String allData = "SELECT * FROM checkingaccounts where Owner ='"+pAddress+"';";

        try {
            statement = getCon().createStatement();
            resultSet = statement.executeQuery(allData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return resultSet;
    }

    public ResultSet getSavingAccountData(String pAddress){
        Statement statement;
        ResultSet resultSet = null;
        String allData = "SELECT * FROM savingaccount where Owner ='"+pAddress+"';";

        try {
            statement = getCon().createStatement();
            resultSet = statement.executeQuery(allData);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return resultSet;
    }

// Deposit Section

    public ResultSet searchClient(String pAddress){
        Statement statement;
        ResultSet resultSet = null;
        String search = "SELECT *FROM clients WHERE PayeeAddress ='"+pAddress+"'";
        try {
            statement = this.getCon().createStatement();
            resultSet = statement.executeQuery(search);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return resultSet;
    }

    public void depositSaving(String pAddress,double amount){
        String deposit = "UPDATE savingaccount SET Balance=? WHERE Owner = ?";

        try(PreparedStatement statement = this.getCon().prepareStatement(deposit))
        {
            statement.setDouble(1,amount);
            statement.setString(2,pAddress);
            statement.executeUpdate();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    public static boolean updateProfileTable(
            String oldPayee,
            String firstName,
            String lastName,
            String newPayee,
            String imageName
    ){

        Connection conn = null;
        PreparedStatement stmt = null;
        try {
            conn = getCon();

            String sqlClient ="UPDATE clients SET FirstName = ?, LastName = ?, PayeeAddress = ?, ImageName = ? WHERE PayeeAddress = ?";
            stmt = conn.prepareStatement(sqlClient);

            stmt.setString(1,firstName);
            stmt.setString(2,lastName);
            stmt.setString(3,newPayee);
            stmt.setString(4,imageName);
            stmt.setString(5,oldPayee);
            stmt.executeUpdate();

            return true;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }finally {
            try {
                if (stmt != null) stmt.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }





    }



}
