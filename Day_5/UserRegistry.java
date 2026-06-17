package Day_5;

import java.util.HashMap;
import java.util.Scanner;

public class UserRegistry {

    HashMap<Integer, String> users = new HashMap<>();


    public void displayMenu() {

        System.out.println("\n===== USER REGISTRY =====");
        System.out.println("1. Add User");
        System.out.println("2. View Users");
        System.out.println("3. Search User");
        System.out.println("4. Remove User");
        System.out.println("5. Exit");
    }


    public void addUser(Scanner sc) {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name : ");
        String name = sc.nextLine();

        users.put(id, name);

        System.out.println("User Added Successfully");
    }


    public void viewUsers() {

        if(users.isEmpty()) {

            System.out.println("No Users Found");
            return;
        }

        for(Integer key : users.keySet()) {

            System.out.println(key + " -> " + users.get(key));

        }
    }


    public void searchUser(Scanner sc) {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        if(users.containsKey(id)) {

            System.out.println("User : " + users.get(id));

        }
        else {

            System.out.println("User Not Found");

        }

    }


    public void removeUser(Scanner sc) {

        System.out.print("Enter ID : ");
        int id = sc.nextInt();

        if(users.containsKey(id)) {

            users.remove(id);

            System.out.println("User Removed Successfully");

        }
        else {

            System.out.println("User Not Found");

        }

    }



    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserRegistry ur = new UserRegistry();

        while(true) {

            ur.displayMenu();

            System.out.print("Enter Choice : ");

            try {

                int choice = sc.nextInt();

                switch(choice) {

                    case 1:

                        ur.addUser(sc);
                        break;

                    case 2:

                        ur.viewUsers();
                        break;

                    case 3:

                        ur.searchUser(sc);
                        break;

                    case 4:

                        ur.removeUser(sc);
                        break;

                    case 5:

                        System.out.println("Thank You");

                        sc.close();

                        return;

                    default:

                        System.out.println("Invalid Choice");

                }

            }

            catch(Exception e) {

                System.out.println("Invalid Input");

                sc.nextLine();

            }

        }

    }

}