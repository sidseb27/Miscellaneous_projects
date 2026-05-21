// The implementation of Comparable help the Peasent be organized and sorted.
public class Peasent implements Comparable<Peasent>{
    // These are all the private instance variables.
    private String name;
    private int stamina;
    private int sanity;
    private int money;
    private int debtOwn;
    // Constructor: this method intialize all the private instance variable.
    public Peasent(String name, int stamina, int sanity, int money, int debtOwn)
    {
        this.name = name;
        this.stamina = stamina;
        this.sanity = sanity;
        this.money = money;
        this.debtOwn = debtOwn;
    }
    // This Method check the variable Stamina to see what range it is, and thus can provide
    // necessary additon or substraction of the variable sanity.
    public void checkStamina(){
        if (this.stamina >= 75) {this.sanity+=5;}
        else if (this.stamina>=50 ) {this.sanity+=1;}
        else if ( this.stamina>=25 ) {this.sanity-=5;}
        else if (this.stamina>=15 ) {this.sanity-=15;}
        else {this.sanity-=25;}
    }
    // This Method check the variable sanity to see what range it is, and thus can provide
    // comment based on the peasent certian range.
    public String checkSanity(){
        if (this.sanity >= 75) {return this.name+"'s Sanity:"+this.sanity+" (Sir."+this.name+" is right on track.)";}
        else if (this.sanity>=50 ) {return this.name+"'s Sanity:"+this.sanity+" (Sir."+this.name+" your doing good)";}
        else if (this.sanity>=25 ) {return this.name+"'s Sanity:"+this.sanity+" (Sir."+this.name+" please be careful.)";}
        else if (this.sanity>=15 ) {return this.name+"'s Sanity:"+this.sanity+" (Sir."+this.name+" you look terrible.)";}
        else {return this.name+"'s Sanity:"+this.sanity+" (Sir."+this.name+" You must relax at once.)";}
    }
    // This method check if user can pay enough to their debt variable based on the how much is there variable money
    // the method will tell if the user require more money, enough money, or have any spare cash.
    public void CheckDebt(){
        int amount_left = this.debtOwn -this.money;
        System.out.println("Hello sir "+this.name+" you are here to pay off your debt");
        System.out.println("Let us see you owe us $"+this.debtOwn+" and you have $"+this.money+".");
        System.out.println("So that will be...");
        
        if (amount_left <= 0) {
            System.out.println("You have $"+Math.abs(amount_left)+" to spare.");
            System.out.println("You free to go, enjoy being debt free");
        }
        else {System.out.println("Sorry pal you stil owe us $"+amount_left+" see you next time");}
    }
    // This method make the Peasent work in which the lose 25 on variable stamina,but gain 15 on 
    // variable money. The program also check if the peasent sanity is alright using the method  
    // checkStamina(), it also check if the user sanity is over or equal to 5, and that their 
    // stamina is not less than 5.
    public void goWork(){
        checkStamina();
        System.out.println(checkSanity());
        if(this.sanity >= 5){
            if (this.stamina > 0){
                this.stamina -= 25;
                this.money += 15;
                System.out.println("Sir."+this.name+" decided to work in beetroot farm.");
                System.out.println("Cash:"+this.money);
                System.out.println("Sir."+this.name+" feels tired...");
                System.out.println("Stamina:"+this.stamina);
            }
            else{System.out.println("Mr."+this.name+" can not work he is too tired, please rest.");}
        }
        else{ System.out.println("Mr."+this.name+" you are not permited to work at all.");}
    }
    //  The peasent will gain 40 in stamina, but lose 25 in money, and use the updated variables to show 
    // the change.
    public void goEat()
    {
            this.stamina += 40;
            this.money -= 25;
            System.out.println("Sir."+this.name+" decided to eat, but bread prices are expensive.");
            System.out.println("Cash:"+this.money);
            System.out.println("Sir."+this.name+" feels energetic...");
            System.out.println("Stamina:"+this.stamina);
    }
    //  The peasent will gain 5 in stamina,and use the updated stamina to show the change.
    public void goSleep()
    {
            this.stamina += 5;
            System.out.println("Sir."+this.name+" decided to sleep,cause it free.");
            System.out.println("Sir."+this.name+" feels rested...");
            System.out.println("Stamina:"+this.stamina);
    }
    // Setters and Getters of all the instance variable, in where your can input your own variable,or
    // get the variable value if you call them.
    public String getName() {return this.name;}
    public void setName(String name) {this.name = name;}
    public int getStamina() {return this.stamina;}
    public void setStamina(int stamina) {this.stamina = stamina;}
    public int getSanity() {return this.sanity;}
    public void setSanity(int sanity) {this.sanity = sanity;}
    public int getMoney() {return this.money;}
    public void setMoney(int money) {this.money = money;}
    public int getDebtOwn() {return this.debtOwn;}
    public void setDebtOwn(int debtOwn) {this.debtOwn = debtOwn;}
    // toString() will return  Name[St:Stamina/Sa:sanity/Mo:Money/DebtOwn:Debt/Peasent] as a string.
    public String toString()
    {   // Format  :  Name[St:Stamina/Sa:sanity/Mo:Money/DebtOwn:Debt/Peasent]
        // Example :  Dave[St:45,Sa:75,Mo:12,DebtOwn:45,Peasent]
        return this.name +" ["+"St:"+this.stamina+"/Sa:"+this.sanity+"/Mo:"+this.money+"/DebtOwn:"+this.debtOwn+"/Peasent]";
    }
    // It will compare the value of Peasent based on their sanity variable
    // If both are even it will return 0, if the current peasent is greater it return postive, and 
    // if the other peasent is greater it return negative.
    public int compareTo(Peasent other)
    {
        return this.sanity - other.sanity;
    }
    // It will return true if all the variable in current Peasent is the same as all the variable 
    // in other peasent.
    public boolean equals(Object obj)
    {   
        if(obj instanceof Peasent)
        {
            Peasent other = (Peasent)obj;
            return this.name.equals(other.name) && this.stamina == other.stamina 
            && this.sanity == other.sanity && this.money == other.money
            && this.debtOwn == other.debtOwn;
        }
        return false;
    }
    
}
