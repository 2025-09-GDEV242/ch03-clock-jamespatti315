
/**
 * The ClockDisplay class implements a digital clock display for a
 * European-style 24 hour clock. The clock shows hours and minutes. The 
 * range of the clock is 00:00 (midnight) to 23:59 (one minute before 
 * midnight).
 * 
 * The clock display receives "ticks" (via the timeTick method) every minute
 * and reacts by incrementing the display. This is done in the usual clock
 * fashion: the hour increments when the minutes roll over to zero.
 * 
 * @author Michael Kölling and David J. Barnes
 * @version 2016.02.29
 * 
 * this is the 24 hour style clock it goes in a big block of 24 hours which 
 * rolls over,
 * 
 * OK hard NOTES:
 * 
 * 24 HOUR INTERNAL
 * TESTING IT WHEN TICK GOES TO 13TH, THIS ISN'T PERSONA 3 SO LETS FIX THIS!
 * 
 * 
 * code needs to track when hours rolls over and changes from AM to PM,
 */
public class ClockDisplay
{
    private NumberDisplay hours;
    private NumberDisplay minutes;
    private String displayString;    // simulates the actual display
                                     //space for potential rollover limit?
    private NumberDisplay meridian;  //seeing what works but think we need to change display to add am/pm
    
    /**
     * Constructor for ClockDisplay objects. This constructor 
     * creates a new clock set at 00:00.
     * James edit, gonna need one for meridian. meridian must be int i think, as all other of same class,
     * can probably set to 1 or 0 for a pseudo-boolean am/pm setup.
     * added meridician same as below
     */
    public ClockDisplay()
    {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        updateDisplay();
    }

    /**
     * Constructor for ClockDisplay objects. This constructor
     * creates a new clock set at the time specified by the 
     * parameters.
     * 
     * added meridian as option, same as above
     */
    public ClockDisplay(int hour, int minute, int meridianTime)
    {
        hours = new NumberDisplay(24);
        minutes = new NumberDisplay(60);
        setTime(hour, minute,meridianTime);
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
        }
        updateDisplay();
    }

    /**
     * Set the time of the display to the specified hour and
     * minute.
     * 
     * edit: lets now add the meridian, slowly but surely where getting something.
     */
    public void setTime(int hour, int minute, int meridianTime)
    {
        //lets make a 12 hour clock on this baby!
        int hourDivision = hour % 12;    //12 a zero, there a more basic way but lost note, so remainder of hour(24) remainder of 12 works!
            if(meridianTime == 1){
                hourDivision += 12;  //the pms
                
            }
    
        hours.setValue(hourDivision);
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
     * Here lets begin making a method to deal with pesky overlap issue.
     * thinking need a if statement, if goes over limit then we roll back hours.
     * set if..then think we need to function call from object numberDisplay to change the limit?
     * - James Patti edit.
     * 
     * edit. alas this probably not needed for 24 hour version..but good 
     * to help understand 12 one.
     */
    
    //public void rollOver(){
      // if(numberDisplay(int limit) > 12) {
         
      // }
       
     //   }
    
     
     
     /*
      * ok! here we need the merdian display, unsure how might be boolean 
      * as it a condition where if can set it so that there a IF statement
      * where if above 12 hours can display as pm...any before 12 am...yeah.
      */
    
    /**
     * Update the internal string that represents the display.
     */
    private void updateDisplay()
    {
        int originHours = hours.getValue();
        String meridianAMPM;     //the string we will can...can cancacmitate from our int into a string for display.
        int displayHour; // for the 12 hour style display, logic still 24 luckily.
        if (originHours == 0) {
            displayHour = 12;
            meridianAMPM = " AM";
        } else if (originHours < 12) {
            displayHour = originHours;
            meridianAMPM = " AM";
        } else if (originHours == 12) {
            displayHour = 12;
            meridianAMPM = " PM";
        } else {
            displayHour = originHours - 12;
            meridianAMPM = " PM";
        }
        
        displayString = hours.getDisplayValue() + ":" + 
                        minutes.getDisplayValue() + "" + meridianAMPM;
    }
}
