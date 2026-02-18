import java.io.IOException;
import java.nio.file.*;
import java.util.stream.Stream;

public class LocalFileManager implements FileManager {
    private final String root;

    public LocalFileManager(String dir){
        this.root=dir;
    }

    @Override
    public void mv(String oldName, String newName) throws IOException {

            Path o = Paths.get(root + oldName);
            Path n = Paths.get(root + newName);
            Files.move(o, n);
        System.out.println("renamed!!!");

    }

    @Override
    public void touch(String name) throws IOException{
        Path path = Paths.get(root + name);
        Files.createFile(path);
        System.out.println("created!!!");
    }

    @Override
    public void rm(String name) throws IOException {
        Path path = Paths.get(root+ name);

        Files.delete(path);
        System.out.println("deleted!!");
    }

    @Override
    public void ls() throws IOException {
        Path path = Paths.get(root);
        try (Stream<Path> stream = Files.list(path)) {
            System.out.println("files in folder "+root);
            stream.forEach(p -> System.out.println(p.getFileName()));
        }
    }

    @Override
    public void mkdir(String name) throws IOException {
        Path path = Paths.get(root + name);
        Files.createDirectory(path);
        System.out.println("created folder!!");
    }

    @Override
    public void rmdir(String name) throws IOException {
        Path path = Paths.get(root+name);
        Files.delete(path);
        System.out.println("deleted");
    }

    @Override
    public void cat(String name) throws IOException {
        try{
        Path path = Paths.get(root + name);
        System.out.println("content: ");
        Files.readAllLines(path).forEach((System.out::println));}
        catch (NoSuchFileException e){
            System.out.println("no file");
        }
    }
}
