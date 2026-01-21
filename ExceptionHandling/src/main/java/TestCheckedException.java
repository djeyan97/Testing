import java.io.*;

public class TestCheckedException {

        private static FileInputStream file = null;
        static InputStreamReader inputStream = null;
        static BufferedReader br = null;

    public static void main(String[] args) throws IOException {
        try {
            file = new FileInputStream("C:\\Users\\dalagarsamy\\IdeaProjects\\Junit\\ExceptionHandling\\src\\main\\resources\\txt");
            inputStream = new InputStreamReader(file);
            br = new BufferedReader(inputStream);

            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        } finally {
            br.close();
        }

    }
}
