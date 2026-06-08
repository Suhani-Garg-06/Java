import java.util.*;
public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("Enter Your Name");
    String Name=sc.nextLine();
    System.out.println("Enter your BirthYear");
    int Year=sc.nextInt();
    String Password="";
    for(int i=0;i<4;i++){
        Password= Password+Name.charAt(i);
    }
    Password=Password.toUpperCase();
    Password= Password.concat(Integer.toString(Year));
    System.out.println(Password);
}