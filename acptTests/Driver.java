package acptTests;

import acptTests.auxiliary.DBData;
import bridgeProject.BridgeProject;
import bridgeProject.BridgeProxy;
import bridgeProject.RealBridge;

public abstract class Driver {

    public static BridgeProject getBridge() {
        RealBridge real = new RealBridge();

        // Assume that the student and ID lists are in the same order.
        int count = Math.min(DBData.students.length, DBData.studentIDs.length);
        for (int i = 0; i < count; i++) {
            real.setStudentId(DBData.students[i][0], DBData.studentIDs[i]);
        }

        // RegisterToProject assumes approval but the interface has no approval method.
        real.setApproveOnCreation(true);

        BridgeProxy bridge = new BridgeProxy();
        bridge.setRealBridge(real);
        return bridge;
    }
}
