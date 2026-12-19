// create an class having name employee
    // properties will be id,email,name address,phone,dept
    // behaviour-printDetails(),is login()

class Information
{
    int id;
    String email;
    String name;
    String address;
    long phone;
    String dept;

//behviour
    boolean isLogin(boolean ans)
    {
        return ans;
    }
    void printDetails()
    {
        System.out.println("ID "+id);
        System.out.println("NAme "+name);
        System.out.println("Email "+email);
        System.out.println("ASddress "+address);
        System.out.println("contact "+phone);
        System.out.println("dept"+dept);
    }
}
class Employee{
    public static void main(String[] args) {
        Information i1=new Information();
        i1.id=1;
        i1.name="Sri";
        i1.address="Chennai";
        i1.email="sri123@gmail.com";
        i1.phone=9876543210L;
        i1.dept="AI";
        i1.printDetails();

    }
    
}