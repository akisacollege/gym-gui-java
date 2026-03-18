/**
 * This is a premiumclass which is used to store all the details of premiumMembers.
 *
 * @author (akisha bhujel)
 * Id: np05cp4a240184@iic.edu.np
 */
public class PremiumMember extends GymMember
{
   //Declaration of attributes of PremiumMember class
   private double PremiumCharge;
   private String personalTrainer;
   private boolean IsFullPayment;
   private double paidAmount;
   private double DiscountAmount;
   //constructor of CreditCard class used for initialization of instance variables.
   public PremiumMember(int gymId, String memberName, String memberLocation, 
    String phoneNumber,String email, String gender, String dateOfBirth,
    String membershipStartDate,String personalTrainer)
   {
       super(gymId, memberName,memberLocation,phoneNumber,email,gender,
       dateOfBirth,membershipStartDate);//calls the superclass constructor
       this.PremiumCharge = 50000;
       this.personalTrainer = personalTrainer;
       this.IsFullPayment = false;
       this.paidAmount = 0;
       this.DiscountAmount = 0;
   }
   //accessor method for each attributes
   public double getPremiumCharge()
    {
        return this.PremiumCharge;
    }
   public String getpersonalTrainer()
    {
        return this.personalTrainer;
    }
   public boolean getIsFullPayment()
    {
        return this.IsFullPayment;
    }
   public double getpaidAmount()
    {
        return this.paidAmount;
    }
   public double getDiscountAmount()
    {
        return this.DiscountAmount;
    }  
    // Setter method for DiscountAmount
   public void setDiscountAmount(double DiscountAmount)
   {
       this.DiscountAmount = DiscountAmount;
   }
   //method to due pay
   public String payDueamount(double paidAmount){
       if(this.IsFullPayment){
           return"Payment is full";
       }
       this.paidAmount += paidAmount;
       if (this.paidAmount > PremiumCharge){
           double excess = this.paidAmount - PremiumCharge;
           this.paidAmount = PremiumCharge;
           return"Payment successful! remaining amount:"+ excess;
       }
       double remainAmount = PremiumCharge - this.paidAmount;
       if (this.paidAmount == PremiumCharge){
           this.IsFullPayment = true;
           return "payment sucessful";
       }
       else
       {
           this.IsFullPayment = false;
           return "payment sucessful! ramaining amount:"+ remainAmount;
       }
    }
    //method to calculate discount
   public String calculatediscount(){
        if(this.IsFullPayment){
            this.DiscountAmount = PremiumCharge * 0.10;
            return"Discount calculated successfully:"+this.DiscountAmount;
        }
        else{
            this.DiscountAmount = 0.0;
            return"No discount";
        }
    }
    //method to revert premium member
   public void revertPremiumMember()
   {
       super.resetmember();
       this.personalTrainer = "";
       this.IsFullPayment = false;
       this.paidAmount = 0;
       this.DiscountAmount = 0;
    }
   public void display()
   {
        super.display ();
        System.out.println("personalTrainer:"+ personalTrainer);
        System.out.println("paidAmount:"+ paidAmount );
        System.out.println("Full payment is:"+ IsFullPayment );
        double remainAmount = PremiumCharge - this.paidAmount;
        System.out.println("Remaining amount tobe paid:"+ remainAmount);
        if(this.IsFullPayment){
            System.out.println("Discount amount is:"+DiscountAmount);
        }
    }
}
