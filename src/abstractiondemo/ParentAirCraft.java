package abstractiondemo;

public abstract class ParentAirCraft {
    public void engine() {
        System.out.println("Follow Engine Rule");
    }
    public void safetyguideline()
    {
        System.out.println("Follow Safety Guide");
    }
    public abstract void bodyColor();
}
