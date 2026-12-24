import java.util.Scanner;
class WrapperClass{
    public static void main(String[] args){

        // int
        // ArrayList<Integer> arr = new ArrayList<>();

        // arr.add(10);
        // arr.add(20);
        // arr.add(30);

        // System.out.print(arr);
// for loop"index based we easily manipulate values
// based on index
        // for(int i =0;i<=arr.size();i++){
        //     System.out.print(arr.get(i)+" ");
        // }

        // // for each:enchaned loop:element based
        // for(int i : arr){
        //     System.out.print(i);
        // }

        int arr[]=new int[5];
        Scanner sc = new Scanner(System.in);
        System.out.println("Input:");
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Output:");

        for(int i=0;i<arr.length;i++){
            System.out.println(arr[i]+" ");
        }
        System.out.println(arr[4]);

        System.out.println("Access element at index 6 :"+arr[6]);
    }
}


//create an array of int taking using input
//take 6 elelment as user input
//display array
//display only element at even index
//display only element at odd index
//display element in reverse order 
//calcuate sum of all element


