package core.basesyntax;

public class RobotRoute {
    public void moveRobot(Robot robot, int toX, int toY) {
        /*
        getDirection
        stepForward
        turnRight
        turnLeft
        getY
        getX
         */

        if (toX == robot.getX() && toY == robot.getY()) {
            return;
        }

        while (true) {
            if (robot.getX() < toX) {
                switch (robot.getDirection()) {
                    case LEFT:
                        robot.turnRight();
                        robot.turnRight();
                        break;
                    case UP:
                        robot.turnRight();
                        break;
                    case DOWN:
                        robot.turnLeft();
                        break;
                    case RIGHT:
                        robot.stepForward();
                        break;
                    default:
                        break;
                }
            } else if (robot.getX() > toX) {
                switch (robot.getDirection()) {
                    case LEFT:
                        robot.stepForward();
                        break;
                    case UP:
                        robot.turnLeft();
                        break;
                    case DOWN:
                        robot.turnRight();
                        break;
                    case RIGHT:
                        robot.turnLeft();
                        robot.turnLeft();
                        break;
                    default:
                        break;
                }
            } else {
                break;
            }
        }

        while (true) {
            if (robot.getY() < toY) {
                switch (robot.getDirection()) {
                    case LEFT:
                        robot.turnRight();
                        break;
                    case UP:
                        robot.stepForward();
                        break;
                    case DOWN:
                        robot.turnLeft();
                        robot.turnLeft();
                        break;
                    case RIGHT:
                        robot.turnLeft();
                        break;
                    default:
                        break;
                }
            } else if (robot.getY() > toY) {
                switch (robot.getDirection()) {
                    case LEFT:
                        robot.turnLeft();
                        break;
                    case UP:
                        robot.turnLeft();
                        robot.turnLeft();
                        break;
                    case DOWN:
                        robot.stepForward();
                        break;
                    case RIGHT:
                        robot.turnRight();
                        break;
                    default:
                        break;
                }
            } else {
                break;
            }
        }
    }
}
