import java.io.*;
import java_cup.runtime.*;

public class TestLangCompiler {
    public static void main(String[] args) throws Exception {
        // Resolve input .test file (arg0 or common defaults)
        String path = args != null && args.length > 0 ? args[0] : "example.test";
        File f = new File(path);
        if (!f.exists()) {
            File alt = new File("testcases/example.test");
            if (alt.exists()) {
                f = alt;
            } else {
                throw new FileNotFoundException("Could not find input test file: " + path);
            }
        }
        FileReader fileReader = new FileReader(f);
        Lexer lexer = new Lexer(fileReader);  // JFlex Lexer
        parser p = new parser(lexer);  // CUP Parser

        // Parse the input and generate the Java test class
        try {
            p.parse();

            // Generate the Java test class (GeneratedTests.java)
            FileWriter writer = new FileWriter("GeneratedTests.java");
            writer.write(p.getGeneratedTests());
            writer.close();
        } catch (Exception ex) {
            // Parser already printed a clear error (if any). Suppress stack trace.
            return;
        }
    }
}
