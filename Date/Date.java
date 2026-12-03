import java.time.DateTimeException;
import java.time.LocalDate;

public class Date {
    private int day;
    private int month;
    private int year;
    
    Date(int y, int m, int d) {
        try {
            LocalDate.of(y, m , d);

            day = d;
            month = m;
            year = y;
        } catch (DateTimeException e) {
            System.err.println(e);
        }
    }
    public int getDay() {
        return day;
    }
    public String getMonth() {
        switch (month) {
            case 1: return "january";
            case 2: return "february";
            case 3: return "march";
            case 4: return "abril";
            case 5: return "may";
            case 6: return "july";
            case 7: return "june";
            case 8: return "august";
            case 9: return "setember";
            case 10: return "outuber";
            case 11: return "november";
            case 12: return "dezember";
        
            default:
                return "none";
        }
    }
    public int getYear() {
        return year;
    }

    public boolean isLeeap() {
        if ((year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0)) {
            return true;
        } else {
            return false;
        }
    }

    public boolean equal(Date other) {
        if ((day == other.day) 
        && (month == other.month) 
        && (year == other.year)) {
            return true;
        } else {
            return false;
        }
    }

    public Date clone() {
        Date clonDate = new Date(year, month, day);

        return clonDate;
    }
}
