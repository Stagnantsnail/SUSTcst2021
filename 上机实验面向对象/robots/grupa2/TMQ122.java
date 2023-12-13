package grupa2;
import robocode.*;
import robocode.util.*;
import java.awt.*;

public class TMQ122 extends AdvancedRobot{

	
    static String enemyLog = "000000000000000000000000000000888888888888888765432100888765432101234567888765432100"; 
    static final double FIREPOWER = 2.5; 
    static final double BULLETVEL = 20-3*FIREPOWER; 
    static final int PATTERN_DEPTH = 30; 
    static final double MOVEAMOUNT = 37.0;
    static final int DEATHLIMIT = 1; 
    static double prevEnergy; 
    static double direction = MOVEAMOUNT; 

    public void run(){
    	setColors(Color.black, Color.red, Color.black);
        setTurnRadarRight(Double.POSITIVE_INFINITY);
    }

    public void onScannedRobot(ScannedRobotEvent e){
   		    int matchLenght = PATTERN_DEPTH;
    		double absB; 
    		int i; 		 		    		
    		int index;
            if(prevEnergy > (prevEnergy = e.getEnergy()) ){
                	direction = (Math.random()*100000-50000);
                setAhead(direction);
            }
            setTurnRightRadians((Math.cos(absB = e.getBearingRadians())));
            enemyLog = String.valueOf( (char)Math.round(e.getVelocity() * Math.sin(e.getHeadingRadians() - ( absB+=getHeadingRadians() )))).concat(enemyLog);
            while((index = enemyLog.indexOf(enemyLog.substring(0, matchLenght--), (i = (int)((e.getDistance())/BULLETVEL)))) < 0); 
            do{
                absB += Math.asin(((byte)enemyLog.charAt(index--))/e.getDistance());
            }while(--i > 0);
            setTurnGunRightRadians(Utils.normalRelativeAngle(absB-getGunHeadingRadians()));
            setFire(FIREPOWER);
            setTurnRadarLeft(getRadarTurnRemaining());
    }
    public void onHitWall(HitWallEvent e){
        direction =-direction;
    }
}

