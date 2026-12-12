package patterns.command;

public class Remote {
    private final int numberOfButtons = 2;
    private final ICommand[] commands;
    private final boolean[] state;

    public Remote() {
        commands = new ICommand[numberOfButtons];
        state = new boolean[numberOfButtons];
        for (int i = 0; i < numberOfButtons; i++) {
            commands[i] = null;
            state[i] = false;
        }
    }

    public void setCommand(ICommand command, int button) {
        if(!isValidButton(button)) {
            System.out.println("Invalid button");
            return;
        }
        commands[button] = command;
        state[button] = false;
    }

    public void removeCommand(int button) {
        if(!isValidButton(button)) {
            System.out.println("Invalid button");
            return;
        }
        commands[button] = null;
        state[button] = false;
    }

    public void invoke(int button) {
        if(!isValidButton(button)) {
            System.out.println("Invalid button");
            return;
        }
        ICommand command = commands[button];
        if(command != null) {
            if (state[button]) {
                command.undo();
            } else {
                command.execute();
            }
            state[button] = !state[button];
        } else {
            System.out.println("Button not set");
        }
    }

    private boolean isValidButton(int button) {
        return button >= 0 && button < numberOfButtons;
    }
}
