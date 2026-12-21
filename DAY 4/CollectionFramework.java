
import java.util.ArrayList;
class CollectionFramework {
    public static void main(String[] args) {
        
        ArrayList<Integer> arr = new ArrayList<>();

        //1. add()
        arr.add(10);
        arr.add(20);
        arr.add(30);

        //for each : used to iterate containers
        // containers : which store multiple element

        for(int i : arr)
        {
            System.out.print(i+" ");
        }

        System.out.println(arr);

        //add(position,value)
        arr.add(1,40);

        System.out.println(arr);

        arr.addFirst(50);

        System.out.println(arr);

        // remove

        arr.remove(3);
        System.out.println(arr);


    }
}
