package HashGenerator;

import java.security.Security;
import java.util.Scanner;

public class Menu {
    
    private Scanner sc = new Scanner(System.in);
    private HashGenerator hg = new HashGenerator();

    public void start(){
        
        System.out.println("=========================");
        System.out.println("      HASH GENERATOR     ");
        System.out.println("=========================");

        boolean run = true;

       while (run) {
        
         System.out.println
        ( 
          "1. Generate Hash\n" + 
          "2. Compare Hashes\n" + 
          "3. Show Available Algorithms\n" +
          "4. Exit"
        );

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // used to eat the enterKey of the int scanner.
        
        switch (choice) {
            case 1:
                System.out.print("Enter the message:");
                String message = sc.nextLine();
                String algorithm = "";
                System.out.println
                (
                    "Choose Algorithm\n" + 
                        "1. MD2\n"+
                        "2. MD5\n" +
                        "3. SHA-1\n"+
                        "4. SHA-224\n"+
                        "5. SHA-256\n"+
                        "6. SHA-384\n"+
                        "7. SHA-512\n"+
                        "8. SHA-512/224\n"+
                        "9. SHA-512/256\n"+
                        "10. SHA3-224\n"+
                        "11. SHA3-256\n"+
                        "12. SHA3-384\n"+
                        "13. SHA3-512\n"
                );       
                System.out.print("Enter your choice:");
                int algorithmChoice = sc.nextInt();
                switch (algorithmChoice) {
                    case 1:
                       algorithm = "MD2";
                        break;
                    case 2:
                       algorithm = "MD5";
                        break;
                    case 3:
                        algorithm = "SHA-1";
                        break;
                    case 4:
                        algorithm = "SHA-224";
                        break;
                    case 5:
                        algorithm = "SHA-256";
                        break;
                    case 6:
                        algorithm = "SHA-384";
                        break;
                    case 7:
                        algorithm = "SHA-512";
                        break;
                    case 8:
                        algorithm = "SHA-512/224";
                        break;
                    case 9:
                        algorithm = "SHA-512/256";
                        break;
                    case 10:
                        algorithm = "SHA3-224";
                        break;
                    case 11:
                        algorithm = "SHA3-256";
                        break;
                    case 12:
                        algorithm = "SHA3-384";
                        break;
                    case 13:
                        algorithm = "SHA3-512";
                        break;
                    default:
                        System.out.println("Invalid Algorithm!");
                        break;
                }
                if(!algorithm.isEmpty()){
                    String hashOp =  hg.generateHash(message, algorithm);
                    System.out.println("Algorithm : "+algorithm);

                    System.out.println("\nGenerated Hash\n"+"-------------------------------\n"+hashOp);
                }
                
                break;
            case 2:
                System.out.print("Enter First Hash  :");
                String hash1 = sc.nextLine();
                System.out.print("Enter Second Hash :");
                String hash2 = sc.nextLine();
                if(hg.compareHash(hash1, hash2)) {
                    System.out.println("Hashes Match");
                } 
                else{
                    System.out.println("Hashes Do not Match");
                }
                break;
            case 3:
                System.out.println(Security.getAlgorithms("MessageDigest"));
                break;
            case 4:
                run = false;
                System.out.println("Thank you for using me! :)");
                break;
            default:
                System.out.println("Invalid Choice!");
                break;
        }
       }
   


       sc.close();
    }


}
