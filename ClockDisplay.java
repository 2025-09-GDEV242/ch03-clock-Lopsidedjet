
/**
 * The ClockDisplay class implements a digital clock display for a
 * American-style 12 hour clock. The clock shows hours and minutes. The 
 * range of 12 hour AM then PM for 12 and back
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero.
 * 
 * @author Michael Kölling and David J. Barnes
 * @version 2016.02.29
 */
public class ClockDisplay
{
    /*
     * Here the clockdisplay what the objest in the number display
     */
    

    private NumberDisplay hours; // hold hours in this case two set of 12 for AM and PM
    private NumberDisplay minutes; // 59 min and roll over
    private String displayString;    // simulates the actual display
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(24); /// chnage to 12 wotj rollover?
        minutes = new NumberDisplay(60);
        updateDisplay();
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     */
    public ClockDisplay(int hour, int minute)
    {
        hours = new NumberDisplay(24); /// chnage to this as well
        minutes = new NumberDisplay(60);
        setTime(hour, minute);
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
        } /// might need to add a chnage for AM/PM
        updateDisplay();
    }

    /**
     * Set the time of the display to the specified hour and
     * minute.
     */
    public void setTime(int hour, int minute)
    {
        hours.setValue(hour);
        minutes.setValue(minute); /// ad an update for am pm here 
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
    {
        int hour24 = hours.getValue();
        int hours12; 
        String AMPM;  /// dont need = has it just name not value
        
        /// if else to swirtch from am/pm
        if (hour24 < 12 ) {
            AMPM = "AM";
        } else {
            AMPM = "PM";
        }
        /// convert 24 to 12 hour here 
        hours12 = hour24 % 12; 
        if (hours12 == 0){
            hours12 = 12;
        }
        
        /// formant hour and stringe with a leading zero
        
        String hourStr;
        if (hours12 <10){
            hourStr = "0" + hours12;
        }
        else {
            hourStr = "" + hours12;
        }
        
        String minuteStr = minutes.getDisplayValue();
        /// final display 
        displayString = hourStr + ":" + minuteStr + " "  + AMPM;
    }
}
