package homeworkAjaysir;

import java.util.Scanner;

interface NumberInput {
    int getInput();
}

interface AutomorphicChecker {
    boolean isAutomorphic(int number);
}

public class AutomorphicNumber implements NumberInput,AutomorphicChecker{
    public int getInput() {
        Scanner sc = new Scanner(System.in);
        return sc.nextInt();
    }
    public boolean isAutomorphic(int number) {
        int square = number * number;
        return Integer.toString(square).endsWith(Integer.toString(number));
        

    }
    public static void main(String[] args) {
        AutomorphicNumber an=new AutomorphicNumber();
        System.out.println("enter any number: ");
        int n=an.getInput();
        if(an.isAutomorphic(n)){
            System.out.println("n is an automorphic number");
        }
        else{
            System.out.println("n is not an automorphic number");
        }
    }
}
