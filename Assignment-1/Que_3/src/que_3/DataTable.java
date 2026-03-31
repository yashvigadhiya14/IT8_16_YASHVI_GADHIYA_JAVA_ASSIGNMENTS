 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package que_3;

/**
 *
 * @author root
 */
import java.util.*;

public class DataTable implements Feature {
    private String[][] data;
    private int rows, cols;
    private String fore, back, font;

    public DataTable(int r, int c) throws TableException {
        if (r > 200 || c > 200) throw new TableException("Table size exceeds 200 limit!");
        this.rows = r;
        this.cols = c;
        this.data = new String[r][c];
        for(String[] row : data) Arrays.fill(row, "[Empty]");
    }

    // METHOD: Populate from Hashtable
    public void populate(Hashtable<String, String> source) {
        // Expects key as "row,col" like "1,2"
        for (String key : source.keySet()) {
            try {
                String[] parts = key.split(",");
                int r = Integer.parseInt(parts[0]);
                int c = Integer.parseInt(parts[1]);
                if (r < rows && c < cols) data[r][c] = source.get(key);
            } catch (Exception e) { System.out.println("Invalid Hashtable key format."); }
        }
    }

    // METHOD: Insert Row (Example of Dynamic Resizing)
    public void insertRow(int atIndex) {
        String[][] newData = new String[rows + 1][cols];
        for (int i = 0; i < rows + 1; i++) {
            if (i < atIndex) newData[i] = data[i];
            else if (i == atIndex) Arrays.fill(newData[i], "[New]");
            else newData[i] = data[i - 1];
        }
        data = newData;
        rows++;
    }

    // Featurable overrides...
    public void setForeground(String c) { this.fore = c; }
    public String getForeground() { return fore; }
    // (Repeat for Background and Font)

    public void display() {
        System.out.println("Font: " + font + " | Color: " + fore + " on " + back);
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    @Override
    public void setBackground(String color) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void setFont(String fontName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getBackground() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String getFont() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void setCellValue(int nextInt, int nextInt0, String next) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void displayTable() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void populateFromHashtable(Hashtable<String, String> h) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    void populateFromHash(Hashtable<String, String> h) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}