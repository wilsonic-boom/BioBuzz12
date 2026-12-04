package org.firstinspires.ftc.teamcode.vision;

public class HiveCellClassifier {

    public enum Alliance {
        RED,
        BLUE
    }

    public enum Classification {
        SCORABLE,
        WRONG_ALLIANCE,
        UNKNOWN
    }

    public static Classification classify(
            String clusterName,
            Alliance ourAlliance
    ) {
        if (clusterName == null || ourAlliance == null) {
            return Classification.UNKNOWN;
        }

        boolean isRed = clusterName.startsWith("R");
        boolean isBlue = clusterName.startsWith("B");

        if (!isRed && !isBlue) {
            return Classification.UNKNOWN;
        }

        if (ourAlliance == Alliance.RED && !isRed) return Classification.WRONG_ALLIANCE;
        if (ourAlliance == Alliance.BLUE && !isBlue) return Classification.WRONG_ALLIANCE;

        // If one can see it... and it is ones own alliance then the hive must me ones own :skull:
        return Classification.SCORABLE;
    }
}