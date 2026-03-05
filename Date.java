import java.util.ArrayList;

public class Date {
    private static String currentDate; // the current date
    private final String completeDate; // the date of the object
    private final int year;
    private final int month;
    private final int day;
    private ArrayList<Task> tasksList;
    private double percentComplete;

    public Date(String completeDate) {
        this.completeDate = completeDate;
        year = Integer.parseInt(completeDate.substring(6, 10));
        month = Integer.parseInt(completeDate.substring(3,5));
        day = Integer.parseInt(completeDate.substring(0, 2));
        tasksList = new ArrayList <Task>();
    }
    public void addTask(Task t) {
        tasksList.add(t);
        updatePercentComplete();
    }

    // compare 2 dates
    public boolean equals(String d) {
        if (completeDate.equals(Read.getCompleteDate(d))) {
            return true;
        }
        return false;
    }
    // compare a date with the current date
    public boolean equals() {
        if (completeDate.equals(currentDate)) {
            return true;
        }
        return false;
    }

    public String toString() { return completeDate; }
    public ArrayList<Task> getTaskList () { return tasksList; }

    public void updatePercentComplete() {
        if (tasksList == null) {
            percentComplete = 100;
        } else {
            double totalCompleted = 0;
            for (Task t:tasksList) {
                if (t.getDone()) {
                    totalCompleted++;
                }
            }
            percentComplete = totalCompleted / tasksList.size() * 100;
            percentComplete = (int) percentComplete;
        }
    }

    public double getPercentComplete() { return percentComplete; }

    public static void setCurrentDate(String completeDate) {
        int currentDay = Integer.parseInt(completeDate.substring(0, 2));
        int currentMonth = Integer.parseInt(completeDate.substring(3, 5));
        int currentYear = Integer.parseInt(completeDate.substring(6, 10));
        if (currentDay < 10) {
            currentDate = "0" + currentDay;
        } else {
            currentDate = "" + currentDay;
        }
        if (currentMonth < 10) {
            currentDate = currentDate + ".0" + currentMonth;
        } else {
            currentDate = currentDate + "." + currentMonth;
        }
        currentDate += "." + currentYear;
    }

    public static String getCurrentDate() { return currentDate; }

    public boolean greaterThan(Date d) {
        if (year > d.year) {
            return true;
        } else if (year==d.year && month > d.month) {
            return true;
        } else if (year==d.year&&month==d.month&&day>d.day) {
            return true;
        }
        return false;
    }
}