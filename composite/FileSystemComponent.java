package hw_09.composite;

public abstract class FileSystemComponent {
    protected String name;
    
    public FileSystemComponent(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public abstract void display(int depth);
    
    public abstract int getSize();
    
    public void add(FileSystemComponent component) {
        throw new UnsupportedOperationException("Операция не поддерживается");
    }
    
    public void remove(FileSystemComponent component) {
        throw new UnsupportedOperationException("Операция не поддерживается");
    }
}