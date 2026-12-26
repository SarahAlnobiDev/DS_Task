package t_practical.ArrayPr;

import java.util.Arrays;

public class main {

    public static void main(String[] args) {
        ArrayF arr=new ArrayF();
        int [] num={3,4,5,7,8,42};
        Arrays.sort(num);

        arr.revers_traversal(num);

        int resul=arr.binarySearch(num,8,0,num.length-1);
        if(resul!=-1)
            System.out.println("Value found at index: "+resul);
        else
            System.out.println("Valie not found");

        int []nums=new int[5];
        arr.input(nums);

        arr.update(num,8,77);
        arr.delete(num,2);
        arr.shift_left_delete(num,-3);
        arr.traversal(num);

        arr.revers_traversal(nums);

        System.out.println(Arrays.toString(num));

        for(int e:num) System.out.println(e);
    }
}
