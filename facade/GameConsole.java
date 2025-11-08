package hw_09.facade;

public class GameConsole {
    public void on() {
        System.out.println("Игровая консоль включена");
    }
    
    public void startGame(String gameName) {
        System.out.println("Игровая консоль: запуск игры '" + gameName + "'");
    }
}