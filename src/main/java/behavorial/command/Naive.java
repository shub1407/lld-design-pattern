package behavorial.command;

class RemoteControl{
    private Light light;
    private Fan fan;

    RemoteControl(Light l, Fan f)
    {
        this.light = l;
        this.fan = f;
    }

    public void turnOnLight(){
        light.turnOn();
    }

    public void turnOffLight(){
        light.turnOff();
    }

    public void turnOnFan(){
        fan.turnOn();
    }

    public void turnOffFan(){
        fan.turnOff();
    }

}

public class Naive {
    public static void main(String[] args) {
        Light l = new Light();
        Fan f = new Fan();

        RemoteControl rc = new RemoteControl(l,f);

        rc.turnOnFan();
        rc.turnOnLight();

        rc.turnOffFan();
        rc.turnOffLight();
    }
}
