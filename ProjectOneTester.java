import java.util.ArrayList;
import java.util.Collections;

public class ProjectOneTester {

    public static void main(String[] args) {

        // Creating Peasent objects
        Peasent thomas = new Peasent("Thomas", 60, 70, 20, 50);
        Peasent edgar = new Peasent("Edgar", 45, 80, 15, 0);
        Peasent walter = new Peasent("Walter", 30, 55, 5, 120);
        Peasent Timothy = new Peasent("Timothy", 80, 45, 21, 121);
        // Creating Soldier objects
        Soldier arthur = new Soldier("Arthur", 70, 80, 30, 0, 90, 100);
        Soldier roland = new Soldier("Roland", 65, 60, 25, 10, 85, 95);
        Soldier gareth = new Soldier("Gareth", 80, 85, 40, 100, 95, 110);
        System.out.println("-----Peasent Activities:----");
        // Simple Stuff that Peasent can do.
        thomas.goWork();
        edgar.goEat();
        walter.goSleep();
        // Unability to work.
        thomas.setSanity(0);
        thomas.goWork();
        edgar.setStamina(0);
        edgar.goWork();
        // Ability to work again.
        thomas.setSanity(100);
        thomas.goWork();
        edgar.setStamina(100);
        edgar.goWork();

        System.out.println("----Soldier Activities:----");
        // Simple Stuff that Soldier can do.
        arthur.goWork();
        roland.Exercise();
        roland.goAttack();
        roland.Heal();
        // Unability to work.
        arthur.setSanity(0);
        arthur.goWork();
        roland.setStamina(0);
        roland.goWork();
        gareth.setStrength(0);
        gareth.goWork();
        // Ability to work again.
        arthur.setSanity(100);
        arthur.goWork();
        roland.setStamina(100);
        roland.goWork();
        gareth.setStrength(100);
        gareth.goWork();
        // Demonstrate toString()
        System.out.println("----Character Info:----");
        System.out.println(thomas);
        System.out.println(arthur);

        // Demonstrate equals() with both Peasent and Soldier.
        System.out.println("----Equality Check:----");
        Soldier TimothySoldier = new Soldier("Timothy", 80, 45, 21, 121);
        System.out.println("Timmy The Soldier:"+TimothySoldier.toString());
        Peasent TimothyDoubleganger = new Peasent("Timothy", 80, 45, 21, 121);
        System.out.println("Timmy The Double ganger:"+TimothyDoubleganger.toString());
        System.out.println("It is "+Timothy.equals(TimothyDoubleganger)+",that Timothy doubleganger have all the attribute as Timothy.");
        System.out.println("It is "+TimothySoldier.equals(Timothy)+",that Timothy have all the attribute as Timothy the soldier.");
        System.out.println("It is "+Timothy.equals(TimothySoldier)+",that Timothy the soldier have all the attribute as Timothy.");

        // Create village collection
        ArrayList<Peasent> village = new ArrayList<>();
        village.add(thomas);
        village.add(edgar);
        village.add(walter);
        village.add(arthur);
        village.add(roland);
        // Sorted based on sanity.
        Collections.sort(village);

        System.out.println("Welcome to the Village of Warst, we organizing the list from least to most sane folks here.");
        for (Peasent p : village) {
            System.out.println(p);
        }

        // Check if the person can pay off the debt.
        System.out.println("----Debt Checked:----");
        thomas.CheckDebt();
    }
}