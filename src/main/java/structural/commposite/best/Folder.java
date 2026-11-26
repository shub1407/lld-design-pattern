package structural.commposite.best;

import java.util.ArrayList;
import java.util.List;

public class Folder implements FileSystemItem{
    private String name;
    private List<FileSystemItem> contents = new ArrayList<>();
    public Folder(String name)
    {
        this.name = name;
    }
    public void add(FileSystemItem item)
    {
        contents.add(item);
    }
    @Override
    public int getSize() {
        int total = 0;
        for(FileSystemItem item : contents)
            total += item.getSize();
        return total;
    }

    @Override
    public void printStructure(String indent) {
        System.out.println(indent+name+"/");
        for(FileSystemItem item : contents)
        {
            item.printStructure(indent+"  ");
        }
    }

    @Override
    public void delete() {
        for( FileSystemItem item : contents)
            item.delete();
        System.out.println("Deleting folder: "+name);
    }
}
