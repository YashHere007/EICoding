package marsrover;

import marsrover.commands.*;
import java.util.HashMap;
import java.util.Map;

public class RoverController {
    private final Map<Character, Command> commandMap = new HashMap<>();

    public RoverController(Rover rover) {
        commandMap.put('M', new MoveCommand(rover));
        commandMap.put('L', new TurnLeftCommand(rover));
        commandMap.put('R', new TurnRightCommand(rover));
    }

    public void executeCommands(String commands) {
        for (char cmd : commands.toCharArray()) {
            Command command = commandMap.get(cmd);
            if (command != null) {
                command.execute();
            } else {
                System.out.println("Invalid command: " + cmd);
            }
        }
    }
}
