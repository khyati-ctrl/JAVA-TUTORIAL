package org.example.Tutorial03;
import java.util.Scanner;

public class AttendanceRecord {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);

        int attendance[]= new int[7];
        int count=0;

        System.out.println("Enter attendance for 7 days (1 = Present, 0 = Absent):");
        for(int i=0;i<7;i++){
            attendance[i]= sc.nextInt();
            if(attendance[i]==1){
                count++;
            }
        }

        double percent = (count / 7.0) * 100;

        System.out.println("Total no. of present days: "+count);
        System.out.println("Attendance : " + percent + "%");
        if (percent >= 75) {
            System.out.println("Eligible for Exam");
        } else {
            System.out.println("Not Eligible");
        }

        sc.close();
    }
}
