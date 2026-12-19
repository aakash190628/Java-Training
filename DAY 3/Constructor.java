//constructor is an type of method having same name as a class name
//and it inboot at object its like iteration.
//there are 2 types of constructor in java
//1.parameter
//2.non-parameter
//default constructor -we generally use constructor 
// to assign value whenever we are intilaize object.

class Employee
{
    //id,name,salary,age are global variable

    int id;
    String name;
    double salary;
    int age;

    //default constructor or non parameterized

    public Employee() 
    {
        System.out.println("Employee object is created");
    }

    //i,s,n,a are local varaible
    //parameterized constructor

    // Employee(int i,String n,double s,int a)
    // {
    //     id=i;
    //     name=n;
    //     salary=s;
    //     age=a;

    //     this keyword

    // }

    public Employee(int i,String n,double s,int a)
    {
        this.id=i;
        this.name=n;
        this.salary=s;
        this.age=a;
    }
    
    public void display()
    {
        System.out.println("Name:"+name);
        System.out.println("ID: "+id);
        System.out.println("salary: "+salary);
        System.out.println("Age: "+age);
    }
}
class Constructor
{
    public static void main(String[] args) 
    {
        Employee e1=new Employee();
        Employee e2=new Employee(2,"Sriharish",500,25);
        Employee e3=new Employee();
        e2.display();    
    }
}