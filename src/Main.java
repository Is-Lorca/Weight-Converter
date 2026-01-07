import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        //Weight converter
        //Variables
        double weight, newWeight;
        int choice;

        //Scanner
        Scanner scanner = new Scanner(System.in);

        //Welcome message
        System.out.println("Welcome to the weight converter!");
        System.out.println("Choose an option to begin:");

        //Options
            //1 - g to mg
        System.out.println("1 - g to mg");
            //2 - mg to g
        System.out.println("2 - mg to g");
            //3 - g to kg
        System.out.println("3 - g to kg");
            //4 - kg to g
        System.out.println("4 - kg to g");
        choice = scanner.nextInt();
        System.out.print("What value do you want to convert?: ");
        weight = scanner.nextDouble();

        if(choice == 1){
            newWeight = weight*1000;
            System.out.printf("%,.2fg to mg is: %,.2fmg", weight, newWeight);
        }
        else if(choice == 2){
            newWeight = weight/1000;
            System.out.printf("%,.2fmg to g is: %,.3fg", weight, newWeight);
        }
        else if(choice == 3){
            newWeight = weight/1000;
            System.out.printf("%,.2fg to kg is: %,.3fkg", weight, newWeight);
        }
        else if(choice == 4){
            newWeight = weight*1000;
            System.out.printf("%,.2fkg to g is: %,.2fg", weight, newWeight);
        }
        else{
            System.out.println("This option is not available");
        }

        scanner.close();
    }
}