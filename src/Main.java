
import java.util.Scanner;

class Solution {
  public void findSmallAndLarge(String s, int n){
    String small=s.substring(0,n);
    String large=s.substring(0,n);

      for (int i = 1; i <=s.length()-n ; i++) {
          if(s.substring(i,n+i).compareTo(small)<0){
              small=s.substring(i,n+i);
          }
          if(s.substring(i,n+i).compareTo(large)>0){
              large=s.substring(i,n+i);
          }
      }
      System.out.println(small);
      System.out.println(large);
    }

}

public class Main {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String s= sc.next();
        int n=sc.nextInt();
        Solution m= new Solution();
       m.findSmallAndLarge(s,n);

    }

}