
// class A{
//     void display()
//     {

//     }
// }

// class B{
//     void display()
//     {

//     }
// }

// class C extends A,B{

// }

// class -> extends

interface A{
    void display();
}

interface B{
    void display();
}

// interface -> implements

class C implements A,B{

    @Override
    public void display() {

    }  
}


class Father{
    void working()
    {
        System.out.println("Father is doing job....");
    }
}

class Child extends Father{

    @Override
    void working()
    {
        System.out.println("Child is doing study...");
    }
}


class MultipleInheritance{
    public static void main(String[] args) {
        Father f = new Father();
        f.working();

        Child c = new Child();
        c.working();

    }
}