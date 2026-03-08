import java.util.Scanner;

public class Idol {
    public static void main(String[] args) throws Exception {
        Scanner input = new Scanner(System.in);

        System.out.print("Group name: ");
        String inputName = input.nextLine();

        System.out.print("Agency: ");
        String inputAgency = input.nextLine();

        System.out.print("Gender (M/F): ");
        char inputGender = input.next().charAt(0);
        if (inputGender != 'M' && inputGender != 'F') {
            System.out.println("Input M for Male group and F for Female group");
            return;
        }        
        
        System.out.print("Number of Members: ");
        int inputMember = input.nextInt();

        System.out.print("Number of Awards That Have Been Achieved: ");
        int inputAwards = input.nextInt();

        IdolGroup group;

        if (inputGender == 'M') {
            group = new BoyGroup(inputAgency, inputName, inputGender, inputMember, inputAwards);
        } 
        else if (inputGender == 'F') {
            group = new GirlGroup(inputAgency, inputName, inputGender, inputMember, inputAwards);
        }
        else {
            System.out.println("You put wrong gender");
            return;
        }

        group.GetInfo();
        group.Fanservice();
        System.out.println("This group is " + group.NuguCheck());


        int i = 0;
        do {
            System.out.println("Does your group get new award? (y/n)");
            char a = input.next().charAt(0);

            if(a=='y'){ 
                i=1;
                inputAwards++;
                group.SetAwards(inputAwards);
                System.out.println("Now " + group.name + " has " + group.GetAwards() + " awards");
            } else if(a=='n') i=0;
            else {
                System.out.println("You put wrong answer");
                return;
            }
        } while (i == 1);

         input.close();
    }
}

abstract class IdolGroup {
    protected String agency;
    protected String name;
    protected char gender;
    protected int member;
    protected int awards;


    public IdolGroup (String agency, String name, char gender, int member, int awards) {
        this.agency = agency;
        this.name = name;
        this.gender = gender;
        this.member = member;
        this.awards = awards;
    }
    
    abstract void Fanservice();

    public void SetAwards (int newAwards) {
        if (newAwards >= 0) this.awards = newAwards;
    }
    public int GetAwards() {
        return awards;
    }

    public void SetMembers (int newMembers) {
        if (newMembers >= 0) this.member = newMembers;
    }
    public int GetMembers() {
        return member;
    }

    public void GetInfo() {
        System.out.println("Group's Name: " + name);
        System.out.println("From Agency: " + agency);
        System.out.println("Group's Gender: " + gender);
        System.out.println("Numbers of Members: " + GetMembers());
        System.out.println("Awards: " + GetAwards());
    }

    public String NuguCheck() {
        if(awards < 5) return "Nugu";
        else if(awards < 15) return "Rising";
        else return "Top Tier";
    }
}

class GirlGroup extends IdolGroup {
    public GirlGroup (String agency, String name, char gender, int member, int awards) {
        super(agency, name, gender, member, awards);
    }

    @Override
    void Fanservice() {
        System.out.println(name + "love to be your friends!");
    }
}

class BoyGroup extends IdolGroup {
    public BoyGroup (String agency, String name, char gender, int member, int awards) {
        super(agency, name, gender, member, awards);
    }

    @Override
    void Fanservice() {
         System.out.println(name + "is your imaginary lovers!");
    }
}


