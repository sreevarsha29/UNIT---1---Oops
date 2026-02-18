import java.io.*;
import java. util.*;
public class Solution {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Student Details");
    int n = sc.nextInt();
    sc.nextLine();
    Student s[] = new Student[n];
    for(int i=0;i<n;i++){
    System.out.println("Name: ");
    String name = sc.nextLine();
    System.out.println("ID: ");
    int id = sc.nextInt();
    System.out.println("Age: ");
    int age = sc.nextInt();
    System.out.println("Gender: ");
    String gender = sc.nextLine();
    sc.nextLine();
    System.out.println("Department: ");
    String department= sc.nextLine();
    System.out.println("Year: ");
    int year = sc.nextInt();
    System.out.println("email: ");
    String email = sc.nextLine();
    sc.nextLine();
    System.out.println("Phone Number: ");
    long Phone = sc.nextLong();
    s[i] = new Student(name , id, age, gender, department, year,email,Phone);
    
    }

    
    System.out.println("Student Details");
    for(int i =0;i<n;i++){
      System.out.println("Name:" + s[i].name);
      System.out.println("ID:" + s[i].id);
      System.out.println("Age:" + s[i].age);
      System.out.println("Gender:" + s[i].gender);
      System.out.println("Department:" + s[i].department);
      System.out.println("Year:" + s[i].year);
      System.out.println("Email:" + s[i].email);
      System.out.println("Phone Number:" + s[i].Phone);
      }
      
    }
    
 }