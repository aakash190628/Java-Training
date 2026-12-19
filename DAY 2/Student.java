class Student
{ //data member,properties,feature,attributes
    int id;
    String name;
    float cgpa;
    char grade;
    String dept;

    //behaviour
    boolean isAttendingClass(boolean ans)
    {
        return ans;

    }
    void dsplayDetails()
    {
        System.out.println("ID:"+id);
        System.out.println("NAme"+name);
        System.out.println("Grade"+grade);
        System.out.println("cgpa"+cgpa);
        System.out.println("dept"+dept);
    }
}


class ClassObject

{
    public static void main(String[] args) 
    {
        //syntax
        // className objectNAme=new className();
        Student s1=new Student();
        s1.id=1;
        s1.name="Sri";
        s1.cgpa=8.7f;
        s1.grade='A';
        s1.dept="AI&Ds";
        System.out.println(""+s1.isAttendingClass(true));
        s1.dsplayDetails();
        Student s2=new Student();
        s2.id=2;
        s2.name="Harish";
        s2.cgpa=6.8f;
        s2.grade='B';
        s2.dept="AI&Ds";
        System.out.println(""+s2.isAttendingClass(true));
        s2.dsplayDetails();
    }

}