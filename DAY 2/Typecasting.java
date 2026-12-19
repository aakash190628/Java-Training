class TypeCasting
{
    public static void main(String[] args) 
    {
        // int a=10;
        // System.out.println(a);
        // float f=a;
        // System.out.println(f);

        // long l=a;
        // System.out.println(l);

        // int to float
        // float to int
        // int to double
        // implict typecasting(widening)
        // -automatically done by complier
        // normally used to convert 
        // small data type to bigger one
        // explicit typecasting(narrowing)
        //no data loss happen
        // usually to convert larger datatype into smaller one
        // long to int
        // int to short
        // double to float
        // data loss happen

        double d=45.931231;
        System.out.println(d);
        float f= (float)d;
        System.out.println(f);

        int i = (int) f;
        System.out.println(i);
        double dataloss=(d-f);
        System.out.println("Data Loss from d to f"+dataloss);
        



    }
    
}