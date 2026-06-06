public class Lecturer extends Staff implements ICapability{
    private int teachingHours;

    public Lecturer(int id, String name, double baseSalary, int teachingHours) {
        super(id, name, baseSalary);
        this.teachingHours = teachingHours;
    }

    @Override
    public double calculateTotalSalary() {
       return getBaseSalary() + (teachingHours * 200.000);
    }

    public void setTeachingHours(int teachingHours) {
        this.teachingHours = teachingHours;
    }

    @Override
    public void checkPerformance() {
        System.out.println("Good");
    }
}
