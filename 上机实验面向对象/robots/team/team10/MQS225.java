package team.team10;


import java.awt.Color;
import java.awt.geom.Point2D;
import java.util.Vector;
import robocode.*;
import robocode.util.Utils;

public class MQS225 extends AdvancedRobot
{

    public MQS225()
    {
    }

    public void run()
    {
        setColors(Color.white, Color.white, new Color(140, 15, 16));
        setAdjustGunForRobotTurn(true);
        setAdjustRadarForGunTurn(true);
        for(; waves.size() > 3500; waves.remove(0));
        do
            turnRadarRightRadians(5D);
        while(true);
    }

    public void onBulletHit(BulletHitEvent bullethitevent)
    {
        enemyEnergy = bullethitevent.getEnergy();
    }

    public void onHitByBullet(HitByBulletEvent hitbybulletevent)
    {
        enemyEnergy += hitbybulletevent.getPower() * 3D;
    }

    public void onHitRobot(HitRobotEvent hitrobotevent)
    {
        enemyEnergy -= 0.59999999999999998D;
    }

    public void onScannedRobot(ScannedRobotEvent scannedrobotevent)
    {
        long l = getTime();
        java.awt.geom.Point2D.Double double5 = null;
        double d4;
        double d6;
        double d7;
        java.awt.geom.Point2D.Double double3;
        java.awt.geom.Point2D.Double double1 = nextPoint(double3 = new java.awt.geom.Point2D.Double(getX(), getY()), d7 = Utils.normalRelativeAngle(scannedrobotevent.getBearingRadians() + getHeadingRadians()), d4 = d6 = scannedrobotevent.getDistance());
        java.awt.geom.Point2D.Double double4 = new java.awt.geom.Point2D.Double(getBattleFieldWidth() / 2D, getBattleFieldHeight() / 2D);
        setTurnRadarRightRadians(Math.sin(d7 - getRadarHeadingRadians()));
        double d8 = enemyEnergy - scannedrobotevent.getEnergy();
        enemyEnergy = scannedrobotevent.getEnergy();
        if(Math.abs(d8 - 1.55D) < 1.46D)
        {
            lastEnemyBulletPower = d8;
            enemyLastFireTime = l;
        }
        boolean flag = l - enemyLastFireTime > 50L;
        if(Math.abs(getDistanceRemaining()) < 53D || flag)
        {
            if(Math.abs(d8 - 1.55D) < 1.46D || d6 < 200D)
            {
                double d9 = Math.abs((d7 + 6.2831853071795862D) % 1.5707963267948966D);
                boolean flag1 = double3.distance(double4) < double4.distance(0.0D, 0.0D) / 2D;
                boolean flag2 = d9 < 0.39269908169872414D || d9 > 2.748893571891069D || flag1;
                double d3 = 2D * Math.asin(4D / (20D - lastEnemyBulletPower * 3D));
                if(flag2)
                    d3 = Math.asin(8D / (20D - lastEnemyBulletPower * 3D));
                d3 += 25D / d6;
                d4 = Math.max(170D, d4);
                double d;
                double d2;
                do
                {
                    d = Math.random() * d3 * 2D - d3;
                    d2 = d4;
                    if(flag2)
                        d2 /= Math.cos(d);
                    d4 -= 10D;
                } while(distanceToWall(double5 = nextPoint(double1, d7 + d, -d2)) < 24D);
            } else
            if(getDistanceRemaining() == 0.0D)
                double5 = nextPoint(double1, d7 + 9.9999999999999995E-007D, -d6);
            if(flag)
                double5 = double1;
            if(double5 != null)
            {
                double d1;
                double d5;
                setAhead((double)((d1 = Utils.normalRelativeAngle(Wave.getAngle(double5, double3) - getHeadingRadians())) != (d5 = Math.atan(Math.tan(d1))) ? -1 : 1) * double3.distance(double5));
                setTurnRightRadians(d5);
            }
        }
        setMaxVelocity(Math.abs(getTurnRemaining()) <= 45D ? 8D : 0.0D);
        double d11 = Math.min(3D, enemyEnergy / 5D);
        double d10 = 0.0D;
        int k = waves.size();
        for(int i = k - 1; i >= 0 && i > k - 201; i--)
            ((Wave)waves.elementAt(i)).test(double1, l);

        if((power > 0.0D && getEnergy() - power > 1.0D && Math.abs(preDiffAngle) < 0.34999999999999998D || d6 < 150D) && (getEnergy() < enemyEnergy || enemyEnergy > 2D || !flag) && setFireBullet(power) != null)
            d10 = power;
        power = 0.0D;
        waves.add(new Wave(double3, d10, l, d7, d6, (d10 = scannedrobotevent.getVelocity()) * Math.sin(scannedrobotevent.getHeadingRadians() - d7), double1.distance(double4)));
        preDiffAngle = 0.0D;
        if(getGunHeat() < 0.40000000000000002D)
        {
            double d12 = (1.0D / 0.0D);
            for(int j = 74; j < k; j++)
            {
                Wave wave = (Wave)waves.elementAt(j);
                Wave wave1 = (Wave)waves.elementAt(k);
                if(wave.willHitDiffAngle >= 10D || Math.abs(wave.distance - wave1.distance) >= 2D)
                    continue;
                int i1 = 0;
                double d15 = 0.0D;
                double d16 = wave.willHitDiffAngle;
                double d14;
                double d13 = d14 = Math.pow((power - wave.power) / 9D, 2D);
                do
                {
                    d13 += Wave.getComVal(waves.elementAt(k - i1), waves.elementAt(j - i1), 1.0D) / (d15 = d15 * 2D + 1.0D);
                    d14 += Wave.getComVal(waves.elementAt(k - i1), waves.elementAt(j - i1), -1D) / d15;
                } while((i1 += 6) < 73);
                if(d14 < d13)
                {
                    d13 = d14;
                    d16 = -wave.willHitDiffAngle;
                }
                if(d13 >= d12)
                    continue;
                java.awt.geom.Point2D.Double double2 = nextPoint(double3, d7 + d16, wave.velocity);
                if(distanceToWall(double2) >= 18D)
                {
                    d12 = d13;
                    preDiffAngle = d16;
                    power = d11;
                }
            }

        }
        setTurnGunLeftRadians(preDiffAngle = Utils.normalRelativeAngle(getGunHeadingRadians() - d7 - preDiffAngle));
        scan();
    }

    public double distanceToWall(java.awt.geom.Point2D.Double double1)
    {
        return Math.min(Math.min(double1.x, getBattleFieldWidth() - double1.x), Math.min(double1.y, getBattleFieldHeight() - double1.y));
    }

    public static java.awt.geom.Point2D.Double nextPoint(java.awt.geom.Point2D.Double double1, double d, double d1)
    {
        return new java.awt.geom.Point2D.Double(double1.x + Math.sin(d) * d1, double1.y + Math.cos(d) * d1);
    }

    private static Vector waves = new Vector();
    private static double preDiffAngle;
    private static double power = 0.0D;
    private static double enemyEnergy;
    private static double lastEnemyBulletPower;
    private static long enemyLastFireTime;

}
