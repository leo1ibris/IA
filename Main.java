import java.util.Scanner;
import java.util.ArrayList;

class Main {
    // use to get and validify a user input
    public static int getIntInput() {
        try {
            Scanner sc = new Scanner(System.in);
            String input = sc.nextLine();
            int result = Integer.parseInt(input);
            return result;
        }  catch (NumberFormatException e) {
            return -1;
        }
    }
    // same as above but only to validify
    public static boolean validifyIntInput (String userInput, int limit) {
        try {
            int num = Integer.parseInt(userInput);
            // make sure it within the limit (inclusive) and bigger than 0
            if (num > 0 && num <= limit) {
                return true;
            }
            return false;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // print a specific date
    public static void printDate(Date d, boolean incompleteOnly) {
        System.out.println(d);
        d.updatePercentComplete();
        ArrayList<Task> task = d.getTaskList();
        if (incompleteOnly) {
            int i = 1;
            for (Task t : task) {
                if (!(t.getDone())) {
                    System.out.println(i + " - " + t);
                }
                i++;
            }
            System.out.println("Completed: " + d.getPercentComplete() + "%");
        } else {
            int i = 1;
            for (Task t : task) {
                System.out.println(i + " - " + t);
                i++;
            }
            System.out.println("Completed: " + d.getPercentComplete() + "%");
        }
    }

    // print the whole check list
    public static void printFull(ArrayList<Date> dateList, boolean incompleteOnly) {
        int i = 1;
        for (Date date : dateList) {
            if (!(incompleteOnly)) {
                if (!(date.getTaskList() == null)) {
                    System.out.println(i + " - " + date);
                    ArrayList<Task> task = date.getTaskList();
                    for (Task t : task) {
                        System.out.println(t);
                    }
                    System.out.println("Completed: " + date.getPercentComplete() + "%\n");
                }
                i++;
            } else {
                if (date.getPercentComplete() != 100) {
                    System.out.println(i + " - " + date);
                    ArrayList<Task> task = date.getTaskList();
                    for (Task t:task) {
                        if (!(t.getDone())) {
                            System.out.println(t);
                        }
                    }
                    System.out.println("Completed: " + date.getPercentComplete() + "%\n");
                }
                i++;
            }
        }
    }
    public static void main(String[] args) {
        ArrayList<String> taskList = Read.readFile(); // read the file for all tasks (each task is an element)
        ArrayList<Date> dateList = new ArrayList<Date>(); // set up the ArrayList for Date objects
        // set up, read and transform data from file to database structure
        // make sure that the taskList is not empty
        if (!(taskList.isEmpty())) {
            // the whole process repeat for every task in the taskList from the file
            for (String str : taskList) {
                // compared to see if the Date is already in the dateList
                Date date = new Date(str.substring(0, 10));
                // if the dateList is empty, then just add the new Date object to it
                if (dateList.isEmpty()) {
                    dateList.add(date);
                // else compared the "new" Date object to those in the dateList
                } else {
                    // set this to true first
                    boolean add = true;
                    for (int i = 0; i < dateList.size(); i++) {
                        // iterate through the dateList, if it's already in, set add to false
                        if (dateList.get(i).toString().equals(str.substring(0, 10))) {
                            add = false;
                            break;
                        }
                    }
                    // if it's (the Date object) not already in the dateList, add remains true and the program add it the the dateList
                    if (add) {
                        dateList.add(date);
                    }
                }
            }

            // now, for each of the task, the program will iterate through the dateList to find a date matched with it then add the task to that date
            for (int i = 0; i < taskList.size(); i++) {
                for (int j = 0; j < dateList.size(); j++) {
                    if (dateList.get(j).equals(taskList.get(i))) {
                        dateList.get(j).addTask(new Task(taskList.get(i)));
                    }
                }
            }
            dateList = Sort.sort(dateList);
        } // if it's empty then just skip this part

        // if this is true the program should stop
        boolean off = false;
        // keep track of the program's mode
        boolean incompleteOnly = false;
        // user input
        Scanner sc = new Scanner(System.in);
        // prompt for a warning if the input from user is not a valid one
        boolean printWarning = false;
        // repeat until the user choose to quit
        while(!(off)) {
            // create some space between the new information and the last one
            System.out.println("============================");
            // print the warning if it's true
            if (printWarning) {
                System.out.println("Please enter a valid input");
                printWarning = false; // set it to false afterward
            }
            // Prompt for user's input
            System.out.println(Date.getCurrentDate());
            System.out.println(" S - Save data");
            System.out.println(" C - Change current date");
            System.out.println(" V - View tasks");
            System.out.println(" E - Exit");
            System.out.print("Choice: ");
            String userInput = sc.nextLine();
            if (userInput.equals("E")) {
                off = true;
            }  else if (userInput.equals("S")) {
                Write.write(dateList);
            // add a task to the current set date (static variable in Date class)
            }  else if (userInput.equals("C")) {
                System.out.println("============================");
                boolean leap = false;
                System.out.print("Year: ");
                int year = getIntInput();
                int[] months = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12};
                int[] days = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
                while (!(year < 10000 && year > 2024)) { // must be in 4 digits, and at least
                    System.out.println("Please enter a valid year\n"); // 2025 (current year)
                    System.out.print("Year: ");
                    year = getIntInput();
                }
                if (year % 4 == 0) {
                    leap = true;
                    if (year % 100 == 0) {
                        leap = false;
                        if (year % 400 == 0) {
                            leap = true;
                        }
                    }
                }
                System.out.print("Month: ");
                int month = getIntInput();
                while (!(month > 0 && month <= 12)) {
                    System.out.println("Please enter a valid month\n");
                    System.out.print("Month: ");
                    month = getIntInput();
                }
                boolean feb = false;
                if (month == 2) {
                    feb = true;
                }
                int index = 0;
                for (int i = 0; i < months.length; i++) {
                    if (months[i] == month) {
                        index = i;
                    }
                }
                int maxDay = days[index];
                if (feb && leap) {
                    maxDay++;
                }
                System.out.print("Day: ");
                int day = getIntInput();
                while (!(day > 0 && day <= maxDay)) {
                    System.out.println("Please enter a valid day\n");
                    System.out.print("Day: ");
                    day = getIntInput();
                }
                String completeDate = "";
                if (day < 10) {
                    completeDate = completeDate + "0" + day + ".";
                } else {
                    completeDate += day + ".";
                }
                if (month < 10) {
                    completeDate += "0" + month + ".";
                } else {
                    completeDate += month + ".";
                }
                completeDate += year;
                Date.setCurrentDate(completeDate);
            }  else if (userInput.equals("V")) {
                    while (!userInput.equals("R")) {
                        System.out.println("============================");
                        if (printWarning) {
                            System.out.println("Please enter a valid input");
                            printWarning = false;
                        }
                        System.out.println("R - Return");
                        System.out.print("I - Incomplete only");
                        if (incompleteOnly) {
                            System.out.println(" (on)");
                        } else {
                            System.out.println(" (off)");
                        }
                        System.out.println("A - Add task");
                        System.out.println(Date.getCurrentDate());
                        printFull(dateList, incompleteOnly);
                        System.out.print("Choice: ");
                        userInput = sc.nextLine();
                        if (userInput.equals("A")) {
                            System.out.println();
                            System.out.print("Description: ");
                            String description = sc.nextLine();
                            int numDot = 0;
                            for (int i = 0; i < description.length(); i++) {
                                if (description.substring(i, i + 1).equals(".")) {
                                    numDot++;
                                }
                            }
                            description = Date.getCurrentDate() + ".n." + numDot + "." + description + ".";
                            System.out.print("Complicated? (y/n): ");
                            String complicatedIn = sc.nextLine();
                            boolean complicated;
                            if (complicatedIn.equals("y")) {
                                complicated = true;
                            } else {
                                complicated = false;
                            }
                            if (complicated) {
                                description += "y.";
                                System.out.print("Number of small task: ");
                                String numTask = sc.nextLine();
                                boolean valid = false;
                                String validIn = "0123456789";
                                boolean verified = true;
                                while (!valid) {
                                    for (int i = 0; i < numTask.length(); i++) {
                                        if (!validIn.contains(numTask.substring(i, i + 1))) {
                                            verified = false;
                                            break;
                                        }
                                    }
                                    if (!verified) {
                                        System.out.println();
                                        System.out.println("Please enter a valid input");
                                        System.out.print("Number of small tasks: ");
                                        numTask = sc.nextLine();
                                    } else {
                                        valid = true;
                                    }
                                }
                                description += numTask + ".";
                                for (int i = 0; i < Integer.parseInt(numTask); i++) {
                                    System.out.println();
                                    System.out.print("description: ");
                                    String taskDescription = sc.nextLine();
                                    numDot = 0;
                                    for (int j = 0; j < taskDescription.length(); j++) {
                                        if (taskDescription.substring(j, j + 1).equals(".")) {
                                            numDot++;
                                        }
                                    }
                                    description += "n." + numDot + "." + taskDescription + ".";
                                }
                                boolean added = false;
                                for (Date d : dateList) {
                                    if (d.equals()) {
                                        System.out.println(description);
                                        d.addTask(new Task(description));
                                        added = true;
                                    }
                                }
                                if (!added) {
                                    dateList.add(new Date(Date.getCurrentDate()));
                                    dateList.getLast().addTask(new Task(description));
                                    dateList = Sort.sort(dateList);
                                }
                            } else {
                                description += "n";
                                boolean added = false;
                                for (Date d : dateList) {
                                    if (d.equals()) {
                                        System.out.println(description);
                                        d.addTask(new Task(description));
                                        added = true;
                                    }
                                }
                                if (!added) {
                                    dateList.add(new Date(Date.getCurrentDate()));
                                    dateList.getLast().addTask(new Task(description));
                                    dateList = Sort.sort(dateList);
                                }
                            }
                        } else if (validifyIntInput(userInput, dateList.size())) {
                            System.out.println("============================");
                            System.out.println("R - Return");
                            int index = Integer.parseInt(userInput);
                            printDate(dateList.get(index - 1), incompleteOnly);
                            System.out.print("Choice: ");
                            String userInput2 = sc.nextLine();
                            ArrayList<Task> tasks = dateList.get(index - 1).getTaskList();
                            while (!userInput2.equals("R")) {
                                if (validifyIntInput(userInput2, tasks.size())) {
                                    int index2 = Integer.parseInt(userInput2);
                                    if (!tasks.get(index2 - 1).getComplicated()) {
                                        tasks.get(index2 - 1).setDone();
                                    } else {
                                        System.out.println("============================");
                                        Task task = tasks.get(index2 - 1);
                                        System.out.println(task.getDescription());
                                        System.out.println(" R - Return");
                                        System.out.println(" A - Add task");
                                        ArrayList<String> smallTask = task.getSmallTasks();
                                        ArrayList<Boolean> status = task.getSmallTasksStatus();
                                        for (int i = 0; i < smallTask.size(); i++) {
                                            System.out.print(" " + (i + 1) + " ");
                                            if (status.get(i)) {
                                                System.out.print("\u2611");
                                            } else {
                                                System.out.print("\u2610");
                                            }
                                            System.out.println(" " + smallTask.get(i));
                                        }
                                        System.out.println("Completed: " + task.getPercentCompleted() + "%\n");
                                        System.out.print("Choice: ");
                                        String userInput3 = sc.nextLine();
                                        while (!userInput3.equals("R")) {
                                            if (userInput3.equals("A")) {
                                                System.out.println("============================");
                                                System.out.print("Description: ");
                                                String description = sc.nextLine();
                                                task.addSmallTask(description);
                                                smallTask = task.getSmallTasks();
                                                status = task.getSmallTasksStatus();
                                            } else if (validifyIntInput(userInput3, smallTask.size())) {
                                                int index3 = Integer.parseInt(userInput3);
                                                task.changeSmallTaskStatus(index3 - 1);
                                                status = task.getSmallTasksStatus();
                                            } else {
                                                printWarning = true;
                                            }
                                            System.out.println("============================");
                                            if (printWarning) {
                                                System.out.println("Please enter a valid input");
                                                printWarning = false;
                                            }
                                            System.out.println(task.getDescription());
                                            System.out.println(" R - Return");
                                            System.out.println(" A - Add task");
                                            for (int i = 0; i < smallTask.size(); i++) {
                                                System.out.print(" " + (i + 1) + " ");
                                                if (status.get(i)) {
                                                    System.out.print("\u2611");
                                                } else {
                                                    System.out.print("\u2610");
                                                }
                                                System.out.println(" " + smallTask.get(i));
                                            }
                                            System.out.println("Completed: " + task.getPercentCompleted() + "%\n");
                                            System.out.print("Choice: ");
                                            userInput3 = sc.nextLine();
                                        }
                                    }
                                } else {
                                    printWarning = true;
                                }
                                System.out.println("============================");
                                if (printWarning) {
                                    System.out.println("Please enter a valid input");
                                    printWarning = false;
                                }
                                System.out.println("R - Return");
                                printDate(dateList.get(index - 1), incompleteOnly);
                                System.out.print("Choice: ");
                                userInput2 = sc.nextLine();
                            }
                        } else if (userInput.equals("I")) {
                            incompleteOnly = !incompleteOnly;
                        } else {
                            printWarning = true;
                        }
                }
            } else {
                printWarning = true;
            }
        }
    }
}


