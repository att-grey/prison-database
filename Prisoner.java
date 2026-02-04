
/**
 * Auto Generated Java Class.
 */
import java.util.*;
public class Prisoner {
  
  //put globals here 
  
  public static int[] gPrisoner;
  public static int gMAX_CENTERS;
  public static final Scanner gSCANNER = new Scanner(System.in);
  public static String gERROR = "ERROR, you need to enter a valid value based on the next message.";
  
  public static void main(String[] args) { 
   System.out.println("Spring 2024 - UTSA - CS1083 - Section 004 - Project 2 - Prisoner - written by GREY DI ROCCO");
   System.out.println();
    System.out.print("Please, enter the initial number of detention centers in the database (Max 12): ");
    gMAX_CENTERS = gSCANNER.nextInt();
    
  
   while (gMAX_CENTERS >12 || gMAX_CENTERS <0){
      System.out.println(gERROR);
      System.out.println("Please, enter the initial number of detention centers in the database (Max 12)");
      gMAX_CENTERS = gSCANNER.nextInt();
    }
    System.out.println();
    gPrisoner = new int[gMAX_CENTERS];//initialize AFTER getting valid input
    
    while(true){
      //print main menu
      String menu = new String("MAIN MENU\n0 - Clear centers, 1 - List centers, 2 - Add/Subtract prisoners, 3 - Add new center, 4 - Center analysis, 5 - Exit\nSelect an option: ");
      System.out.println(menu);
    
    int choice = gSCANNER.nextInt();
      if(choice == 0){
        clear();
        System.out.println();
      }
      else if(choice == 1){
       list();
       System.out.println();
      }
      else if(choice == 2){
       addSub();
       System.out.println();
      }
      else if(choice == 3){
       append();
       System.out.println();
      }
     else if(choice == 4){
        analysis();
        System.out.println();
      }
     else if(choice == 5){
        System.out.println("Thank you for using the Prisoner detention center program!");
        break;
      }
  }
  }
    //methods
  public static void list(){
    for (int i = 0; i < gPrisoner.length; i++){
     System.out.println("Center[" + i + "] : " + gPrisoner[i]);
  }
  } //end of method
  
  public static void clear(){
   for (int i = 0; i < gMAX_CENTERS; i++){
      gPrisoner[i] = 0;
    }
  } //end method
  
  public static void analysis(){
     int centers = gMAX_CENTERS;
     System.out.println("Occupany Classification Summary");
        int under = 0;
        int justRight = 0;
        int closeToOver = 0;
        int full = 0;
        int over = 0;

        for(int i = 0; i < centers; i++){
          int population = gPrisoner[i];
          if(population <= 50){
            under++;
          }
          if(population > 50 && population <= 150){
            justRight++;
          }
          else if(population > 150 && population <= 200){
            closeToOver++;
          }
          else if(population == 200){
            full++;
          }
          else if(population > 200){
            over++;
          }
        }
      System.out.println("Under capacity        : " + under);
      System.out.println("Just right            : " + justRight);
      System.out.println("Close to over capacity: " + closeToOver);
      System.out.println("Full capacity         : " + full);
      System.out.println("Over capacity         : " + over);
  } //end method
  
  public static void addSub(){
    System.out.println("Enter the index (0 to " + (gPrisoner.length  -1) + ")");
    int edit = gSCANNER.nextInt();
    while (edit < 0 || edit > gPrisoner.length -1){
      System.out.println(gERROR);
      System.out.println("Enter the index (0 to " + (gPrisoner.length -1) + ")");
      edit = gSCANNER.nextInt();
    }
    System.out.println("The current occupancy of the center at index " + edit + " is: " + gPrisoner[edit]);
    System.out.println("Enter the number of prisoners in this operation (0 - 200) : ");
    int movePrisoners = gSCANNER.nextInt();
    while (movePrisoners < 0 || movePrisoners > 200){
      System.out.println(movePrisoners);
      System.out.println(gERROR);
      System.out.println("The current occupancy of the center at index " + edit + " is: " + gPrisoner[edit]);
      System.out.println("Enter the number of prisoners in this operation (0 - 200) : ");
      
      movePrisoners = gSCANNER.nextInt();
      
    }
      System.out.println("Are the prisoners added to the center at index " + edit + "? (Y/N): ");
      String operation = gSCANNER.next();
      while(!operation.equals("Y") && !operation.equals("N")){
        System.out.println(gERROR);
        System.out.println("Are the prisoners added to the center at index " + edit + "? (Y/N): ");
        operation = gSCANNER.next();
      }
      if(operation.equals("Y")){
        gPrisoner[edit] += movePrisoners;
      }
       if(operation.equals("N")){
         if(movePrisoners < gPrisoner[edit]){
           gPrisoner[edit] -= movePrisoners;
         }
        else System.out.println("ERROR, you can't subtract more prisoners than the inmates at center at index " + edit +". Try again");
      }
  }//end method
    public static int[] append(){
      System.out.println("Enter the number of prisoners to assign to the new center (0-200) : ");
      int newPrisoners = gSCANNER.nextInt();  
         
         //add center/index
      int[] newPrisonerArray = new int[gPrisoner.length + 1];
      if(newPrisoners > 0 && newPrisoners <= 200){  
      //copy old to new
      for (int i = 0; i < gPrisoner.length; i++) {
          newPrisonerArray[i] = gPrisoner[i];
        }
      // assign pop for new center
      newPrisonerArray[newPrisonerArray.length - 1] = newPrisoners;
           }
        else {
          System.out.println(gERROR); 
          System.out.println("Enter the number of prisoners to assign to the new center (0-200) : ");
          newPrisoners = gSCANNER.nextInt();  
           }
          return newPrisonerArray;
       } //end method 
  
}