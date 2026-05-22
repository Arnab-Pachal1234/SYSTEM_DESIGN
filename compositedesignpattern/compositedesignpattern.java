import java.util.*;
public class compositedesignpattern {

    interface filesystem
    {
        void ls();
        void openall();
        void getsize();
        void getname();
        
    }

        class File implements filesystem
        {
            String name;
            int size;
    
            public File(String name, int size) {
                this.name = name;
                this.size = size;
            }
    
            @Override
            public void ls() {
                System.out.println(name);
            }
    
            @Override
            public void openall() {
                System.out.println("Opening file: " + name);
            }
    
            @Override
            public void getsize() {
                System.out.println("Size of file " + name + ": " + size + " bytes");
            }
    
            @Override
            public void getname() {
                System.out.println("File name: " + name);
            }
        }
    
        class Folder implements filesystem
        {
            String name;
            List<filesystem> contents;
    
            public Folder(String name) {
                this.name = name;
                this.contents = new ArrayList<>();
            }
    
            public void add(filesystem fs) {
                contents.add(fs);
            }
    
            @Override
            public void ls() {
                System.out.println(name + "/");
                for (filesystem fs : contents) {
                    fs.ls();
                }
            }
    
            @Override
            public void openall() {
                System.out.println("Opening directory: " + name);
                for (filesystem fs : contents) {
                    fs.openall();
                }
            }
    
            @Override
            public void getsize() {
                int totalSize = 0;
                for (filesystem fs : contents) {
                    if (fs instanceof File) {
                        totalSize += ((File) fs).size;
                    } else if (fs instanceof Folder) {
                        ((Folder) fs).getsize();
                    }
                }
                System.out.println("Total size of directory " + name + ": " + totalSize + " bytes");
            }
    
            @Override
            public void getname() {
                System.out.println("Directory name: " + name);
            }
        }
    public static void main(String[] args) {
        compositedesignpattern cd = new compositedesignpattern();
        Folder root = cd.new Folder("root");
        File file1 = cd.new File("file1.txt", 100);
        File file2 = cd.new File("file2.txt", 200);
        root.add(file1);
        root.add(file2);
        Folder subFolder = cd.new Folder("subfolder");
        File file3 = cd.new File("file3.txt", 300);
        subFolder.add(file3);
        root.add(subFolder);
        root.ls();
        root.openall();
        root.getsize();
        root.getname();
    }
}