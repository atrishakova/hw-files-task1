import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        File srcDir = new File("/Users/sane4ka/Desktop/Netology/Games/src");
        if (srcDir.mkdir()) {
            System.out.println("src create");
        }

        File resDir = new File("/Users/sane4ka/Desktop/Netology/Games/res");
        if (resDir.mkdir()) {
            System.out.println("res create");
        }

        File savegamesDir = new File("/Users/sane4ka/Desktop/Netology/Games/savegames");
        if (savegamesDir.mkdir()) {
            System.out.println("savegames create");
        }

        String tempDirPath = "/Users/sane4ka/Desktop/Netology/Games/temp";
        File tempDir = new File(tempDirPath);
        if (tempDir.mkdir()) {
            System.out.println("temp create");
        }

        String mainDirPath = "/Users/sane4ka/Desktop/Netology/Games/src/main";
        File mainDir = new File(mainDirPath);
        if (mainDir.mkdir()) {
            System.out.println("main in src create");
        }

        File testDir = new File("/Users/sane4ka/Desktop/Netology/Games/src/test");
        if (testDir.mkdir()) {
            System.out.println("test in src create");
        }

        File drawablesDir = new File("/Users/sane4ka/Desktop/Netology/Games/res/drawables");
        if (drawablesDir.mkdir()) {
            System.out.println("drawables in res create");
        }

        File vectorsDir = new File("/Users/sane4ka/Desktop/Netology/Games/res/vectors");
        if (vectorsDir.mkdir()) {
            System.out.println("vectors in res create");
        }

        File iconsDir = new File("/Users/sane4ka/Desktop/Netology/Games/res/icons");
        if (iconsDir.mkdir()) {
            System.out.println("icons in res create");
        }

        String tempFilePath = tempDirPath + "/temp.txt";
        File tempFile = new File(tempFilePath);

        try {
            if (tempFile.createNewFile()) {
                System.out.println("temp.txt in temp create");

                try (FileWriter writer = new FileWriter(tempFilePath, true)) {
                    writer.write("temp.txt created\n");
                    writer.flush();
                } catch (IOException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        File mainFile = new File(mainDir, "Main.java");
        File utilsFile = new File(mainDir, "Utils.java");

        try {
            if (mainFile.createNewFile()) {
                System.out.println("Main.java in main create");

                try (FileWriter writer = new FileWriter(tempFilePath, true)) {
                    writer.write("Main.java created\n");
                    writer.flush();
                } catch (IOException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        try {
            if (utilsFile.createNewFile()) {
                System.out.println("Utils.java in main create");

                try (FileWriter writer = new FileWriter(tempFilePath, true)) {
                    writer.write("Utils.java created\n");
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
