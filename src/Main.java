import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        /** Создание каталогов. */
        List<String> dirList = Arrays.asList("src", "res", "temp", "savegames", "src/main", "src/test", "res/drawables", "res/vectors", "res/icons");
        dirList.forEach(Main::createDir);

        /** Создание файлов и запись в логи. */
        List<String> filesList = Arrays.asList("temp/temp.txt", "src/main/Main.java", "src/main/Utils.java");
        filesList.forEach(Main::createFile);
    }

    public static void createDir (String dirName) {
        File newDir = new File("/Users/sane4ka/Desktop/Netology/Games/", dirName);

        if (newDir.mkdir()) {
            System.out.printf("Folder \"%s\" created\n", dirName);
        }
    }

    public static void createFile (String fileName) {
        String filePath = "/Users/sane4ka/Desktop/Netology/Games/" + fileName;
        String logFilePath = "/Users/sane4ka/Desktop/Netology/Games/temp/temp.txt";
        File newFile = new File(filePath);

        try {
            if (newFile.createNewFile()) {
                System.out.printf("File \"%s\" created\n", fileName);

                try (FileWriter writer = new FileWriter(logFilePath, true)) {
                    writer.write("Created: " + filePath + "\n");
                    writer.flush();
                } catch (IOException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
