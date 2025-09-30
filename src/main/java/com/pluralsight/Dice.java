package com.pluralsight;

public class Dice {
    public static void main(String[] args) {
        int roll1;
        int roll2;
        int twoCounter = 0;
        int fourCounter = 0;
        int sixCounter = 0;
        int sevenCounter = 0;
        int i;
        int sum;

        for (i = 0; i < 100; i++){
            roll1 = roll();
            roll2 = roll();
            sum = roll1 + roll2;

            System.out.printf("Roll 1:  %d - %d  Sum: %d \n", roll1, roll2, sum);

            if (sum == 2){
                twoCounter += 1;
            }
            else if (sum == 4){
                fourCounter += 1;
            }
            else if (sum == 6){
                sixCounter += 1;
            }
            else if (sum == 7) {
                sevenCounter += 1;
            }
        }
        System.out.println("Twos rolled: " + twoCounter);
        System.out.println("Fours rolled " + fourCounter);
        System.out.println("Sixes rolled: " + sixCounter);
        System.out.println("Sevens rolled: " + sevenCounter);

    }

    public static int roll(){
        return (int)(Math.random() * 6) + 1;
    }
}
