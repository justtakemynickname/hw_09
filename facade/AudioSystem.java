package hw_09.facade;

public class AudioSystem {
    private int volume;
    
    public AudioSystem() {
        this.volume = 50;
    }
    
    public void on() {
        System.out.println("Аудиосистема включена");
    }
    
    public void off() {
        System.out.println("Аудиосистема выключена");
    }
    
    public void setVolume(int level) {
        this.volume = level;
        System.out.println("Аудиосистема: громкость установлена на " + level);
    }
    
    public int getVolume() {
        return volume;
    }
}