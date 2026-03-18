/**
 * This is a gymclass which is used to store all the details of Members.
 *
 * @author (akisha bhujel)
 * Id: np05cp4a240184@iic.edu.np

 */
public class GymMember
{
    //Declaration of attributes
    protected int gymId;
    protected String memberName;
    protected String memberLocation;
    protected String phoneNumber;
    protected String email;
    protected String gender;
    protected String dateOfBirth;
    protected String membershipStartDate;
    protected int attendance;
    protected double loyaltyPoints;
    protected boolean activestatus;
    /**
     * Constructor for GymMember class to initialize instance variables.
     * It sets the provided member details and initializes attendance, loyalty points,
     * and active status to default values.
     *
     * @param gymId Unique ID for the member
     * @param memberName Name of the member
     * @param memberLocation Member's location or address
     * @param phoneNumber Member's contact phone number
     * @param email Member's email address
     * @param gender Member's gender
     * @param dateOfBirth Member's date of birth
     * @param membershipStartDate Date when membership started
     */
    //constructor of GymMember class used for initialization of instance variables.
    public GymMember(int gymId, String memberName, String memberLocation,String phoneNumber,
    String email, String gender, String dateofbirth, String membershipStartDate){
        this.gymId = gymId;
        this.memberName = memberName;
        this.memberLocation = memberLocation;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.membershipStartDate = membershipStartDate;
        this.attendance = 0;
        this.loyaltyPoints = 0;
        this.activestatus = false;
    }
    //accessor method for each attributes
    public int getgymId()
    {
        return this.gymId;
    }
    public String getmemberName()
    {
        return this.memberName;
    }
    public String getmemberLocation()
    {
        return this.memberLocation;
    }
    public String getphoneNumber()
    {
        return this.phoneNumber;
    }
    public String getemail()
    {
        return this.email;
    }
    public String getgender()
    {
        return this.gender;
    }
    public String getdateOfBirth()
    {
        return this.dateOfBirth;
    }
    public String getmembershipStartDate()
    {
        return this.membershipStartDate;
    }
    public int getattendance()
    {
        return this.attendance;
    }
    public double getloyaltyPoints()
    {
        return this.loyaltyPoints;
    }
    public boolean getactivestatus()
    {
        return this.activestatus;
    }
    //setter method 
    public void setattendance(int attendance)
    {
        this.attendance = attendance;
    }
    public void setloyaltyPoints(double loyaltyPoints)
    {
        this.loyaltyPoints = loyaltyPoints;
    }
    public void markattendance(){
        this.attendance++;
    }
    public void activateMembership(){
        activestatus = true;
    }
    public void deactivateMembership(){
        if (activestatus){
            activestatus = false;
        }
    }
    public void resetmember(){
        activestatus = false;
        attendance = 0;
        loyaltyPoints = 0;
    }
    //display method to display the values of attributes
    public void display()
    {
        {
            System.out.println("Member Name:"+ memberName);
            System.out.println("Gym Id:"+gymId);
            System.out.println("PhoneNumber:"+phoneNumber);
            System.out.println("Email:"+email);
            System.out.println("Gender:"+gender);
            System.out.println("D.O.B:"+dateOfBirth);
            System.out.println("MemberShipStartDate:"+membershipStartDate);
            System.out.println("Attendance:"+attendance);
            System.out.println("LoyaltyPoints:"+loyaltyPoints);
            System.out.println("ActiveStatus:"+activestatus);
        }
    }
}