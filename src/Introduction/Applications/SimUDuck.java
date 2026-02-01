package Introduction.Applications;

import Introduction.DuckModels.*;

import java.util.Scanner;

public class SimUDuck {
    public static void main(String []args){

        while(true) {
            System.out.println("Which duck would you like to play with , please choose the number: ");
            System.out.println("1. Mallard duck");
            System.out.println("2. Red Head duck");
            System.out.println("3. Rubber duck");
            System.out.println("4. Decoy duck");
            System.out.println("5. Exit");

            int input;

            Scanner sc = new Scanner(System.in);
            input = sc.nextInt();

            Duck d;

            switch(input){
                case 1 : d = new MallardDuck();
                        executeActions(sc,d);
                        break;

                case 2 : d = new RedHeadDuck();
                        executeActions(sc,d);
                        break;

                case 3 : d = new RubberDuck();
                        executeActions(sc,d);
                        break;

                case 4 : d = new DecoyDuck();
                        executeActions(sc,d);
                        break;

                case 5 : System.exit(0);
            }
        }
    }

    public static void executeActions(Scanner sc,Duck d){
        while(true){
            System.out.println("What would you like to do with your duck");
            System.out.println("1.Display my duck");
            System.out.println("2.Fly my duck");
            System.out.println("3.Swim my duck");
            System.out.println("4. Let my duck speak.");
            System.out.println("5. Exit");

            int input = sc.nextInt();

            switch(input){
                case 1 : d.display();
                    break;

                case 2 : d.performFly();
                    break;

                case 3 : d.swim();
                    break;

                case 4 : d.performQuack();
                    break;

                case 5 : return;

                default: System.out.println("Oops ! No such action available");
                    System.exit(0);
            }
        }
    }
}
