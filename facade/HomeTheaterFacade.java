package hw_09.facade;

public class HomeTheaterFacade {
    private TV tv;
    private AudioSystem audioSystem;
    private DVDPlayer dvdPlayer;
    private GameConsole gameConsole;
    
    public HomeTheaterFacade(TV tv, AudioSystem audioSystem, DVDPlayer dvdPlayer, GameConsole gameConsole) {
        this.tv = tv;
        this.audioSystem = audioSystem;
        this.dvdPlayer = dvdPlayer;
        this.gameConsole = gameConsole;
    }
    
    public void watchMovie() {
        System.out.println("Подготовка к просмотру фильма...");
        tv.on();
        audioSystem.on();
        audioSystem.setVolume(70);
        dvdPlayer.play();
        System.out.println("Система готова к просмотру фильма!\n");
    }
    
    public void endMovie() {
        System.out.println("Выключение системы...");
        dvdPlayer.stop();
        audioSystem.off();
        tv.off();
        System.out.println("Система выключена!\n");
    }
    
    public void playGame(String gameName) {
        System.out.println("Подготовка к запуску игры...");
        tv.on();
        audioSystem.on();
        audioSystem.setVolume(60);
        gameConsole.on();
        gameConsole.startGame(gameName);
        System.out.println("Игра запущена!\n");
    }
    
    public void listenToMusic() {
        System.out.println("Подготовка к прослушиванию музыки...");
        tv.on();
        tv.setAudioInput();
        audioSystem.on();
        audioSystem.setVolume(50);
        System.out.println("Система готова к прослушиванию музыки!\n");
    }
    
    public void setVolume(int level) {
        audioSystem.setVolume(level);
    }
}