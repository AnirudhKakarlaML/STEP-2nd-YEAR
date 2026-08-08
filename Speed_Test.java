import java.util.*;
public class Speed_Test{
    public static void checkTypingAccuracy(String original, String typed){
        int count=0;
        float accuracy;
        int first_miss=-1;
        for(int i=0;i<original.length();i++){
            if(original.charAt(i)==typed.charAt(i)){
                count++;
            }
            if(first_miss==-1 && (original.charAt(i)!=typed.charAt(i))){
                first_miss=i+1;
            }
        }
        accuracy=((float)count/original.length())*100;
        System.out.println("Matched: "+count+"/"+original.length());
        System.out.printf("Accuracy: %.2f \n",accuracy);
        if(first_miss==-1){
            System.out.println("No Mismatches");
        }
        else{
            System.out.println("First Mismatch is at "+first_miss+" postion");
        }
    }

public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    String original;
    String typed;
    System.out.println("Enter the original string:");
    original=sc.nextLine();
    System.out.println("Enter the typed string:");
    typed=sc.nextLine();
    checkTypingAccuracy(original,typed);
    sc.close();
} 
}
