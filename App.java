import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc=new Scanner(System.in);



        Connection con=null;
                try{
                    con=DriverManager.getConnection("jdbc:mysql://localhost:3306/bank_db", "root", "Nivetha@123");
                    
                }
                catch(Exception e){
                    System.out.println(e.getMessage());
                }




      System.out.println("Welcome to Bank Account Management System.");
        System.out.println("******************************************");
        while(true){
        System.out.println("1. Create Bank Account\n" + 
                        "2. Deposit Money\n" + 
                        "3. Withdraw Money\n" + 
                        "4. View Account Details\n"+
                         "5.View all\n"+
                         "6. Exit");



        System.out.println("Enter your Choice:");
        int ch=sc.nextInt();
        sc.nextLine();


        switch(ch){
            case 1:{
                System.out.println("Enter a name:");
                String n=sc.nextLine();
                System.out.println("Enter a amount");
                double a=sc.nextDouble();
                sc.nextLine();
                System.out.println("Enter a Account Type");
                String t=sc.nextLine();
                Account account=new Account(n,a,t);
                boolean b=false;
        String q="insert into bank(name,balance,type) values(?,?,?)";
        try{
            PreparedStatement ps=con.prepareStatement(q);
            ps.setString(1, account.getAccountHolderName());
            ps.setDouble(2,account.getBalance());
            ps.setString(3, account.getAccountType());
            int r=ps.executeUpdate();
            if(r>0){
                System.out.println("inserted successfully...");
            }
            else{
                System.out.println("Not inserted...");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
             break;
                
            }
            case 2:{
                System.out.println("Enter a ID to deposit");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter a amount to deposit");
                double a=sc.nextDouble();
                sc.nextLine();
               
         String q="update bank set balance=balance+ ? where account_id=?";
         boolean b=false;
        try{
            PreparedStatement ps=con.prepareStatement(q);
            ps.setDouble(1,a);
            ps.setInt(2, id);
            int r=ps.executeUpdate();
            if(r>0){
                System.out.println("updated successfully...");
            }
            else{
                System.out.println("Not updated...");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }

                break;

            }
            case 3:{
                System.out.println("Enter a ID to withdraw");
                int id=sc.nextInt();
                sc.nextLine();
                System.out.println("Enter a amount to withdraw");
                double a=sc.nextDouble();
                sc.nextLine();
                
         String q="update bank set balance=balance -? where account_id=?";
         
        try{
            PreparedStatement ps=con.prepareStatement(q);
            ps.setDouble(1,a);
            ps.setInt(2, id);
            int r=ps.executeUpdate();
            if(r>0){
                System.out.println("withdraw successfull...");
            }
            else{
                System.out.println("withdraw cancel..");
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
                break;

            }
            case 4:{
                System.out.println("Account id to view:");
                int id=sc.nextInt();
                 String q="select * from bank where account_id=?";
                  Account a=null;
        try{
            PreparedStatement ps=con.prepareStatement(q);
            ps.setInt(1, id);
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                 a=new Account(rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getString(4));
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
                a.display();
                break;

            }
            case 5:{
                
                 String q="select * from bank ";
                 List<Account> l=new ArrayList();
                  Account a=null;
        try{
            PreparedStatement ps=con.prepareStatement(q);
            
            ResultSet rs=ps.executeQuery();
            while(rs.next()){
                 l.add(new Account(rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getString(4)));
            }
            for(Account a1:l){
                 a1.display();
            }
        }
        catch(Exception e){
            System.out.println(e.getMessage());
        }
                a.display();
                break;

            }
            case 6:{
                System.exit(1);

            }
            default:{
                System.out.println("invalid option");

            }
        }
    }
    }
}
