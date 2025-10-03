abstract class Staff {
    protected String name;
    protected int id;
    public Staff(String name, int id) {
        this.name = name;
        this.id = id;
    }
    public abstract void work();
}

abstract class MedicalStaff extends Staff {
    public MedicalStaff(String name, int id) {
        super(name, id);
    }
}

class Doctor extends MedicalStaff {
    private String specialization;
    public Doctor(String name, int id, String specialization) {
        super(name, id);
        this.specialization = specialization;
    }
    public String getSpecialization() {
        return specialization;
    }
    public void work() {
        System.out.println(name + " (Doctor) treats patients in " + specialization);
    }
}

class Nurse extends MedicalStaff {
    public Nurse(String name, int id) {
        super(name, id);
    }
    public void work() {
        System.out.println(name + " (Nurse) assists doctors and cares for patients");
    }
}

class AdminStaff extends Staff {
    public AdminStaff(String name, int id) {
        super(name, id);
    }
    public void work() {
        System.out.println(name + " (Admin) manages hospital administration");
    }
}

final class FinanceTeam extends Staff {
    public FinanceTeam(String name, int id) {
        super(name, id);
    }
    public void work() {
        System.out.println(name + " (Finance) handles accounts and billing");
    }
}

public class p31 {
    public static void main(String[] args) {
        Staff s1 = new Doctor("Alice", 101, "Cardiology");
        Staff s2 = new Nurse("Bob", 102);
        Staff s3 = new AdminStaff("Charlie", 103);
        Staff s4 = new FinanceTeam("Diana", 104);

        Staff[] staffList = {s1, s2, s3, s4};

        for (Staff s : staffList) {
            s.work();  
        }
        if (s1 instanceof Doctor) {
            Doctor d = (Doctor) s1;
            System.out.println("Access specialization via downcasting: " + d.getSpecialization());
        }
        Staff m = new Nurse("Eve", 105);
        m.work();

        System.out.println("24DCS139 Ayush Thummar");
    }
}
