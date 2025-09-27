import java.util.Scanner;

class Main {


    public static void main(String[] args) {
            int n, num1, num2;
            Scanner sc = new Scanner(System.in);
            System.out.println("Welcome To The Calculator!!");
            System.out.println("___________________________________________________________________");
            System.out.println();

            do {
                System.out.println("Press 1 to Add.");
                System.out.println("Press 2 to Subtract.");
                System.out.println("Press 3 to Multiply.");
                System.out.println("Press 4 to Divide.");
                System.out.println("Press 0 to Exit.");
                n = sc.nextInt();
                if(n == 0){
                    System.out.println("Exiting Calculator Bye Bye!!");
                    break;
                }

                System.out.print("Enter num1: ");
                num1 = sc.nextInt();
                System.out.print("Enter num2: ");
                num2 = sc.nextInt();


                switch (n){
                    case 1:
                        System.out.println("Addition of " +  num1 + "+"+ num2 + " is " + (num1+num2));
                        break;
                    case 2:
                        System.out.println("Subtraction of " +  num1 + "-"+ num2 + " is " + (num1-num2));
                        break;
                    case 3:
                        System.out.println("Multiplication of " +  num1 + "*"+ num2 + " is " + (num1*num2));
                        break;
                    case 4:
                        if(num2 == 0)
                        {
                            System.out.println("Cannot Calculate by Zero!!");
                        }
                        else {
                            System.out.println("Addition of " + num1 + "/" + num2 + " is " + (num1 / num2));
                        }
                        break;
                    default:
                        System.out.println("Invalid Input.");

                }

            }while(n!=0);


    }
}