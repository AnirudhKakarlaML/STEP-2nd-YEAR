import java.util.*;
public class Signal_Streak {
    public static void findLongestStreak(String signalLog){
        int i=0;
        char colour='a';
        int streak=0;
        int count=0;
        for(int j=i+1;j<signalLog.length();j++){
            if(signalLog.charAt(i)==signalLog.charAt(j)){
                count++;
                if(count>streak){
                    streak=count;
                    colour=signalLog.charAt(i);
                }
            }
            else{
                i=j;
                count=0;
            }
        }
        streak+=1;
        System.out.println("Longest Streak: "+colour+" repeated "+streak+" times");
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the pattern:");
        String signalLog=sc.nextLine();
        findLongestStreak(signalLog);
        sc.close();
    }
}