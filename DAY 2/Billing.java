//create a class billing having method compute or genertae bill then handling the different case

class Billing 
{
    
    //1. print the subtotal price(double)*quantity
    //  without return type and taking paramter price and quantity

    static void bill(double p,int q) 
    {
        double subtotal=p*q;
        System.out.println("Subtotal "+subtotal);
    }

    //2. return the subtotal print via main function

    static double bill(int p,int q)
    {
        return p*q;
    }

    //3. return the tax amount offer apllying 12 %gst


    static double bill(double subtotal)
    {
        double gst=(subtotal*12)/100;
        return gst;
    }
    public static void main(String[] args) 
    {
        bill(10.0,5);
        double subtotal= bill(10,5);
        System.out.println("Subtotal: "+subtotal);
        double gst=bill(subtotal);
        double total=subtotal+gst;
        System.out.println("GSt amount "+gst);
        System.out.println("Total: "+total);
    }
}