package structural.composite.best;

public interface FileSystemItem {
    int getSize();
    void printStructure(String indent);
    void delete();
}
