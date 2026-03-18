/**
 * Write a description of class RegularMember here.
 *
 * @author (akisha bhujel)
 * Id: np05cp4a240184@iic.edu.np
 */
public class RegularMember extends GymMember
{
    //Declaration of attributes of RegularMember class
    private int AttendanceLimit;
    private String removalReason;
    private String referralSource;
    private boolean IsEligibleForUpgrade;
    private double Price;
    private String plan;
    //constructor of RegularMember class used for initialization of instance variables.
    public RegularMember(int gymId, String memberName, String memberLocation,String phoneNumber,String email, String gender, String dateOfBirth,String membershipStartDate,String referralSource)
    {
        super(gymId, memberName,memberLocation,phoneNumber,email,gender,dateOfBirth,membershipStartDate);//calls the superclass constructor
        this.AttendanceLimit = 30;
        this.removalReason = "";
        this.referralSource = referralSource;
        this.IsEligibleForUpgrade = false;
        this.Price = 6500;
        this.plan = "basic";
    }
    //accessor method for each attributes
    public int getAttendanceLimit()
    {
        return this.AttendanceLimit;
    }
    public String getremovalReason()
    {
        return this.removalReason;
    }
    public String getreferralSeason()
    {
        return this.referralSource;
    }
    public boolean getIsEligibleForUpgrade()
    {
        return this.IsEligibleForUpgrade;
    }
    public double getPrice()
    {
        return this.Price;
    }
    public String getplan()
    {
        return this.plan;
    }
    //setter method for AttendanceLimit to set Attendance Limit
    public void setAttendanceLimit(int AttendanceLimit)
    {
        this.AttendanceLimit = AttendanceLimit;
    }
    //method to attendence limit
     public void markAttendance(int AttendanceLimit) {
    if(this.getactivestatus()){
        this.AttendanceLimit++;
        this.loyaltyPoints += 5;
        System.out.println(memberName + "total attendence:"+ attendance);
        if (this.AttendanceLimit >= AttendanceLimit)
        {
            this.IsEligibleForUpgrade = true;
            System.out.println(memberName +" is now Eligible for upgrading plan.");
        } 
    }
        else 
        {
            this.IsEligibleForUpgrade = false; 
            System.out.println(memberName +"cannot marked attendence");
        }
    }
    public static double getPlanPrice(String plan) {
        switch(plan.toLowerCase()) {
            case "Basic": return 6500;
            case "Standard": return 12500;
            case "Deluxe": return 18500;
            default: return -1;
        }
    }
    public String upgradeplan(String newplan){
        if (!IsEligibleForUpgrade){
            //return"Not eligible for upgrading plan";
            return"upgrading plan";
        }
        if(newplan.equalsIgnoreCase(plan)){
            return"Already subscribed to plan";
        }
        double newPrice = getPlanPrice(newplan);
        if (newPrice == -1){
            return "Invalid";
        }
        this.plan = newplan.toLowerCase();
        this.Price = newPrice;
        return"Successfully upgrade to"+ newplan;
    }
    //method to revert regular member
    public void revertRegularMember(String removalReason){
        super.resetmember();
        this.IsEligibleForUpgrade = false;
        this.plan = "basic";
        this.Price = 6500;
        this.removalReason = removalReason;
    }
    //display method to display the values of attributes
    public void display(){
        super.display();
        System.out.println("Plan:"+plan);
        System.out.println("Price:"+Price);
        if (!removalReason.isEmpty())
        {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}