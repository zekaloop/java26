package filecopy;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileCopy_txt {

    public static void main(String[] args) {
        copyTextFile();
    }

    public static void copyTextFile() {
        String source = "인사말.txt";
        String target = "인사말_copy.txt";

        try (FileReader reader = new FileReader(source);
             FileWriter writer = new FileWriter(target)) {

            char[] dataArr = new char[128];

            while (true) {
                int result = reader.read(dataArr);

                if (result == -1) {
                    break;
                }

                // 실제로 읽은 글자 수만큼 복사
                writer.write(dataArr, 0, result);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}