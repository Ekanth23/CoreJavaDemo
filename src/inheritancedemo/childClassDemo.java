package inheritancedemo;

public class childClassDemo extends parentclassdemo{

    public void engine() {
        System.out.println("new engine");
    }

    public void color()
    {
        System.out.println(color);
    }

    public void gear() {
        //function overriding - same method name and same parameters in parent and child class
        //but at runtime child class method will be executed
        //i have just enhanced the gear method in child class by adding new code and also calling parent class method
//        super.gear(); // calling parent class method
        System.out.println("new gear system implemented in child class");
    }

    public static void main(String[] args) {
        childClassDemo c1=new childClassDemo();
        c1.engine();
        c1.gear();
        c1.breaks();
        c1.light();
        c1.color();

    }

}
