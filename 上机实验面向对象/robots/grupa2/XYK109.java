package grupa2;
import robocode.*;
import robocode.HitByBulletEvent;
import robocode.Robot;
import robocode.ScannedRobotEvent;
import robocode.HitRobotEvent;

//import java.awt.Color;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * ZWX140 - a robot by (your name here)
 */
public class XYK109 extends Robot
{
	/**
	 * run: ZWX140's default behavior
	 */
	public void run() {
		
		int turnDirection = 1;
		
		
		
		

		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:

		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar
			
		// Robot main loop
		while(true) {
			// Replace the next 4 lines with any behavior you would like
			ahead(100);
			turnRight(10*turnDirection);
			turnGunRight(360);
			back(100);
			turnLeft(10*turnDirection);
			turnGunRight(360);
			
			
		}
	}

	/**
	 * onScannedRobot: What to do when you see another robot
	 */
	public void onScannedRobot(ScannedRobotEvent e) {
		// Replace the next line with any behavior you would like
		if (e.getDistance() < 50 && getEnergy() > 50) {
			fire(3);
		} 
		else {
			fire(1);
		}
	}

	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 */
	public void onHitByBullet(HitByBulletEvent e) {
		// Replace the next line with any behavior you would like
		ahead(100);
		turnRight(90- e.getBearing());
	}
	
	/**
	 * onHitWall: What to do when you hit a wall
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		turnRight(90);
		ahead(100);
		
	}
	public void onHitrobot(HitRobotEvent e) {
		if (e.getBearing() >= 0) {
			int turnDirection = 1;
		} else {
			int turnDirection = -1;
		}
		turnRight(e.getBearing());
	}	
}
