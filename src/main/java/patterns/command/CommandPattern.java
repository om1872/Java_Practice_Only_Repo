package patterns.command;

import patterns.command.impl.FanCommand;
import patterns.command.impl.LightCommand;
import patterns.command.recievers.Fan;
import patterns.command.recievers.Light;

public class CommandPattern {
    public static void main(String[] args) {
        Remote remote = new Remote();

        ICommand fanCommand = new FanCommand(new Fan());
        ICommand lightCommand = new LightCommand(new Light());

        remote.setCommand(fanCommand, 0);
        remote.setCommand(lightCommand, 1);

        remote.invoke(0);
        remote.invoke(1);

        remote.invoke(2);

        remote.invoke(1);
        remote.invoke(0);

        remote.setCommand(lightCommand, 0);
        remote.invoke(0);
        remote.setCommand(fanCommand, 1);
        remote.invoke(1);
    }
}
