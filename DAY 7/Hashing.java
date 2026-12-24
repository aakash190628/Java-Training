
import java.util.HashSet;

class Hashing
{
    public static void main(String[] args) {
        
        //Hashset :it store only unique value
        //even if you try to insert a value that is already
        //in hashtable it will only the unique one 

        //set doesn't follows order to maintain element

        //{1,2,3,4}
        //adding -3=then{1,2,3,4}

        HashSet<Integer> set=new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);
        set.add(40);
        set.add(10);
        System.out.print(set+"");
        set.add(35);
        System.out.println(set+" ");

        set.remove(10);
        System.out.println(set+"");

        System.out.println(set.contains(50));

        System.out.println(set.size());

        System.out.println(set.isEmpty());

        set.clear(); // to remove at elements

        System.out.println(set.isEmpty());


    }
}