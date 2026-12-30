package array;

import java.net.SocketTimeoutException;
import java.util.Arrays;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        myarrays arr=new myarrays();
      /*  int [] a= new int[5];
        arr.input(a); */


       int []a2={4,7,3,9,8};
       int result = arr.linearSearch(a2 , 4);
       if(result!=-1)
        System.out.println("found at"+ result);

        else
            System.out.println("not found");

       // arr.delet(a2,2);
      //arr.update(a2,2,99);
      // myarrays arr =new myarrays();
       // arr.traversal2(a2);

        /*  arr.reverse_traversal(a2);

       for(int e:a)
            System.out.println(e);
        System.out.println(Arrays.toString(a));
      System.out.println(Arrays.toString(a2));*/
        
    }
}
