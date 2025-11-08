package hw_09.facade;

public class FacadeDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Facade ===\n");
        
        TV tv = new TV();
        AudioSystem audioSystem = new AudioSystem();
        DVDPlayer dvdPlayer = new DVDPlayer();
        GameConsole gameConsole = new GameConsole();
        
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(tv, audioSystem, dvdPlayer, gameConsole);
        
        System.out.println("--- Сценарий 1: Просмотр фильма ---");
        homeTheater.watchMovie();
        
        System.out.println("--- Регулировка громкости ---");
        homeTheater.setVolume(80);
        System.out.println();
        
        System.out.println("--- Завершение просмотра фильма ---");
        homeTheater.endMovie();
        
        System.out.println("--- Сценарий 2: Запуск игры ---");
        homeTheater.playGame("The Last of Us");
        
        System.out.println("--- Сценарий 3: Прослушивание музыки ---");
        homeTheater.listenToMusic();
        
        System.out.println("--- Регулировка громкости для музыки ---");
        homeTheater.setVolume(65);
        System.out.println();
    }
}