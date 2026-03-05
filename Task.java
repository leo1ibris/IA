import java.util.ArrayList;

public class Task {
    private String fullDescription;
    private final String completeDate;
    private String description; // how the task is going to be display
    private boolean done; // completed or not (true = completed) (in the file it's y and n)
    private final boolean complicated; // multiple smaller tasks?
    private int numPeriod; // keep tracks of the task name's number of period '.'
    // use fot complicated tasks only
    private int numSmallTasks;
    private ArrayList<Integer> numPeriodSmallTasks = new ArrayList<Integer>();
    private ArrayList<String> smallTasks = new ArrayList<String>();
    private ArrayList<Boolean> smallTasksDone = new ArrayList<Boolean>();
    private double percentCompleted;

    // create a new Task object by a full description
    public Task(String fullDescription) {
        this.fullDescription = fullDescription;
        completeDate = fullDescription.substring(0, 10);
        fullDescription = fullDescription.substring(11);
        if (fullDescription.substring(0,1).equals("y")) {
            done = true;
        } else { done = false; }
        fullDescription = fullDescription.substring(2);
        int index = fullDescription.indexOf(".");
        int numPeriod = Integer.parseInt(fullDescription.substring(0,index));
        fullDescription = fullDescription.substring(index+1);
        int numDot = 0;
        int i = 0;
        description = "";
        while (numDot <= numPeriod) {
            if (fullDescription.substring(i, i+1).equals(".")) {
                numDot++;
            } if (numDot > numPeriod) { break; }
            else { description = description + fullDescription.substring(i, i+1); }
            i++;
        }
        fullDescription = fullDescription.substring(i+1);
        if (fullDescription.substring(0, 1).equals("y")) {
            complicated = true;
            fullDescription = fullDescription.substring(2);
            numSmallTasks = Integer.parseInt(fullDescription.substring(0, fullDescription.indexOf(".")));
            fullDescription = fullDescription.substring(fullDescription.indexOf(".")+1);
            for (int j = 0; j < numSmallTasks; j++) {
                if (fullDescription.substring(0,1).equals("y")) {
                    smallTasksDone.add(true);
                } else { smallTasksDone.add(false); }
                fullDescription = fullDescription.substring(2);
                numPeriodSmallTasks.add(Integer.parseInt(fullDescription.substring(0, fullDescription.indexOf("."))));
                numPeriod = numPeriodSmallTasks.get(j);
                fullDescription = fullDescription.substring(fullDescription.indexOf(".")+1);
                numDot = 0;
                i = 0;
                String smallTasksDescription = "";
                while (numDot <= numPeriod) {
                    if (fullDescription.substring(i, i+1).equals(".")) {
                        numDot++;
                    } if (numDot > numPeriod) { break; }
                    else { smallTasksDescription += fullDescription.substring(i, i+1); }
                    i++;
                }
                smallTasks.add(smallTasksDescription);
                fullDescription = fullDescription.substring(i+1);
            }
        } else { complicated = false; }
    }

    public void addSmallTask(String task) {
        smallTasks.add(task);
        smallTasksDone.add(false);
        numSmallTasks++;
        int temp = 0;
        for (int i = 0; i < task.length(); i++) {
            if (task.substring(i, i+1).equals(".")) {
                temp++;
            }
        }
        numPeriodSmallTasks.add(temp);
        double totalComplete = 0;
        for (boolean done:smallTasksDone) {
            if (done) { totalComplete++; }
        }
        percentCompleted = totalComplete / smallTasks.size() * 100;
        percentCompleted = (int) percentCompleted;
        updateFullDescription();
    }

    public void changeSmallTaskStatus(int index) {
        if (smallTasksDone.get(index)) {
            smallTasksDone.set(index, false);
        } else { smallTasksDone.set(index, true); }
        double totalComplete = 0;
        for (boolean done:smallTasksDone) {
            if (done) { totalComplete++; }
        }
        percentCompleted = totalComplete / smallTasks.size() * 100;
        percentCompleted = (int) percentCompleted;
        updateFullDescription();
        updateDone();
    }

    // for complicated tasks only
    private void updateDone() {
        if (percentCompleted==100) {
            done = true;
        } else {
            done = false;
        }
    }

    // accessors
    public double getPercentCompleted() { return percentCompleted; }
    public String getDescription() { return description; }
    public boolean getComplicated() { return complicated; }

    // update the String that will be saved to the file if the user wants to do so
    private void updateFullDescription() {
        fullDescription = "";
        fullDescription += completeDate + ".";
        if (done) { fullDescription += "y."; }
        else { fullDescription += "n."; }
        fullDescription += numPeriod + "." + description + ".";

        if (complicated) {
            fullDescription += "y." + numSmallTasks + ".";
            for (int i = 0; i < numSmallTasks; i++) {
                if (smallTasksDone.get(i)) {
                    fullDescription += "y.";
                } else { fullDescription += "n."; }
                fullDescription += numPeriodSmallTasks.get(i) + ".";
                fullDescription += smallTasks.get(i) + ".";
            }
        } else {
            fullDescription += "n";
        }
    }

     // accessors
    public ArrayList<String> getSmallTasks() { return smallTasks; }
    public ArrayList<Boolean> getSmallTasksStatus() { return smallTasksDone; }
    public String getFullDescription() { return fullDescription; }

    public String toString () {
        // return a String based on the status of the task
        // add some space first
        String r = " ";
        // a box with or without a checkmark
        if (done) {
            r += "\u2611 ";
        } else {
            r += "\u2610 ";
        }
        // format it underline if it is complicated
        if (complicated) {
            return r + "\u001B[4m" + description + "\u001B[0m";
        }
        // otherwise just add the description and return it
        return r + description;
    }

    public boolean getDone() { return done; }

    // mutator (set done to the opposite of itself)
    public void setDone() {
        done = !done;
        updateFullDescription();

    }
}
