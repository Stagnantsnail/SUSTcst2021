package grupa1;
import robocode.*;
public class QCS108 extends AdvancedRobot{
	private double eDist;
	private double move;
	private double radarMove = 45;
	private double dFirePower;
	public void run() {
		eDist = 400;
		while(true){
			double period = 4*((int)(eDist/80));
			if(getTime()%period == 0){
				move = (Math.random()*2-1)*(period*8 - 25);
				setAhead(move + ((move >= 0) ? 25: -25));
			}
			double heading = getHeadingRadians();
			double x=getX()+move*Math.sin(heading);
			double y=getY()+move*Math.cos(heading);
			double dWidth = getBattleFieldWidth();
			double dHeight = getBattleFieldHeight();
			if(x < 30 || x > dWidth-30 || y < 30 || y > dHeight-30){
				setBack(move);
			}
			turnRadarLeft(radarMove); 
		}
	}
	public void onScannedRobot(ScannedRobotEvent e){
		eDist = e.getDistance();
		radarMove = -radarMove;
		double eBearing = e.getBearingRadians( );
		setTurnLeftRadians(Math.PI/2 - eBearing);
		setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(getHeadingRadians() + eBearing - getGunHeadingRadians()));
		dFirePower = 400/eDist;
		if (dFirePower > 3){
			dFirePower = 3;
		}
		fire(dFirePower);
	}
}
