package team.team10;

import java.awt.Color;
import robocode.*;
import robocode.util.Utils;

public class JYX221 extends AdvancedRobot
{

    public JYX221()
    {
    }

    public void run()
    {
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        setColors(Color.yellow.darker(), Color.yellow, Color.yellow.darker());
        do
        {
            turnRadarLeftRadians(1.0D);
            scan();
        } while(true);
    }

    public void onHitWall(HitWallEvent hitwallevent)
    {
        moveDir *= -1D;
    }

    public void onScannedRobot(ScannedRobotEvent scannedrobotevent)
    {
        double d = scannedrobotevent.getBearingRadians();
        int i = 28;
        double d1 = Math.min(Math.min(getX(), getY()), Math.min(getBattleFieldWidth() - getX(), getBattleFieldHeight() - getY()));
        mvAmt = (Math.random() * 700D + 500D) / 2D;
        bPow = Math.min(eEner - 0.59999999999999998D, 2.2000000000000002D);
        setMaxVelocity(8D * Math.random() + 5D);
        if(scannedrobotevent.getDistance() < 180D)
            bPow = 3D;
        if(scannedrobotevent.getDistance() > 50D)
            setTurnRightRadians(Math.cos(d = scannedrobotevent.getBearingRadians()));
        if(d1 < 42D)
            setBack(100D * moveDir);
        if(moveNum < 100 && eEner > (eEner = scannedrobotevent.getEnergy()))
            setAhead(Math.random() * mvAmt - mvAmt * 0.5D);
        if(moveNum >= 100 && moveNum < 200)
        {
            setAhead((double)(10 * startStop) * moveDir);
            if(eEner > (eEner = scannedrobotevent.getEnergy()))
                if(startStop == 0)
                    startStop = 1;
                else
                    startStop = 0;
        }
        if(moveNum >= 200 && bestMove != 0)
        {
            bestMove = 0;
            if(bestMove1 < 0.0D)
                moveNum = 150;
            else
                moveNum = 0;
        }
        d = scannedrobotevent.getBearingRadians();
        eLog = String.valueOf((char)(int)Math.round(scannedrobotevent.getVelocity() * Math.sin(scannedrobotevent.getHeadingRadians() - (d += getHeadingRadians())))).concat(eLog);
        int j;
        int k;
        while((k = eLog.indexOf(eLog.substring(0, i--), j = (int)(scannedrobotevent.getDistance() / (20D - 3D * bPow)))) < 0) ;
        do
            d += Math.asin((double)(byte)eLog.charAt(k--) / scannedrobotevent.getDistance());
        while(--j > 0);
        setTurnGunRightRadians(Utils.normalRelativeAngle(d - getGunHeadingRadians()));
        if(getEnergy() > 5D)
            setFire(bPow);
        else
            setFire(0.10000000000000001D);
        double d2 = (getHeadingRadians() + scannedrobotevent.getBearingRadians()) - getRadarHeadingRadians();
        setTurnRadarRightRadians(2D * Utils.normalRelativeAngle(d2));
    }

    public void onDeath(DeathEvent deathevent)
    {
        moveNum += 50 * bestMove;
        if(moveNum < 100)
            bestMove1 -= eEner;
        else
            bestMove1 += eEner;
    }

    public void onWin(WinEvent winevent)
    {
        if(moveNum < 100)
            bestMove1 += getEnergy();
        else
            bestMove1 -= getEnergy();
    }

    static final int patDep = 28;
    static String eLog = "00000000000000000000088887654321088";
    static double eEner;
    static int moveNum = 0;
    static int bestMove = 1;
    static double bestMove1 = 0.0D;
    static int startStop;
    static double bPow;
    static double mvAmt;
    static double moveDir = 1.0D;

}
