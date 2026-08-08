import java.util.Scanner;
public class Warehouse_Inventory {
    public static void analyzeInventory(int[] sectionA, int[] sectionB){
        //total for sectionA
        int total_a=0;
        for(int i=0;i<sectionA.length;i++){
            total_a+=sectionA[i];
        }
        System.out.println("Section A total: "+total_a);
        //total for sectionB
        int total_b=0;
        for(int i=0;i<sectionB.length;i++){
            total_b+=sectionB[i];
        }
        System.out.println("Section B total: "+total_b);
        if(total_a==total_b){
            System.out.println("Balanced");
        }
        else{
            System.out.println("Not Balanced");
        }
        int higest=0;
        int index=-1;
        char section='n';
        //search in SectionA
        for(int i=0;i<sectionA.length;i++){
            if(sectionA[i]>higest){
                higest=sectionA[i];
                index=i+1;
                section='a';
            }
            if(sectionB[i]>higest){
                higest=sectionB[i];
                index=i+1;
                section='b';
            }
        }
        System.out.println("Highest Quantity: "+higest);
        if(section=='a'){
            System.out.println("Section A");
            System.out.println("index :"+index);
        }
        else{
             System.out.println("Section B");
            System.out.println("index :"+index);
        }

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int size;
        System.out.println("Enter the size of Section:");
        size=sc.nextInt();
        System.out.println("Enter the Quantity into SectionA:");
        int sectionA[]=new int[size];
        int sectionB[]=new int[size];
        for(int i=0;i<size;i++){
            sectionA[i]=sc.nextInt();
        }
        System.out.println("Enter the Quantity into SectionB:");
        for(int i=0;i<size;i++){
            sectionB[i]=sc.nextInt();
        }
        analyzeInventory(sectionA, sectionB);
        sc.close();
    }
}