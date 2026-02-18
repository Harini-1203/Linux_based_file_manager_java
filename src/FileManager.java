import java.io.IOException;

public interface FileManager {
     void mv(String oldName, String newName) throws IOException;
     void touch(String name) throws IOException;
     void rm(String name) throws IOException;
     void ls() throws IOException;
     void mkdir(String name) throws IOException;
     void rmdir(String name) throws IOException;
     void cat(String name) throws IOException;
}

