package org.example;
public class Main {
    public static void main(String[] args) {
        Sport sport = Sport.MMA;
        sport = Sport.BASKETBALL;
        System.out.println(sport.getName());
        System.out.println(sport.getDescription());
        System.out.println(sport.getOrigin());
    }

}