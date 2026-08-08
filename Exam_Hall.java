import java.util.Scanner;
public class Exam_Hall {
    public static void checkDuplicateSeats(int[] seatNumbers){
        //sorting
        for(int i=0;i<seatNumbers.length-1;i++){
            int min=i;
            for(int j=i+1;j<seatNumbers.length;j++){
                if(seatNumbers[j]<seatNumbers[min]){
                    min=j;
                }
            }
            int temp=seatNumbers[min];
            seatNumbers[min]=seatNumbers[i];
            seatNumbers[i]=temp;
        }
        boolean ans=true;
        for(int i=0;i<seatNumbers.length-1;i++){
            if(seatNumbers[i]==seatNumbers[i+1]){
                ans=false;
                break;
            }
        }
        if(ans){
            System.out.println("No Duplicates Found");
        }
        else{
            System.out.println("Duplicates Found");
        }
}   
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number of seats:");
        int seats=sc.nextInt();
        int[] seatNumbers=new int[seats];
        System.out.println("Enter seatnumbers:");
        for(int i=0;i<seatNumbers.length;i++){
            seatNumbers[i]=sc.nextInt();
        }
        checkDuplicateSeats(seatNumbers);
        sc.close();
    }
}