
package team.team10;

import robocode.AdvancedRobot;
import robocode.ScannedRobotEvent;
import robocode.util.Utils;

public class HMH222 extends AdvancedRobot
{

    public HMH222()
    {
    }

    public void run()
    {
        setAdjustGunForRobotTurn(true);
        turnRadarRightRadians((1.0D / 0.0D));
    }

    public void onScannedRobot(ScannedRobotEvent scannedrobotevent)
    {
        double d = getHeadingRadians() + scannedrobotevent.getBearingRadians();
        xForce = xForce * 0.90000000000000002D - (Math.sin(d) / scannedrobotevent.getDistance()) * Math.random();
        yForce = yForce * 0.90000000000000002D - Math.cos(d) / scannedrobotevent.getDistance() / ((double)getTime() * 0.13D);
        setMaxVelocity(400D / getTurnRemaining());
        if(scannedrobotevent.getDistance() < 300D || getOthers() == 1)
            setTurnRadarLeftRadians(getRadarTurnRemaining());
        setTurnGunRightRadians(Utils.normalRelativeAngle((d - getGunHeadingRadians()) + (scannedrobotevent.getVelocity() * Math.sin(scannedrobotevent.getHeadingRadians() - d)) / 13D));
        setAhead((1.0D / 0.0D));
        setTurnRightRadians(Utils.normalRelativeAngle(Math.atan2((xForce + 1.0D / getX()) - 1.0D / (getBattleFieldWidth() - getX()), (yForce + 1.0D / getY()) - 1.0D / (getBattleFieldHeight() - getY())) - getHeadingRadians()));
        fire(2.5D - Math.max(0.0D, (30D - getEnergy()) / 16D));
    }

    static final double infinity = (1.0D / 0.0D);
    static double xForce;
    static double yForce;
}
