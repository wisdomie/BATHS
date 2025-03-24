package wars; 


/**
 * Details of your team
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Teamwork
{
    private String[] details = new String[12];
    
    public Teamwork()
    {   // in each line replace the contents of the String 
        // with the details of your team member
        // Please list the member details alphabetically by surname 
        // i.e. the surname of member1 should come alphabetically 
        // before the surname of member 2...etc
        details[0] = "CS27";
        
        details[1] = "Bytes";
        details[2] = "Dylan";
        details[3] = "22049008";

        details[4] = "Ibrahim Abou Abbas";
        details[5] = "Reem";
        details[6] = "21093706";

        details[7] = "Izevbigie Ebohon";
        details[8] = "Wisdom";
        details[9] = "22060826";


        details[10] = "Patel";
        details[11] = "Shrey";
        details[12] = "23003300";

	
	   // only if applicable
        details[13] = "surname of member5";
        details[14] = "first name of member5";
        details[15] = "SRN of member5";


    }
    
    public String[] getTeamDetails()
    {
        return details;
    }
    
    public void displayDetails()
    {
        for(String temp:details)
        {
            System.out.println(temp.toString());
        }
    }
}
        
