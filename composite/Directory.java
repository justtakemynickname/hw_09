package hw_09.composite;

import java.util.ArrayList;
import java.util.List;

public class Directory extends FileSystemComponent {
    private List<FileSystemComponent> components;
    
    public Directory(String name) {
        super(name);
        this.components = new ArrayList<>();
    }
    
    @Override
    public void add(FileSystemComponent component) {
        if (!components.contains(component)) {
            components.add(component);
        } else {
            System.out.println("Компонент '" + component.getName() + "' уже существует в папке '" + name + "'");
        }
    }
    
    @Override
    public void remove(FileSystemComponent component) {
        if (components.contains(component)) {
            components.remove(component);
        } else {
            System.out.println("Компонент '" + component.getName() + "' не найден в папке '" + name + "'");
        }
    }
    
    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + "Папка: " + name);
        
        for (FileSystemComponent component : components) {
            component.display(depth + 1);
        }
    }
    
    @Override
    public int getSize() {
        int totalSize = 0;
        for (FileSystemComponent component : components) {
            totalSize += component.getSize();
        }
        return totalSize;
    }
}