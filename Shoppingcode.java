import java.io.*;
import java.util.*;

class Shoppingcode {
public static void main(String []args){
Scanner sc = new Scanner(System.in);
int budget = 5000;
int shopping = 0;
while(shopping<budget){
int price = sc.nextInt();
shopping = shopping + price;
System.out.println("Total shopping amount: "+shopping);
}
System.out.println("reached budget");
}
}