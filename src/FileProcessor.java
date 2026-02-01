import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.function.Predicate;

public class FileProcessor {


    public static long process(Path file, Predicate<String> filter) throws IOException {

        long count = 0;

        try (
                InputStream is = new FileInputStream(file.toFile());
                InputStreamReader isr = new InputStreamReader(
                        skipUtf8Bom(is),
                        StandardCharsets.UTF_8
                );
                BufferedReader reader = new BufferedReader(isr)
        ) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (filter.test(line)) {
                    count++;
                }
            }
        }

        return count;
    }


    private static InputStream skipUtf8Bom(InputStream is) throws IOException {
        PushbackInputStream pb = new PushbackInputStream(is, 3);
        byte[] bom = new byte[3];

        int read = pb.read(bom);
        if (read == 3 &&
                bom[0] == (byte) 0xEF &&
                bom[1] == (byte) 0xBB &&
                bom[2] == (byte) 0xBF) {
            return pb;
        }

        if (read > 0) {
            pb.unread(bom, 0, read);
        }
        return pb;
    }
}
