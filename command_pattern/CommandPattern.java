package command_pattern;

import java.util.ArrayDeque;
import java.util.Deque;

interface Command {
    void execute();

    void undo();
}

class Light {
    void on() {
        System.out.println("LIGHT on");
    }

    void off() {
        System.out.println("LIGHT off");
    }
}

class LightOnCommand implements Command {
    private final Light light;

    LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.on();
    }

    public void undo() {
        light.off();
    }
}

class Remote {
    private final Deque<Command> history = new ArrayDeque<>();

    void press(Command c) {
        c.execute();
        history.push(c);
    }

    void undo() {
        if (!history.isEmpty()) {
            history.pop().undo();
        }
    }
}

public class CommandPattern {
    public static void main(String[] args) {
        Remote remote = new Remote();
        remote.press(new LightOnCommand(new Light()));
        remote.undo();
    }
}