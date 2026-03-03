package ok.example;

import java.util.Scanner;

public class Main {
    public static double width;
    public static double length;

    public static void takeInput() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of Width : ");
        width = sc.nextDouble();
        while (width < 0) {
            System.out.println("value cant be negative");
            width = sc.nextDouble();
        }
        System.out.println("Enter the value of Length : ");
        length = sc.nextDouble();
        while (length < 0) {
            System.out.println("value cant be negative");
            length = sc.nextDouble();
        }

    }



    public static double calculation(int option){
        if(option==1){
            //Area
            return length*width;

        }
        else if(option==2){
            //Perimeter
            return 2 * (length+width);

        }
        return 0;
    }

    public static void output(double result,int option){
        if(option==1){
            System.out.println("------------------");
            System.out.println("The Area is : "+ result);
            System.out.println();
        }
        if(option==2){
            System.out.println("------------------");
            System.out.println("The Perimeter is :"+ result);
            System.out.println();

        }
    }




//-----------------------------------------------------------------------------------


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        while(true){
        System.out.println("----------------Assalamulaikum---------------");
            System.out.println("What you want to calculate?");
            System.out.println("1. Area");
            System.out.println("2. Perimeter");
        int option = sc.nextInt();
        if(option!=1 && option!=2)
        {
            System.out.println("Input option, Please choose 1 or 2");
            System.out.println();
            continue;
        }

        takeInput();

        double calculateValue = calculation(option);
        output(calculateValue,option);


            System.out.println("press 1 to calculate again");
            System.out.println("press 0 to Exit");

            int op = sc.nextInt();
            if(op==0) break;
        }
    }
}