import java.util.*;
public class main{
    static interface DocumentEditor{
        void accept(Ivisitor v);
    }
    static interface Ivisitor{
        void visit(Textfile t);
        void visit(Imagefile img);
        void visit(Videofile vid);
    }
    class Textfile implements DocumentEditor{
        String fileName;
        Textfile(String fileName){
            this.fileName = fileName;
        }
        @Override
        public void accept(Ivisitor v){
            v.visit(this);
        }
    }
    class Imagefile implements DocumentEditor{
        String fileName;
        Imagefile(String fileName){
            this.fileName = fileName;
        }
        @Override
        public void accept(Ivisitor v){
            v.visit(this);
        }
}
    class Videofile implements DocumentEditor{
        String fileName;
        Videofile(String fileName){
            this.fileName = fileName;
        }
        @Override
        public void accept(Ivisitor v){
            v.visit(this);
        }
}
        class CompressorVisitor implements Ivisitor{
            @Override
            public void visit(Textfile t){
                System.out.println("Compressing text file: " + t.fileName);
            }
            @Override
            public void visit(Imagefile img){
                System.out.println("Compressing image file: " + img.fileName);
            }
            @Override
            public void visit(Videofile vid){
                System.out.println("Compressing video file: " + vid.fileName);
            }
        }
        class EncryptorVisitor implements Ivisitor{
            @Override
            public void visit(Textfile t){
                System.out.println("Encrypting text file: " + t.fileName);
            }
            @Override
            public void visit(Imagefile img){
                System.out.println("Encrypting image file: " + img.fileName);
            }
             @Override
            public void visit(Videofile vid){
                System.out.println("Encrypting Video file: " + vid.fileName);
            }
        }
  public static void main(String[] args) {
    main m = new main();
    List<DocumentEditor> docs = new ArrayList<>();
    docs.add(m.new Textfile("resume.txt"));
    docs.add(m.new Imagefile("photo.png"));
    docs.add(m.new Videofile("clip.mp4"));
    Ivisitor compressor = m.new CompressorVisitor();
    Ivisitor encryptor = m.new EncryptorVisitor();
    for(DocumentEditor d : docs){
        d.accept(compressor);
        d.accept(encryptor);
    }
    
    
  }
}