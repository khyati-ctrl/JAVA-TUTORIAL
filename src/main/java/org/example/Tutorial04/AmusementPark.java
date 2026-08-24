package org.example.Tutorial04;

class Ride{
    int rideNumber;
    String rideName;
    public Ride(int no,String name){
        rideNumber=no;
        rideName=name;
    }
}

public class AmusementPark {
    public static void main(String[] args){
        Ride[] rides= new Ride[5];

        rides[0]=new Ride(1,"Roller Coaster");
        rides[1]=new Ride(2,"Ferris Wheel");
        rides[2]=new Ride(3,"Bumper Cars");
        rides[3]=new Ride(4,"Water Ride");
        rides[4]=new Ride(5,"Haunted House");

        for(int i=1;i<=5;i++){
            System.out.println(rides[i-1].rideName+": "+"*".repeat(i));
        }
    }
}
