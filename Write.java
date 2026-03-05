import java.io.IOException;
import java.io.FileWriter;
import java.util.ArrayList;

public class Write {
    public static void write(ArrayList<Date> dateList) { // save the data
        try (FileWriter writer = new FileWriter("taskList.csv", false)) {
            writer.append(Date.getCurrentDate()+"\n"); // put the current date first
            // iterate through the dateList
            for (Date d:dateList) {
                // get the tasksList belong to each Date object
                ArrayList<Task> tasks = d.getTaskList();
                // iterate and write every tasks to the file
                for (Task t:tasks) {
                    writer.append(t.getFullDescription()+"\n");
                }
            }
        } catch (IOException e) { // in case some error happens
            System.err.println("Error writing to the file");
        }
    }
}
