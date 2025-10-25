/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package main;

import config.config;
import java.util.Scanner;

/**
 *
 * @author PC 17
 */
public class main {
    
    public static void viewEmployeeleave() {
        String query = "SELECT * FROM tbl_leave";
        String[] headers = {"ID", "Name", "Position", "Department", "Email", "Contact"};
        String[] columns = {"e_id", "e_name", "e_position", "e_depart", "e_email", "e_contact"};
        config conf = new config();
        conf.viewRecords(query, headers, columns);
    }

    public static void main(String[] args) { {
        Scanner sc = new Scanner(System.in);
        config db = new config();
        db.connectDB();
        int option;

        System.out.println("=== EMPLOYEE LEAVE MANAGEMENT SYSTEM ===");
        System.out.println("1. Employees");
        System.out.println("2. Leave Records");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        option = sc.nextInt();

        switch (option) {
            case 1:
                System.out.println("1. Add Employee");
                System.out.println("2. View Employees");
                System.out.println("3. Update Employee");
                System.out.println("4. Delete Employee");
                System.out.println("5. Back");
                option = sc.nextInt();

                switch (option) {
                    case 1:
                        System.out.print("Enter Employee Name: ");
                        String name = sc.next();
                        System.out.print("Enter Position: ");
                        String position = sc.next();
                        System.out.print("Enter Department: ");
                        String dept = sc.next();
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        System.out.print("Enter Contact: ");
                        String contact = sc.next();
                        String sql = "INSERT INTO tbl_leave (e_name, e_position, e_depart, e_email, e_contact) VALUES (?,?,?,?,?)";
                        db.addRecord(sql, name, position, dept, email, contact);
                        break;
                        
                    case 2:
                        viewEmployeeleave();
                        break;
                        
                    case 3:
                        viewEmployeeleave();
                        
                        System.out.print("Enter Employee ID to Update: ");
                        int idUpdate = sc.nextInt();
                        System.out.print("Enter New Name: ");
                        String nname = sc.next();
                        System.out.print("Enter New Position: ");
                        String npos = sc.next();
                        System.out.print("Enter New Department: ");
                        String ndept = sc.next();
                        System.out.print("Enter New Email: ");
                        String nemail = sc.next();
                        System.out.print("Enter New Contact: ");
                        String necontact = sc.next();
                        String qry = "UPDATE tbl_leave SET e_name=?, e_position=?, e_depart=?, e_email=?, e_contact=? WHERE e_id=?";
                        db.updateRecord(qry, nname, npos, ndept, nemail, necontact, idUpdate);
                        
                        viewEmployeeleave();
                        break;
                        
                    case 4:2
                            
                        viewEmployeeleave();
                        
                        System.out.print("Enter Employee ID to Delete: ");
                        int idDelete = sc.nextInt();
                        String qryDelete = "DELETE FROM tbl_leave WHERE e_id=?";
                        db.deleteRecord(qryDelete, idDelete);
                        
                         viewEmployeeleave();
                        break;
                    case 5:
                        break;
                }
                break;
            case 3:
                System.out.println("Exiting system...");
                break;
        }
    }
}
    

