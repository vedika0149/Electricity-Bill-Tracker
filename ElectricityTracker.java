import java.util.Scanner;
import java.util.ArrayList;

class Bill {
    String month;
    int bill;
    String Season;
    int Units;

    public void UsageComparison(){
    }

}
public class ElectricityTracker {
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);

        System.out.println();
        System.out.println("-----Welcome to Electricity Bill Tracker-----\n");

        System.out.println("Enter the 4 months for which you want to track the electricity bill:\neg:Aug");

        ArrayList<String> List =new ArrayList<>();
        for(int i=0;i<=3;i++){
        String months=sc.next();
        List.add(months);}

        ArrayList<Integer> UnitsList=new ArrayList<>();   //ArrayList Created for storing the user input of Units Consumed for each month for future comparison

        //System.out.println(List);
        for(int i=0;i<List.size();i++){

            System.out.println();

            System.out.println("Enter the units consumed for "+List.get(i)+":");
            int Units=sc.nextInt();                            //User input for units consumed for each month
            UnitsList.add(Units);                         //Stores the User inputs of Units Consumed for Future Comparison

            System.out.println();

            int bill=Units*5; //Rupees 5 per unit
            System.out.println("->Estimated Bill for " +List.get(i) + ": Rs." + bill); //calculating the bill and printing the estimated bill for that month 

            //Determining the season based on the month
            if(List.get(i).equalsIgnoreCase("Dec") || List.get(i).equalsIgnoreCase("Jan") || List.get(i).equalsIgnoreCase("Feb")){
                System.out.println("->Season : Winter");
            }
            else if(List.get(i).equalsIgnoreCase("Mar") || List.get(i).equalsIgnoreCase("Apr") || List.get(i).equalsIgnoreCase("May") || List.get(i).equalsIgnoreCase("Jun")){
                System.out.println("->Season : Summer");
            }
            else if(List.get(i).equalsIgnoreCase("Jul") || List.get(i).equalsIgnoreCase("Aug") || List.get(i).equalsIgnoreCase("Sep")){
                System.out.println("->Season : Monsoon");
            }
            else if(List.get(i).equalsIgnoreCase("Oct") || List.get(i).equalsIgnoreCase("Nov")){
                System.out.println("->Season :Autumn");
            }
            else{
                System.out.println("Invalid Month");
            }

                System.out.println();
        
        }
        
        {
            for(int i=0 ; i<UnitsList.size()-1 ; i++){
                
            if(UnitsList.get(i)>UnitsList.get(i+1)){
                System.out.println("Highest usage in "+List.get(i)+ " than "+List.get(i+1));
            }
            else{
                System.out.println("Highest usage in "+List.get(i+1)+ " than "+List.get(i));
            }
        
        }
    }  
}
}