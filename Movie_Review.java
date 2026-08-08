import java.util.*;
public class Movie_Review {
    public static void classifyWordLengths(String review){
        String[] words = review.split(" ");
        int shortCount = 0;
        int mediumCount = 0;
        int longCount = 0;
        for(int i=0;i<words.length;i++) {
            int length=words[i].length();
            if(length>=1&&length<=4) {
                shortCount++;
            }
            else if(length>=5&&length<=8) {
                mediumCount++;
            }
            else if(length>=9) {
                longCount++;
            }
        }

        System.out.println("Short Words: " + shortCount);
        System.out.println("Medium Words: " + mediumCount);
        System.out.println("Long Words: " + longCount);
    }
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter movie review:");
        String review;
        review=sc.nextLine();
        classifyWordLengths(review);
        sc.close();
    }
    }
