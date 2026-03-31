/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author root
 */
public class Address {
    String name, homeAddr, homePhone, busAddr, busPhone, fax, cell, pager;

    public Address(String name, String homeAddr, String homePhone, String busAddr, 
                   String busPhone, String fax, String cell, String pager) {
        this.name = name;
        this.homeAddr = homeAddr;
        this.homePhone = homePhone;
        this.busAddr = busAddr;
        this.busPhone = busPhone;
        this.fax = fax;
        this.cell = cell;
        this.pager = pager;
    }
    
    @Override
public String toString() {
    return "<html><body style='width: 400px; padding: 5px;'>" +
           "<b><font color='blue' size='4'>" + name + "</font></b><br>" +
           "<font color='gray'>Home:</font> " + homeAddr + " (" + homePhone + ") | " +
           "<font color='gray'>Work:</font> " + busPhone + "<br>" +
           "<font color='gray'>Other:</font> Cell: " + cell + " | Fax: " + fax + " | Pager: " + pager +
           "<hr></body></html>";
}
}
