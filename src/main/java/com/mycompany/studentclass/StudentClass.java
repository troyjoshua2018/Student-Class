/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentclass;

/**
 *
 * @author troyj
 */
class Student {
    String name;
    int age;
    
    Student(){
        name = "Unkown";
        age = 0;
    }
    Student(String n, int a){
        name = n;
        age = a;
    }
    void display(){
        System.out.println("Name:" + name + ",Age" + age);
    }
}
    public class StudentClass {
        public static void main(String[] args){
            
            Student s1 = new Student();
            s1.display();
            
            Student s2 = new Student("Troy", 21);
            s2.display();
        }
    }
