
import java.util.HashMap;

class Hashmap {
    public static void main(String[] args) {
        

        //Hashmap : store element in key value pair
        //{key:value}
        //key must be unique value can be duplicate

        //{1:"abc"}
        //{2,"abc"}

        //if key is same then value will be get update but
        //key will remain as it is

        HashMap<Integer,String> map=new HashMap<>();

        //insert data

        map.put(1,"abc");
        map.put(2,"abc");
        map.put(3,"srm");
        map.put(4,"barath");
        System.out.println(map+" ");

        System.out.println(map.containsKey(3));
        System.out.println(map.containsKey(10));
        System.out.println(map.containsValue("srm"));
        System.out.println(map.containsValue("hello"));

        //it will remove the key and value in dictionary
        
        map.remove(4);
        System.out.println(map);


    }
    
}
