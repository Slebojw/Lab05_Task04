import java.util.Scanner;

void main() {
    Scanner in = new Scanner(System.in);
    int age =0;
    System.out.print("Enter your age: ");
    if(in.hasNextInt())
    {
        age = in.nextInt();
        in.nextLine();
    }
    if(age >= 21) {
        System.out.print("You have received a wristband enjoy!");
    }
    else{
        System.out.print("You are not old enough to receive a wristband!");
    }
}
