
//Abstract class - partial abstract - some method implemented and some not
// abstract class A{
//     abstract void display();

//     void calculate()
//     {
//         int a = 10;
//         int b = 20;

//         System.out.println(a+b);
//     }
// }

// class B extends A{

//     @Override // annotation
//     void display() {
//         System.out.println("Child of A");
//     }
// }

//interface 


interface A{
    void calculate(int a,int b);
    void display();
}

class Child implements A{

    @Override
    public void calculate(int a, int b)
    {   
        System.out.println("Sum : "+(a+b));
    }

    @Override
    public void display()
    {
        System.out.println("From Child Class");
    }
}


class Abstraction {
    public static void main(String[] args) {
        Child child = new Child();

        child.calculate(10, 10);
        child.display();
    }
}
