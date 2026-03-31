/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que_5;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author root
 */
public class Que_5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        List<category> categories = new ArrayList<>();
        
        // Adding the data from your table
        categories.add(new category(1, "Clothing", null));
        categories.add(new category(2, "Male Clothing", 1));
        categories.add(new category(3, "Female Clothing", 1));
        categories.add(new category(4, "Shirts", 2));
        categories.add(new category(5, "Dress Material", 3));
        categories.add(new category(6, "Trousers", 2));
        categories.add(new category(7, "Gowns", 3));
        categories.add(new category(8, "Silk Dress Material", 5));
        categories.add(new category(9, "T-Shirts", 4));
        categories.add(new category(10, "Full-Arm Shirts", 4));
        categories.add(new category(11, "Patiala-Dress", 5));

        System.out.println("Category Hierarchy:");
        // Start printing from the root (where parentId is null)
        printHierarchy(categories, null, 0);
    }

    /**
     * Recursive method to print categories
     * @param list The full list of categories
     * @param parentId The ID we are currently looking for children of
     * @param level The current depth (used for indentation)
     */
    public static void printHierarchy(List<category> list, Integer parentId, int level) {
        for (category c : list) {
            // Check if this category's parent matches the one we are looking for
            // We use Objects.equals for safe null comparison
            if (java.util.Objects.equals(c.parentId, parentId)) {
                
                // Create indentation: 2 spaces per level
                String indent = "  ".repeat(level);
                System.out.println(indent + "|-- " + c.name);

                // RECURSION: Find children of the current category
                printHierarchy(list, c.id, level + 1);
            }
        }
    }
    
}
