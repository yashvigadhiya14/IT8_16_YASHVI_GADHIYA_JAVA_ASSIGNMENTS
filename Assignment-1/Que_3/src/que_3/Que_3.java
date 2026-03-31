/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que_3;

import java.util.Hashtable;
import java.util.Scanner;

/**
 *
 * @author root
 */
public class Que_3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Rows: ");
            int r = sc.nextInt();
            System.out.print("Enter Cols: ");
            int c = sc.nextInt();

            DataTable table = new DataTable(r, c);
            boolean running = true;

            while (running) {
                System.out.println("\n1. Insert Value 2. Display Table 3. Populate (Hashtable) 4. Exit");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter row, col, value: ");
                        table.setCellValue(sc.nextInt(), sc.nextInt(), sc.next());
                        break;
                    case 2:
                        table.displayTable();
                        break;
                    case 3:
                        Hashtable<String, String> h = new Hashtable<>();
                        h.put("0,0", "Data1");
                        table.populateFromHashtable(h);
                        System.out.println("Populated (0,0) with Data1");
                        break;
                    case 4:
                        running = false;
                        break;
                }
            }
        } catch (TableException e) {
            System.err.println(e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid Input.");
        }
    }
    }
    

