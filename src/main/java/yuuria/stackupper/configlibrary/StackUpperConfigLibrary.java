package yuuria.stackupper.configlibrary;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.tree.ParseTreeWalker;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import yuuria.stackupper.configlibrary.core.StackUpperExtListener;
import yuuria.stackupper.language.StackUpperLexer;
import yuuria.stackupper.language.StackUpperListener;
import yuuria.stackupper.language.StackUpperParser;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;


public class StackUpperConfigLibrary {
    public static final Logger LOGGER = LoggerFactory.getLogger("StackUpperConfigLibrary");
    public static ArrayList<File> filesToParse = new ArrayList<>();

    public static void addFile(File file)
    {
        if (file.isDirectory() && file.listFiles() != null) {
            for (File fileInDir : file.listFiles()) {
                String lowercase_name = fileInDir.getName().toLowerCase();
                if (!isValidStackUpperFile(fileInDir) && isEndingAsTXT(lowercase_name)) {
                    String baseName = FilenameUtils.removeExtension(fileInDir.getName());
                    File fixedFile = new File(fileInDir.getParent(), baseName);

                    try {
                        FileUtils.moveFile(fileInDir, fixedFile);
                        fileInDir = fixedFile;
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }

                if (isValidStackUpperFile(fileInDir))  {
                    filesToParse.add(fileInDir);
                }
            }
        }

        if (isValidStackUpperFile(file)) {
            filesToParse.add(file);
        }
    }

    public static void addFile(File file, Boolean clearCache)
    {
        if (clearCache) filesToParse.clear();
        addFile(file);
    }

    public static void Compile(File file)
    {
        try {
            var lexer = new StackUpperLexer(CharStreams.fromPath(Path.of(file.getPath())));
            var tokens = new CommonTokenStream(lexer);
            var parser = new StackUpperParser(tokens);
            StackUpperListener stackUpperListener = new StackUpperExtListener();

            lexer.removeErrorListeners();
            parser.removeErrorListeners();

            var ctx = parser.start();
            ParseTreeWalker.DEFAULT.walk(stackUpperListener, ctx);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void Start()
    {
        if (filesToParse.isEmpty()) {
            LOGGER.error("Files to parse is empty");
            return;
        }

        for (File file : filesToParse) {
            Compile(file);
        }
    }

    public static void Start(Runnable onComplete)
    {
        if (filesToParse.isEmpty()) {
            LOGGER.error("Files to parse is empty");
            return;
        }

        for (File file : filesToParse) {
            Compile(file);
        }

        onComplete.run();
    }

    private static boolean isEndingAsTXT(String name)
    {
        return name.endsWith(".su.txt") || name.endsWith(".stackupper.txt");
    }

    private static boolean isValidStackUpperFile(File file)
    {
        String lowercasedName = file.getName().toLowerCase();
        return lowercasedName.endsWith(".su") || lowercasedName.endsWith(".stackupper");
    }
}
