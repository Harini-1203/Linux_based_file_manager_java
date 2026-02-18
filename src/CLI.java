import java.io.IOException;
import java.util.Scanner;

public class CLI {
    String dir;
    String inp;
    FileManager fm;

    CLI(String dir){
        this.dir=dir;
        fm=new LocalFileManager(dir);
    }
    boolean process(String inp){
        try {
            String[] arr = inp.trim().split("\\s+");

            switch (arr[0]) {
                case "rm":
                    fm.rm(arr[1]);
                    break;
                case "ls":
                    fm.ls();
                    break;
                case "mv":
                    fm.mv(arr[1],arr[2]);
                    break;
                case "touch":
                    fm.touch(arr[1]);
                    break;
                case "mkdir":
                    fm.mkdir(arr[1]);
                    break;
                case "rmdik":
                    fm.rmdir(arr[1]);
                    break;
                case "cat":
                    fm.cat(arr[1]);
                    break;
                case "exit":
                    return false;
                default:
                    System.out.println("invalid command");
            }
        }
        catch (ArrayIndexOutOfBoundsException | IOException e){
            System.out.println(e.fillInStackTrace());
        }
        return true;
    }

}
