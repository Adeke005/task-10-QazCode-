import java.nio.file.Path;

public class Main {

    public static void main(String[] args) throws Exception {


        System.out.println("Working dir: " + System.getProperty("user.dir"));

        Path file = Path.of(System.getProperty("user.dir"), "big.log");

        long errors = FileProcessor.process(
                file,
                line -> line.contains("ERROR")
        );

        System.out.println("ERROR lines count = " + errors);
    }
}
