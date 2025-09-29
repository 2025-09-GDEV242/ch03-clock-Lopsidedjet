
/**
 * The ClockDisplay class implements a digital clock display for a
 * American-style 12 hour clock. The clock shows hours and minutes. The 
 * range of 12 hour AM then PM for 12 and back
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero.
 * I think this one alos work in output
 * 
 * @author Joseph Patti 
 * @version 2016.02.29
 */
public class ClockDisplay
{
    /*
     * Here the clockdisplay what the objest in the number display
     */
    

    private NumberDisplay hours; // hold hours in this case two set of 12 for AM and PM
    private NumberDisplay minutes; // 59 min and roll over
    private String amPM; /// value to set am pm
    private String displayString;    // simulates the actual display
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(24); /// chnage to 12 wotj rollover?
        minutes = new NumberDisplay(60);
        amPM = "AM"; // defult settings
        setTime (12,0,"AM") ; /// defukt time set
        
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     */
    public ClockDisplay(int hour, int minute, String AMPMInput)
    {
        hours = new NumberDisplay(24); /// chnage to this as well
        minutes = new NumberDisplay(60);
        
        setTime(hour, minute, AMPMInput ); // put imputs here
    }

    /**
     * This method should get called once every minute - it makes
     * the clock display go one minute forward.
     */
    public void timeTick()
    {
        minutes.increment();
        if(minutes.getValue() == 0) {  // it just rolled over!
            hours.increment();
            int hours24 = hours.getValue();
            if (hours24 == 0 || hours24 == 12) {
                toggleAmPm();
            }
        } /// might need to add a chnage for AM/PM
        
        
        updateDisplay();
    }

    /**
     * Set the clock time with AM/PM specified (safe version)
     */
    public void setTime(int hour, int minute, String amPmInput)
      {
        // Sanitize hour
        if (hour < 1 || hour > 12) {
            hour = 12;
        }

        // Sanitize minute
        if (minute < 0 || minute > 59) {
            minute = 0;
        }

        // Manually check if input is valid
        String upper = amPmInput.toUpperCase();
        if (upper.equals("AM")) {
            amPM = "AM";
        } else {
            if (upper.equals("PM")) {
                amPM = "PM";
            } else {
                amPM = "AM"; // fallback
            }
        }

        // Convert to 24-hour format
        int hour24;
        if (hour == 12) {
            if (amPM.equals("AM")) {
                hour24 = 0;
            } else {
                hour24 = 12;
            }
        } else {
            if (amPM.equals("AM")) {
                hour24 = hour;
            } else {
                hour24 = hour + 12;
            }
        }

        hours.setValue(hour24);
        minutes.setValue(minute);

        updateDisplay();
    }

    /**
     * Set time without changing AM/PM
     */
    public void setTime(int hour, int minute)
    {
        setTime(hour, minute, amPM);
    }

    /**
     * Return the current display string
     */
    public String getTime()
    {
        return displayString;
    }

    /**
     * Switch AM to PM or PM to AM
     */
    private void toggleAmPm()
    {
    if (amPM.equals("AM")) {
        amPM = "PM";
    } else {
        amPM = "AM";
    }
}

    /**
     * Update the internal display string
     */
    private void updateDisplay()
   {
        int hour24 = hours.getValue();
        int hour12 = hour24 % 12;

        if (hour12 == 0) {
            hour12 = 12;
        }

        String hourStr;
        if (hour12 < 10) {
            hourStr = "0" + hour12;
        } else {
            hourStr = "" + hour12;
        }

        String minuteStr = minutes.getDisplayValue();
        displayString = hourStr + ":" + minuteStr + " " + amPM;
    }
}
