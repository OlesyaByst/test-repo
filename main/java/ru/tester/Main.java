package ru.tester;

import ru.tester.Dot;
import ru.tester.Line;

public class Main {
    public static void main(String[] args) {
        Dot dot1 = new Dot(1, 3);
        Dot dot2 = new Dot(1, 3);
        Dot dot3 = new Dot(5, 8);
        Dot dot4 = new Dot(10, 11);
        Dot dot5 = new Dot(15, 19);

        System.out.println("Dot1"+dot1.toString());
        System.out.println("Dot2"+dot2.toString());
        System.out.println("Dot3"+dot3.toString());
        System.out.println("---------------");

        System.out.println(dot1.equals(dot2));
        System.out.println(dot1.equals(dot3));
        System.out.println(dot2.equals(dot3));
        System.out.println("---------------");

        //Задача 2
        Line line1 = new Line(dot1, dot3);
        Line line2 = new Line(dot4, dot5);
        Line line3 = new Line(dot3, dot4);

        System.out.println("Линия 3 "+line1.toString());

        dot3.x=20;
        dot3.y=25;
        dot4.x=30;
        dot4.y=35;
        System.out.println("Линия 3 после изменений "+line3.toString());

        double lenghtAllLines= line1.getLength()+line2.getLength()+line3.getLength();
        System.out.println("Длина всех линий: "+ lenghtAllLines);

    }
}