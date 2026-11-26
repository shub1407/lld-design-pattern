package behavorial.command;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Stack;

interface Command{
    void execute();
}

class LightOnCommand implements Command{
    private final Light light;
    LightOnCommand(Light l)
    {
        this.light = l;
    }
    @Override
    public void execute() {
        light.turnOn();
    }
}
class LightOffCommand implements Command{
    private final Light light;
    LightOffCommand(Light l)
    {
        this.light = l;
    }
    @Override
    public void execute() {
        light.turnOff();
    }
}


class FanOnCommand implements Command{
    private final Fan fan;
    FanOnCommand(Fan f)
    {
        this.fan = f;
    }
    @Override
    public void execute() {
        fan.turnOn();
    }
}
class FanOffCommand implements Command{
    private final Fan fan;
    FanOffCommand(Fan f)
    {
        this.fan = f;
    }
    @Override
    public void execute() {
        fan.turnOff();
    }
}

class AdvancedRemoteControl{
    ArrayDeque<Command> history;
    Command command;
    AdvancedRemoteControl()
    {
        history = new ArrayDeque<>();
    }

    public void setCommand(Command c)
    {
        this.command = c;
        history.push(c);
    }


    public void executeCommand(){
        command.execute();
    }
}
public class Expected {
    public static void main(String[] args) {
        // creating the receiver
        Light light = new Light();
        Fan fan = new Fan();

        // created the invoker
        AdvancedRemoteControl remoteControl = new AdvancedRemoteControl();

        // created the command
        FanOnCommand fanOnCommand = new FanOnCommand(fan);
        FanOffCommand fanOffCommand = new FanOffCommand(fan);

        LightOnCommand lightOnCommand = new LightOnCommand(light);
        LightOffCommand lightOffCommand = new LightOffCommand(light);

        // configuring the remote
        remoteControl.setCommand(fanOnCommand);
        remoteControl.executeCommand();

    }
}
