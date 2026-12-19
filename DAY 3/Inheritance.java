class Employee
{
    int id;
    String name;
    double salary;
    int age;
    
    void display()
    {
        System.out.println("Id:"+id);
        System.out.println("Nmae:"+name);
        System.out.println("salary:"+salary);
        System.out.println("Age:"+age);
    }
}

//types of inheritance
//single-one parent-one child
//multilevel-grandparent-parent-child
//mulitple inheritance-two parent having same child
//hierachial inheritance-one parent with multiple child
//hybrid inheritance

// extends:to inherit parent class to child class
class SDE extends Employee
{
    String techStack;
    int numberOfProject;

    void dsiplaySDE()
    {
        System.out.println("TEch"+techStack);
        System.out.println("number"+numberOfProject);
    }

}
class Sales extends Employee
{
    String clientName;
    int numberOfProject;
    
    void dsiplaySales()
    {
        System.out.println("client"+clientName);
        System.out.println("number"+numberOfProject);
    }

}
class Marketing extends Employee
{

}


class Inheritance
{
    public static void main(String[] args) 
    {
        SDE s1=new SDE();
        s1.id=1;
        s1.name="Sri";
        s1.salary=500;
        s1.age=20;
        s1.display();

        Sales sl1=new Sales();
        sl1.id=2;
        sl1.name="Harish";
        sl1.salary=100;
        sl1.age=21;
        sl1.display();        
    }
}