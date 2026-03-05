import java.util.ArrayList;

public class Sort {
    public static ArrayList<Date> sort(ArrayList<Date> dates) {
        // use this to sort a list contains Date objects
        ArrayList<Date> dateList = new ArrayList<Date>();
        // create a copy of the dateList with empty elements
        for (Date d:dates) {
            dateList.add(null);
        }
        // iterate through each date
        for (Date d:dates) {
            int i = 0;
            for (Date j:dates) {
                // count the number of dates that this date is later
                if (d.greaterThan(j)) {
                    i++;
                }
            }
            // insert the date accordingly to how many of dates is earlier than it
            dateList.add(i, d);
            // remove a null element to keep it the same size
            dateList.remove(null);
        }
        // after the loop is complete, the list is sorted
        return dateList;
    }
}
