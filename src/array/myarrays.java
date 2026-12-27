package array;

import java.util.Scanner;

public class myarrays {
    Scanner scanner = new Scanner(System.in);
    public void traversal (int []a){

        for(int i=0 ; i<a.length; i++)
            System.out.println("index["+i+"]"+a[i]);

    }
    public void reverse_traversal (int []a){

        for(int i=a.length-1 ; i>=0; i--)
            System.out.println("index["+i+"]"+a[i]);


    }
    public void traversal2 (int []a){
        for(int e:a)
            System.out.println(e);
    }
    public void input(int []a){
        System.out.println("pls enter"+a.length+"number");
        int i;
        for(i=0; i<a.length; i++) {
            a[i] = scanner.nextInt();
        }}
    public void update(int[]a2 , int index , int nvalue){
        a2[index]=nvalue ;
    }
    public void delet (int[]a2 , int index ){
        a2[index]=0 ;
    }

    public int linearSearch(int []a , int svalue){
        for (int i=0 ; i<a.length ; i++){
            if(svalue==a[i])
                return i;

        }
         return -1;
    }
}

