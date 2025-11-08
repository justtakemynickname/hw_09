package hw_09.facade;

public class TV {
    public void on() {
        System.out.println("TV включен");
    }
    
    public void off() {
        System.out.println("TV выключен");
    }
    
    public void selectChannel(int channel) {
        System.out.println("TV: выбран канал " + channel);
    }
    
    public void setAudioInput() {
        System.out.println("TV: установлен аудиовход");
    }
}