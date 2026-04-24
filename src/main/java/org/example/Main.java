package org.example;

public class Main {

   static int sum(int x, int y){
       return x + y;
   }

    public static void main(String[] args) {
        int [] arrayX = {5, 0, 9};
        int [] arrayY = {0, -3, 15};

        for (int i = 0; i < arrayX.length; i ++){
            int result = sum(arrayX[i], arrayY[i]);
            System.out.println("Sum: " + result);
        }
    }
}


