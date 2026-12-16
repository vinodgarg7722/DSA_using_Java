import java.sql.SQLOutput;
import java.util.Scanner;

class ArrayExample{

    void sumOfArray(){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};
        int sum = 0 ;

        for(int val : arr){
            sum += val;
        }

        System.out.println("sum of array is " + sum);
    }


    void maxValueInArray(){
        int[] arr = {100,2,3,4,5,60,7,8,9,10};
        int max = arr[0];

        for (int i = 1 ; i < arr.length ; i++){
            if(arr[i] > max){
                max = arr[i];
            }
        }

        System.out.println("Max val in array is " + max);
    }

    void elementFoundAtIndex(){
        int[] arr = {1,2,3,4,5,6,7,8,9,10};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter element to find/search in Array : ");
        int ele = sc.nextInt();
        int index = -1;

        for (int i = 0 ; i < arr.length ; i++){
            if (arr[i] == ele){
                index = i ;
                break; // handles first occurence only
            }
        }
        System.out.println("Element " + ele + " found at index " + index);

    }



    void multiArrays(){
        int [][] arr_1 = new int[5][3];
        int [][] arr_2 = {{56,43,6},{34,7,8},{12,56,8}};

        System.out.println(arr_2[0][0]); //56
        System.out.println(arr_2[0][1]); //43
        System.out.println(arr_2[0][2]); //6


        System.out.println(arr_2[1][0]);
        System.out.println(arr_2[1][1]);
        System.out.println(arr_2[1][2]);


        System.out.println(arr_2[2][0]);
        System.out.println(arr_2[2][1]);
        System.out.println(arr_2[2][2]);


        for (int i = 0 ; i < 3 ; i++){
            for ( int j = 0 ; j < 3 ; j++){
                System.out.println(arr_2[i][j]);
            }
        }

        for (int i = 0 ; i < arr_2.length ; i++){
            //arr_2[0] and arr_2[1] and arr_2[2]
            for ( int j = 0 ; j < arr_2[i].length ; j++){
                System.out.println(arr_2[i][j]);
            }
        }



        int [][][] arr_3 = new int[5][3][2]; // 5*3*2 = 30
        arr_3[0][0][0] = 1;

    }

    void demoArrays(){
        int[] ages = new int[3];
        float[] weights = new float[3];
        String[] names = {"rahul","raj","aradhya","vaishali"};

        System.out.println(ages.length); //3
        System.out.println(weights.length); //3
        System.out.println(names.length); //4

        ages[0] = 34;
        ages[1] = 12;
        ages[2] = 54;
//        ages[5] = 45; //ArrayIndexOutOfBoundsException
//        ages[-2] = 3; //ArrayIndexOutOfBoundsException

        System.out.println(ages[0]);
        System.out.println(ages[1]);
        System.out.println(ages[2]);

        for (int i = 0 ; i <= 2 ; i++){
            System.out.println(ages[i]);
        }

        // in for each-loop we dont print partial array
        for(int age : ages){
            System.out.println(age);
        }

        for(int val : ages){
            System.out.println(val);
        }

        int i = 0;
        while(i<3){
            System.out.println(ages[i]);
            ++i;
        }

        weights[0] = 28.13f;
        weights[1] = 38.13f;
        weights[2] = 48.13f;

        System.out.println(weights[0]);
        System.out.println(weights[1]);
        System.out.println(weights[2]);


        System.out.println(names[0]);
        System.out.println(names[1]);
        System.out.println(names[2]);




    }
}


public class Main {
    static void main() {
        ArrayExample obj = new ArrayExample();
//          obj.demoArrays();
//          obj.multiArrays();
//          obj.sumOfArray();
//          obj.maxValueInArray();
          obj.elementFoundAtIndex();
    }


}