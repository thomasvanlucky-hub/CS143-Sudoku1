import java.io.*;
import java.util.*;

public class SudokuBoard {
   private String[][] board;
   
   public SudokuBoard(String fileName) {
      board = new String[9][9];
      
      try {
         Scanner fileScanner = new Scanner(new File(fileName));
         
         for(int r = 0; r < board.length; r++) {
            String line = fileScanner.nextLine();
            for(int c = 0; c < board[0].length; c++) {
               board[r][c] = "" + line.charAt(c);
            }
         }
         
      } catch (FileNotFoundException e) {
         System.out.println("ERROR: FILE NOT FOUND: " + fileName);
      }
   }
   
   public String toString() {
      String divider = "+-------+-------+-------+\n";
      String result = "";
      
      for(int r = 0; r < board.length; r++) {
         if(r % 3 == 0) {
            result += divider;
         }
         
         for(int c = 0; c < board[0].length; c++) {
            if(c % 3 == 0) {
               result += "| ";
            }
            
            String cell = board[r][c].equals(".") ? "-" : board[r][c]; 
            // if board[r][c] is "." change it to "-", if it's not then change it to board[r][c]
            result += cell + " ";
         }
         
         result += "|\n";
      }
      
      result += divider;
      return result;
   }
}