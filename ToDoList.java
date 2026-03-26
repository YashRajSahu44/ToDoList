import java.util.ArrayList;
import java.util.Scanner;

class ToDoList{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> tasks = new ArrayList<>();

        while (true) {
          System.out.println("\n # To-Do List");
          System.out.println("\n 1.Create Notes");
          System.out.println("\n 2.Look at your Notes");
          System.out.println("\n 3.Delete Note");
          System.out.println("\n 4.Quit ");
          System.out.println("\n ||Select The option||");


          int choice = sc.nextInt();
          sc.nextLine();  // CONSUMES LEFTOVER

         // Entering the tasks

          switch(choice){
            case 1:
                System.out.println("Enter The Note");
                String task = sc.nextLine();
                tasks.add(task);
            System.out.println("Notes Added !");
            break ; 

            // Looking at the tasks

            case 2:
              System.out.println("\nYour Notes");
                 if(tasks.isEmpty()){
                  System.out.println("No Notes Available !");
                 }else{
                  for(int i = 0 ; i<tasks.size(); i++){
                    System.out.println(( i + 1) + " " + tasks.get(i));
                  }
                 }
                 break;

                 // Deleteing the task

                 case 3: 
                   if(tasks.isEmpty()){
                    System.out.println("No Note To Remove !");
                   }else{
                    System.out.println("Enter Note Number To Remove");
                    int removeIndex = sc.nextInt();

                    if(removeIndex >= 1 && removeIndex <= tasks.size()){
                           tasks.remove(removeIndex - 1);
                           System.out.println("Note Removed");
                    }else{
                      System.out.println("Invalid Note Number");
                    }
                   }
                   break;

                   // Exiting the code


                   case 4: 
                   System.out.println("Exiting....GOODBYE !");
                   return;

                   default:
                    System.out.println("Invalid Chooice ! Try Again.");
               
          }
        }                 
        }
    }
