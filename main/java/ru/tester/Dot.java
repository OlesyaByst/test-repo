package ru.tester;

public class Dot {
    public int x;
    public int y;
    public Dot(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public String toString() {
        return "{" + x + ";" + y + "}";
    }
    public boolean equals(Object o) { //параметр, который метод equals() получает на вход.
        if (this == o) return true; //стандартный, обязательный шаблон, который используется в начале любого правильно переопределенного метода equals(). Они служат для повышения эффективности и безопасности сравнения.
        if (o == null || getClass() != o.getClass()) return false;
        Dot dot = (Dot) o; //это безопасный способ превратить общий объект обратно в объект нашего конкретного класса, чтобы сравнить его внутренние данные (координаты X и Y).
        return this.x== dot.x && this.y == dot.y;

    }
}

