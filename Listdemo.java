import java.util.*;
public class Listdemo {
    public static void main(String args[]){
        LinkedList<Integer>al=new LinkedList<>();
        LinkedList<Integer>a2=new LinkedList<>(List.of(40,50,60,70));
        al.add(10);
        al.add(1 ,20);
        al.add(2,30);
        al.addAll(3,a2);
        System.out.println(al);
        System.out.println(a2);
        for(Integer x:al){
            System.out.print(x+" ");
        }
    }

}
