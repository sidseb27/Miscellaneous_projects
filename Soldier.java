// The soldier class take all the attributes and variables from class Peasent.
public class Soldier extends Peasent{
    // private instance variable
    private int strength;
    private int health;

    // Constructor: This method intialize all the private instance variable, and user super to get all
    // the variables from Peasent
    public Soldier(String name, int stamina, int sanity, int money, int debtOwn, int strength, int health)
    {
        super(name, stamina, sanity, money, debtOwn);
        this.strength = strength;
        this.health = health;
    }
    public Soldier(String name, int stamina, int sanity, int money, int debtOwn)
    {
        super(name, stamina, sanity, money, debtOwn);
        this.strength =0;
        this.health = 0;
    }
    // This method is the similiar with the Peasent mehod goWork(),but reason why it override it 
    // so that it can also check the variable health, and make sure it would not go under 15, 
    // other wise the Soldier is not allow to work.
    @Override
    public void goWork(){
        checkStamina();
        System.out.println(checkSanity());
        if(getSanity() >= 5 ){
            if (getStamina()> 0||this.health>=15){
                setStamina(getStamina() - 30);
                setMoney(getMoney() + 25);
                System.out.println("Sir."+getName()+" decided to guard the village.");
                System.out.println("Cash:"+getMoney());
                System.out.println("Sir."+getName()+" feels tired...");
                System.out.println("Stamina:"+getStamina());
            }
            else{System.out.println("Mr."+getName()+" can not work he is too tired, please rest.");}
        }
        else{ System.out.println("Mr."+getName()+" you are not permited to work at all.");}
    }
    // The method check if the Solider is strength is over 25 and their health is over 15, and 
    // if it is than they will lose 50 health, and 15 strength,but will recieve 75 money.
     public void goAttack(){
        if (this.strength>25||this.health>=15){
                this.health -= 50;
                this.strength -= 5;
                setMoney(getMoney() + 75);
                System.out.println("Sir."+getName()+" decided to fight for the king.");
                System.out.println("Cash:"+getMoney());
                System.out.println("Sir."+getName()+" got greatly wounded...");
                System.out.println("Health:"+this.health);
            }
            else{System.out.println("Mr."+getName()+" your too weak please exercised or get healed.");}
     }
     // The method give the Solider 15 more strength, but would lose 50 stamina.
     public void Exercise(){
        System.out.println("Sir."+getName()+" you need to be strong in order to fight, you come to the right place.");
        this.strength += 15;
        System.out.println("Strength:"+this.strength);
        System.out.println("Sir."+getName()+" feels tired.");
        setStamina(getStamina() - 50);
        System.out.println("Stamina:"+getStamina());
    }
    // The method increase 30 health on the soldier, but will lose 45 money.
     public void Heal()
     {
          System.out.println("Sir."+getName()+" decided to get healed.");
          this.health+=30;
          System.out.println("Health:"+this.health);
          System.out.println("Sir."+getName()+" medicine is good, but it expensive tho.");
          setMoney(getMoney() - 45);
          System.out.println("Cash:"+getMoney());
     }
     // // Setters and Getters of all the instance variable not in Peasent, in where your can 
     // input your own variable,or get the variable value if you call them.
    public int getStrength() {return this.strength;}
    public void setStrength(int strength) {this.strength = strength;}
    public int getHealth() {return this.health;}
    public void setHealth(int health) {this.health = health;}
    // This is over Over ride as the Soldier have different string  formart  to return to which is
    // Name[St:Stamina/Sa:sanity/Mo:Money/DebtOwn:Debt/Soldier].
    @Override
    public String toString()
    {return getName() +" ["+"St:"+getStamina()+"/Sa:"+getSanity()+"/Mo:"+getMoney()+"/aDebtOwn:"+getDebtOwn()+"/Soldier]";}
    // This is over Over ride as the Soldier have additional variable such as health and strength 
    // to check.
    @Override
    public boolean equals(Object obj)
    {   
        if(obj instanceof Soldier)
        {
            Soldier other = (Soldier)obj;
            return this.getName().equals(other.getName()) && this.getStamina() == other.getStamina()
            && this.getSanity() == other.getSanity() && this.getMoney() == other.getMoney()
            && this.getDebtOwn() == other.getDebtOwn() && this.strength == other.strength
            && this.health==other.health;
        }
        return false;
    }

}
