
/**
 * The ClockDisplay class implements a digital clock display for a
 * European-style 24 hour clock. The clock shows hours and minutes. The 
 * range of the clock is 00:00 (midnight) to 23:59 (one minute before 
 * midnight).
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero.
 * Been having trpuble figuring out the question does it want two diffrent way o
 *  of counting time in 12 hour chunck or 24. code at least works.
 * @author Joseph Patti
 * @version 2016.02.29
 */
public class ClockDisplay
{
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private String displayString;  // simulates the actual display
    private String amPm; /// boolean for am / pm
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        setTime(12, 0, "AM"); /// need a set up for input
        updateDisplay();
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     */
    public ClockDisplay(int hour, int minute, String amPmInput)
    {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        setTime(hour, minute, amPmInput);
    }

    /**
     * This method should get called once every minute - it makes
     * the clock display go one minute forward.
     */
    public void timeTick()
    {
      minutes.increment();

        if (minutes.getValue() == 0) {
            hours.increment();
            int hourVal = hours.getValue();
            if (hourVal == 0 || hourVal == 12) {
                if (amPm == "AM") {
                    amPm = "PM";
                } else {
                    amPm = "AM";
                }
            }
        }

        updateDisplay();
    }

    /**
     * Set the time of the display to the specified hour and
     * minute.
     */
    public void setTime(int hour, int minute, String amPmInput)
    {
        if (amPmInput == "AM") {
            amPm = "AM";
            if (hour == 12) {
                hours.setValue(0);
            } else {
                hours.setValue(hour);
            }
        } else if (amPmInput == "PM") {
            amPm = "PM";
            if (hour == 12) {
                hours.setValue(12);
            } else {
                hours.setValue(hour + 12);
            }
        }

        minutes.setValue(minute);
        updateDisplay();
    }

    /**
     * Return the current time of this display in the format HH:MM.
     */
    public String getTime()
    {
        return displayString;
    }
    
    /**
     * Update the internal string that represents the display.
     */
    private void updateDisplay()
    {int hour24 = hours.getValue();
        int hour12 = hour24 % 12;
        if (hour12 == 0) {
            hour12 = 12;
        }

        String minuteString = minutes.getDisplayValue();
        displayString = (hour12 < 10 ? "0" + hour12 : "" + hour12) + ":" + minuteString + " " + amPm;
    }
}
