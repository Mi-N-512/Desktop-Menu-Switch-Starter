/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package rahil;

import javax.swing.JOptionPane;

/**
 *
 * @author Contributor
 */
public class Rahil {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
   /*     String word="";
        
       word = JOptionPane.showInputDialog("enter word 2 b revrsed");
    
        for (int i = word.length()-1; i >=0; i--) {
            System.out.print(word.charAt(i));
            
        }
        
        
        String orginalWord = JOptionPane.showInputDialog("Enter a word");;
        String reversedWord = "";
        for (int i = orginalWord.length() - 1; i >= 0; i--) {
            reversedWord = reversedWord + orginalWord.charAt(i);
        }        
        System.out.println("original word " + orginalWord);
        System.out.println("Reversed word " + reversedWord);
        if (orginalWord.equals(reversedWord)) {
            System.out.println("The word is Palindrome");
        } else {
            System.out.println("The word is not Palindrome");
       }*/
        
        
        
        
        String joe  =  JOptionPane.showInputDialog("enter 1 2 or 3");
        
        switch (joe) {
            case "1":
                JOptionPane.showInputDialog("t");
                break;
            case "2":
                
            default:
                System.out.println("enter a valid number");
                
                
        }
    }
    
}
