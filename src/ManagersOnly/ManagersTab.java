package ManagersOnly;

import config.config;
import java.util.Scanner;

public class ManagersTab {
    
    public static void view_user() {
        String votersQuery = "SELECT * FROM tbl_users";
        String[] votersHeaders = {"ID", "Name", "User Type", "Phone Number", "Email", "Address", "Date Added"};
        String[] votersColumns = {"u_id", "u_name", "u_type", "u_phone", "email", "address", "u_date"};
        config conf= new config();
        conf.view_user(votersQuery, votersHeaders, votersColumns);
    }
    
    public void ManagersTab(){
        config conf = new config();
        Scanner input = new Scanner(System.in);
        int e_opt, option2;
        double s_fee;
        String u_name, u_type, u_phone, email, address, u_date, appliance, s_desc;
        
        do{
            System.out.println(" ");
            System.out.println("Home Applience Repair Request Record");
            System.out.println("1. Users");
            System.out.println("2. Repair Type");
            System.out.println("3. Request Report");
            System.out.println("4. Exit");
            System.out.print("Enter Option: ");
            e_opt = input.nextInt();

            switch(e_opt){

                case 1:
                    System.out.println("-----Users-----");
                    System.out.println("1. Add User");
                    System.out.println("2. View User");
                    System.out.println("3. Update User");
                    System.out.println("4. Remove User");
                    System.out.print("Enter Option: ");
                    option2=input.nextInt();
                    switch(option2){
                        case 1:
                            System.out.println("-----Add User-----");
                            System.out.print("Enter Full Name(Last Name, First Name, Middle Name): ");
                            u_name=input.next();
                            System.out.print("Enter User Type(Client / Employee): ");
                            u_type=input.next();
                            System.out.print("Enter Phone Number: ");
                            u_phone=input.next();
                            System.out.print("Enter E-Mail: ");
                            email=input.next();
                            System.out.print("Enter Address: ");
                            address=input.next();
                            System.out.print("Enter Date(MM/DD/YY): ");
                            u_date=input.next();
                            //config dbConfig=new config();
                            String sql = "INSERT INTO tbl_users (u_name, u_type, u_phone, email, address, u_date) VALUES (?, ?, ?, ?, ?, ?)";
                            conf.addRecord(sql, u_name, u_type, u_phone, email, address, u_date);
                            //conf.updateRecord(sqlUpdate, id, fname, lname);
                        break;
                        
                        case 2:
                            System.out.println("-----View Users-----");
                            view_user();
                            
                        break;
                        
                        case 3:
                            // --- UPDATE USERS SECTION ---
                            boolean updating = true;
                            while (updating) {
                                System.out.println("-----Update Users-----");
                                view_user();

                                int id;

                                // --- Added validation loop for existing ID ---
                                while (true) {
                                    System.out.print("Enter ID to Update: ");
                                    try {
                                        id = input.nextInt();

                                        // check if ID exists
                                        String checkQuery = "SELECT COUNT(*) FROM tbl_users WHERE u_id = ?";
                                        int count = conf.getRecordCount(checkQuery, id);
                                        if (count == 0) {
                                            System.out.println("User ID not found. Please try again.");
                                            continue; // back to entering ID
                                        }
                                        break; // valid ID found, exit loop

                                    } catch (Exception e) {
                                        System.out.println("Invalid input! Please enter a valid numeric ID.");
                                        input.nextLine(); // clear wrong input
                                    }
                                }

                                System.out.println("1. Update Name");
                                System.out.println("2. Update Role");
                                System.out.println("3. Update Contacts");
                                System.out.println("4. Update Email");
                                System.out.println("5. Update Address");
                                System.out.println("6. Update Date (MM/DD/YY)");
                                System.out.println("0. Cancel and Return to Home");
                                System.out.print("Enter Option: ");

                                int option3;
                                try {
                                    option3 = input.nextInt();
                                } catch (Exception e) {
                                    System.out.println("Invalid input! Please enter a number.");
                                    input.nextLine();
                                    continue; // return to Update Users menu
                                }

                                switch (option3) {
                                    case 1:
                                        System.out.print("Enter New Name: ");
                                        String name = input.next();
                                        sql = "UPDATE tbl_users SET u_name = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, name, id);
                                        System.out.println("User name updated successfully!");
                                        updating = false;
                                        break;
                                        
                                    case 2:
                                        System.out.print("Enter New Role: ");
                                        String type = input.next();
                                        sql="UPDATE tbl_users SET u_type = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, type, id);
                                        System.out.println("User role updated successfully!");
                                        updating = false;
                                        break;

                                    case 3:
                                        System.out.print("Enter New Contacts: ");
                                        String contact = input.next();
                                        sql = "UPDATE tbl_users SET u_phone = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, contact, id);
                                        System.out.println("User contact updated successfully!");
                                        updating = false;
                                        break;

                                    case 4:
                                        System.out.print("Enter New Email: ");
                                        String e_mail = input.next();
                                        sql = "UPDATE tbl_users SET email = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, e_mail, id);
                                        System.out.println("User email updated successfully!");
                                        updating = false;
                                        break;

                                    case 5:
                                        System.out.print("Enter New Address: ");
                                        String addr = input.next();
                                        sql = "UPDATE tbl_users SET address = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, addr, id);
                                        System.out.println("User address updated successfully!");
                                        updating = false;
                                        break;

                                    case 6:
                                        System.out.print("Enter Updated Date (MM/DD/YY): ");
                                        String up_date = input.next();
                                        sql = "UPDATE tbl_users SET u_date = ? WHERE u_id = ?";
                                        conf.updateRecord(sql, up_date, id);
                                        System.out.println("User date updated successfully!");
                                        updating = false;
                                        break;

                                    case 0:
                                        System.out.println("Returning to Home Menu...");
                                        updating = false;
                                        break;

                                    default:
                                        System.out.println("Invalid Selection! Try Again.");
                                        break;
                                }
                            }
                        break;
                        
                        case 4:
                            System.out.println("-----Remove Users-----");
                            view_user();
                            config dbConfig = new config();
                            System.out.print("Enter ID to Delete: ");
                            int del_id = input.nextInt();
                            // SQL Delete statement to delete a student by their ID
                            String sqlDelete = "DELETE FROM tbl_users WHERE u_id = ?";
                            dbConfig.deleteRecord(sqlDelete, del_id);
                            
                        break;
                    }
                break;

                case 2:

                    System.out.println("-----Services-----");
                    System.out.print("Enter Applience: ");
                    appliance=input.next();
                    System.out.print("Enter Repair Details: ");
                    s_desc=input.next();
                    System.out.print("Enter Service Fee: ");
                    s_fee=input.nextDouble();
                    //config dbConfig=new config();
                    //String sqlUpdate = "UPDATE student SET s_id=?, s_fname=?, s_lname=? WHERE s_id=1001";
                    //dbConfig.updateRecord(sqlUpdate, id, fname, lname);
                break;

                case 3:

                    System.out.println("-----Request Report-----");
                    System.out.println("Placeholder");
                    
                break;

                case 4:
                    
                    System.out.println("Closing Program...");
                    System.out.println("Thank You and Good Work Today!");
                    System.exit(0);
                    
                break;

                default:
                    System.out.println("Invalid Selection!");
                    System.out.println("Try Again");
            }
            System.out.println("--------------------");
        }while(e_opt !=4);
    }
    
}
