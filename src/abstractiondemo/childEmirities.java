package abstractiondemo;

public class childEmirities extends ParentAirCraft {
    public static void main(String[] args) {
        childEmirities p1=new childEmirities();
        p1.engine();
        p1.safetyguideline();
        p1.bodyColor();
    }

     public void bodyColor() {
        System.out.println("Red Color one the Body");
    }
}
