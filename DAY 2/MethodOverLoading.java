//methodoverloading is an mechanism by which 
// we can create more than one function with the same name
//  but different number of parameter
//or different type of parameter
class Methodoverloading {
    // static void add()
    // {
    //     System.out.println("add");

    // }
    // static void add(int a) 
    // {
    //     System.out.println("");
    // }
    // static void add(float a) 
    // {


        
    // }
    static void add(int a,int b) 
    {
        System.out.println("sum:"+(a+b));
    }
    static void add(float a,int b) 
    {
        System.out.println("sum:"+(a+b));
    }
    public static void main(String[] args) {
        add(5, 5);
        add(5.5f, 10);
    }
    
}