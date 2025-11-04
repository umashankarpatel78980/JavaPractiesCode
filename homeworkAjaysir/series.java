package homeworkAjaysir;

import java.util.Scanner;

abstract class series {
    abstract void nextTerm();
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the initial_Resource_level: ");
        int initial_Resource_level=sc.nextInt();
        System.out.println("Enter the growth_ratio: ");
        int growth_ratio=sc.nextInt();
        System.out.println("Enter the number_of_planets: ");
        int number_of_planets=sc.nextInt();
        GeometricSeries g=new GeometricSeries(initial_Resource_level, growth_ratio, number_of_planets);
        g.nextTerm();
    }
}
class GeometricSeries extends series{
    int initial_Resource_level;
    int growth_ratio;
    int number_of_planets;
    GeometricSeries(int initial_Resource_level,int growth_ratio,int number_of_planets){
        this.initial_Resource_level=initial_Resource_level;
        this.growth_ratio=growth_ratio;
        this.number_of_planets=number_of_planets;
    }
    public void nextTerm() {
        int currentResource = initial_Resource_level;
        System.out.println("Output:");
        for (int i = 0; i < number_of_planets; i++) {
            System.out.print(currentResource + " ");
            currentResource *= growth_ratio;
        }
        System.out.println();
    }
}
