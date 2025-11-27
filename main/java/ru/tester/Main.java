package ru.tester;

import java.util.List;

public class Main {
    public static void printObject(Measurable measurableObject) {
        System.out.println(measurableObject.getLength());
    }

    public static void main(String[] args) {
        Dot dot1 = new Dot(1, 3);
        Dot dot2 = new Dot(1, 3);
        Dot dot3 = new Dot(5, 8);
        Dot dot4 = new Dot(10, 11);
        Dot dot5 = new Dot(15, 19);

        System.out.println("Задание 1");
        System.out.println("Dot1" + dot1);
        System.out.println("Dot2" + dot2);
        System.out.println("Dot3" + dot3);

        System.out.println(dot1.equals(dot2));
        System.out.println(dot1.equals(dot3));
        System.out.println(dot2.equals(dot3));

        //Задача 2
        Line line1 = new Line(dot1, dot3);
        Line line2 = new Line(dot4, dot5);
        Line line3 = new Line(dot3, dot4);
        System.out.println(" ");
        System.out.println("Задание 2");
        System.out.println("Линия 3 " + line1);

        dot3.x = 20;
        dot3.y = 25;
        dot4.x = 30;
        dot4.y = 35;
        System.out.println("Линия 3 после изменений " + line3);

        double lenghtAllLines = line1.getLength() + line2.getLength() + line3.getLength();
        System.out.println("Длина всех линий: " + lenghtAllLines);

        //Задание 3
        Dot dot6 = new Dot(1, 5);
        Dot dot7 = new Dot(2, 8);
        Dot dot8 = new Dot(5, 3);
        Dot dot9 = new Dot(8, 9);

        PolyLine polyLine = new PolyLine();
        polyLine.addDots(dot6);
        polyLine.addDots(dot7);
        polyLine.addDots(dot8);
        polyLine.addDots(dot9);
        System.out.println(" ");
        System.out.println("Задание 3");
        System.out.println(polyLine);

        double lenghtPolyLines = polyLine.getLength();
        System.out.println("Длина Ломаной: " + lenghtPolyLines);

        List<Line> lines = polyLine.getLines();
        double massLines = 0;
        for (Line line : lines) {
            massLines += line.getLength();
        }
        System.out.println("Массив ломанной: " + massLines);
        System.out.println("Длины совпадают? " + (Math.abs(lenghtPolyLines - massLines) < 0.0001));

        dot7.x = 12;
        System.out.println(" ");
        System.out.println("Новая точка: " + dot7);
        System.out.println("Ломаная после изменений: " + polyLine);
        System.out.println("Конец первой линии массива: " + lines.get(0).endDot.toString());
        System.out.println("Начало второй линии массива: " + lines.get(1).startDot.toString());
        System.out.println("Длина ломанной после изменений: " + polyLine.getLength());

        System.out.println("-------------");
        System.out.println("Задание ООП 2");
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(polyLine.dots);
        System.out.println(closedPolyLine.getLength());

        printObject(polyLine);
        printObject(closedPolyLine);
    }
}