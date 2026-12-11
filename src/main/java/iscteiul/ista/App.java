package iscteiul.ista;

import iscteiul.ista.battleship.Fleet;
import iscteiul.ista.battleship.Tasks;

/**
 * @author britoeabreu
 * @author adrianolopes
 * @author miguelgoulao
 */
public class App
{
    public static void main(String[] args) {
        System.out.printf("\n***  Battleship Game ***\n");

        try {
            if (System.in.available() > 0 || System.console() != null) {
                Tasks.taskB();
            } else {
                System.out.println("Running in non-interactive mode (no stdin available).");
            }
        } catch (Exception e) {
            System.out.println("Running in non-interactive mode.");
        }
    }
}
