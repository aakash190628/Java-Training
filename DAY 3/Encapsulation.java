// class user
// {
//     String email;
//     String password;
// }
class user{
    private String email;
    private String password;

    user(String email,String password)
    {
        this.email=email;
        this.password=password;
    }

    //setter: used for setting value to private data member

    public void setemail(String email)
    {
        this.email=email;
    }

    public void setpassword(String password)
    {
        this.password=password;
    }

    public String  getEmail()
    {
        return this.email;
    }

    public String getPassword()
    {
        return this.password;
    }

    void displayCredit()
    {
        System.out.println(email);
        System.out.println(password);
    }
}

class Encapsulation 
{
    public static void main(String[] args) 
    {
        user u1=new user("abc@gmail.com","abc");
        u1.displayCredit();
        
        u1.setemail("xyz@gmail.com");
        u1.setpassword("xyz");

        
        // u1.email="xyz@gmail.com";
        // u1.password="xyz";

        // we can set value at the time of object initialization
        // with the help of constructor
        
        //but if we want to change it further there is a need of
        // special method named as getter and setter

        //getter: for getting the value;
        //setter: for setting the value;

        u1.displayCredit();
    }
}