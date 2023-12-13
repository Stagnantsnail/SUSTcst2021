package team.team3;

import robocode.HitRobotEvent;
import robocode.Robot;
import robocode.ScannedRobotEvent;
import robocode.WinEvent;

import java.awt.*;

import static robocode.util.Utils.normalRelativeAngleDegrees;

public class DJA235 extends Robot {
    private int count = 0;
    private double gunTurnAmt = 5;
    private String trackName = null;

    @Override
    public void run() {
        setBodyColor(new Color(224, 41, 250));
        setGunColor(new Color(248, 248, 3));
        setRadarColor(new Color(0, 42, 255));
        setAdjustGunForRobotTurn(true);
        while (true) {
            turnGunRight(gunTurnAmt);
            count++;
            if (count > 2) {
                gunTurnAmt = -10;
            }
            if (count > 3) {
                gunTurnAmt = 10;
            }
            if (count > 6) {
                trackName = null;
            }
        }
    }

    @Override
    public void onScannedRobot(ScannedRobotEvent e) {
        if (trackName != null && !e.getName().equals(trackName)) {
            return;
        }
        if (trackName == null) {
            trackName = e.getName();
        }
        count = 0;
        if (e.getDistance() > 150) {
            gunTurnAmt = normalRelativeAngleDegrees(e.getBearing() + (getHeading() - getRadarHeading()));
            turnGunRight(gunTurnAmt);
            fire(Integer.MAX_VALUE);
            turnRight(e.getBearing());
            ahead(e.getDistance() - 60);
            return;
        }

        turnRight(normalRelativeAngleDegrees(e.getBearing() + (getHeading() - getRadarHeading())));

        fire(Integer.MAX_VALUE);

        if (e.getDistance() < 100) {
            if (e.getBearing() > -90 && e.getBearing() <= 90) {
                back(50);
                turnGunRight(normalRelativeAngleDegrees(e.getBearing() + (getHeading() - getRadarHeading())));
                fire(3);
            } else {
                ahead(30);
            }
        }
        scan();
    }

    @Override
    public void onHitRobot(HitRobotEvent e) {
        trackName = e.getName();
        gunTurnAmt = normalRelativeAngleDegrees(e.getBearing() + (getHeading() - getRadarHeading()));
        turnGunRight(gunTurnAmt);
        fire(Integer.MAX_VALUE);
        back(50);
    }

    @Override
    public void onWin(WinEvent e) {
        for (int i = 0; i < 360; i++) {
            turnRight(10);
            fire(3);
        }
    }
}
