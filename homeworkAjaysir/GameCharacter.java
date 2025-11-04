package homeworkAjaysir;

import java.util.Scanner;

abstract public class GameCharacter {
    abstract public void attack();

    abstract public void defend();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number 1 for Warrior and 2 for Warrior:");
        int character = sc.nextInt();
        GameCharacter g = null;
        switch (character) {
            case 1:
                System.out.println("Warrior Actions:");
                g = new Warrior(68);
                break;
            case 2:
                System.out.println("Wizard Actions:");
                g = new Wizard(998);
                break;
            default:
                System.out.println("Enter only 1 and 2.(try again)");
                break;
        }
        System.out.println("Enter the Strength:");
        int Strength = sc.nextInt();
        System.out.println("Enter the magic power:");
        int magicPower = sc.nextInt();
        g.attack();
        g.defend();
    }
}

class Warrior extends GameCharacter {
    int Strength;

    public Warrior(int Strength) {
        this.Strength = Strength;
    }

    public void attack() {
        System.out.println("Attack: Powerful sword slash for "+(Strength*3)+" damage!");
    };

    public void defend() {
        System.out.println("Defend: Raises shield, defence boosted by "+Strength+"!");
    };
}

class Wizard extends GameCharacter {
    int magicPower;

    public Wizard(int magicPower) {
        this.magicPower = magicPower;
    }

    public void attack() {
        System.out.println("Attack: Casts spell, deals "+ (magicPower * 2)+" magical damage!" );
    };

    public void defend() {
        System.out.println("Defend: Creates magical barrier, defence boosted by "+magicPower+"!");
    };
}
