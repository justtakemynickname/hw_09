package hw_09.composite;

public class CompositeDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Composite ===\n");
        
        File file1 = new File("document.txt", 10);
        File file2 = new File("photo.jpg", 150);
        File file3 = new File("video.mp4", 2000);
        File file4 = new File("music.mp3", 500);
        File file5 = new File("report.pdf", 75);
        
        Directory root = new Directory("Root");
        Directory documents = new Directory("Documents");
        Directory media = new Directory("Media");
        Directory music = new Directory("Music");
        
        root.add(file1);
        root.add(documents);
        root.add(media);
        
        documents.add(file5);
        
        media.add(file2);
        media.add(file3);
        media.add(music);
        
        music.add(file4);
        
        System.out.println("--- Структура файловой системы ---");
        root.display(0);
        
        System.out.println("\n--- Размер корневой папки ---");
        System.out.println("Общий размер: " + root.getSize() + " KB");
        
        System.out.println("\n--- Размер папки Media ---");
        System.out.println("Общий размер: " + media.getSize() + " KB");
        
        System.out.println("\n--- Размер папки Documents ---");
        System.out.println("Общий размер: " + documents.getSize() + " KB");
        
        System.out.println("\n--- Попытка добавить существующий файл ---");
        root.add(file1);
        
        System.out.println("\n--- Удаление файла из папки ---");
        root.remove(file1);
        System.out.println("Файл удален. Новая структура:");
        root.display(0);
        System.out.println("Новый размер Root: " + root.getSize() + " KB");
        
        System.out.println("\n--- Попытка удалить несуществующий файл ---");
        root.remove(file1);
        
        System.out.println();
    }
}