import java.io.IOException;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String dir="files/";
        System.out.println("now you can enter commands");

        CLI cli=new CLI(dir);
        boolean loop=true;
        while (loop){
            System.out.print(">>");
            String inp= sc.nextLine();
            loop=cli.process(inp);
        }

    }
}