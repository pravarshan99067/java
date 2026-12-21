
abstract class RobotModule {
    final int moduleId;

    RobotModule(int moduleId) {
        this.moduleId = moduleId;
    }

    void initialize() {
        System.out.println("Module " + moduleId + " Initialized");
    }

    abstract void executeOperation();
}

class Navigation extends RobotModule {

    Navigation(int moduleId) {
        super(moduleId);
    }

    void executeOperation() {
        System.out.println("Robot is navigating to destination");
    }
}

class ObjectDetection extends RobotModule {

    ObjectDetection(int moduleId) {
        super(moduleId);
    }

    void executeOperation() {
        System.out.println("Robot is detecting objects");
    }
}

class ObstacleAvoidance extends RobotModule {

    ObstacleAvoidance(int moduleId) {
        super(moduleId);
    }

    void executeOperation() {
        System.out.println("Robot is avoiding obstacles");
    }
}

public class RobotControlSystem {
    public static void main(String[] args) {

        Navigation n = new Navigation(101);
        ObjectDetection o = new ObjectDetection(102);
        ObstacleAvoidance a = new ObstacleAvoidance(103);

        System.out.println("NAVIGATION MODULE");
        n.initialize();
        n.executeOperation();

        System.out.println();

        System.out.println("OBJECT DETECTION MODULE");
        o.initialize();
        o.executeOperation();

        System.out.println();

        System.out.println("OBSTACLE AVOIDANCE MODULE");
        a.initialize();
        a.executeOperation();
    }
}
