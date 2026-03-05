import java.io.File;
import java.util.Scanner;
import java.util.ArrayList;

public class Read {
    public static ArrayList<Task> taskList;
    public static String getCompleteDate(String str) { return str.substring(0, 10); }

    public static ArrayList<String> readFile() {
        ArrayList<String> taskList = new ArrayList<String>();
        try {
            Scanner sc = new Scanner(new File("taskList.csv"));
            boolean firstLine = true;
            while (sc.hasNextLine()) {
                String task = sc.nextLine();
                if (firstLine) {
                    Date.setCurrentDate(task);
                    firstLine = false;
                } else {
                    taskList.add(task);
                }
            }
        } catch (Exception e) { System.out.println("error reading the file"); }
        return taskList;
    }
}
