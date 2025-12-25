import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner cin=new Scanner(System.in);
        System.out.println("Cum te cheama?");
        String nume= cin.nextLine();
        System.out.println("Cate kg ai?");
        int varsta=cin.nextInt();
        System.out.print("Buna, " + nume + " de " + varsta + " kg");
    }
}