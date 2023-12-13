package grupa9;
import robocode.*;
//import java.awt.Color;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * GPW133 - a robot by (your name here)
 */
public class GPW133 extends Robot
{
	/**
	 * run: GPW133's default behavior
	 */
	public void run() {
		// Initialization of the robot should be put here

		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:

		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar

		// Robot main loop
		while(true) {
			// Replace the next 4 lines with any behavior you would like
			ahead(150);
			turnRight(50);
			turnGunRight(300);
			turnRight(60);
			back(150);
			turnLeft(70);
			ahead(160);
			turnGunRight(300);
			turnRight(80);
			ahead(40);
			turnGunRight(200);
			back(150);
		}
	}

	/**
	 * onScannedRobot: What to do when you see another robot
	 */
	public void onScannedRobot(ScannedRobotEvent e) {
		// Replace the next line with any behavior you would like
		fire(1);
	}

	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 */
	public void onHitByBullet(HitByBulletEvent e) {
		// Replace the next line with any behavior you would like
		back(15);
		turnRight(50);
		ahead(40);
		turnLeft(50);
		back(30);
	}
	
	/**
	 * onHitWall: What to do when you hit a wall
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		back(15);
		turnRight(60);
		ahead(50);
		turnLeft(100);
		back(50);
		
	}	
}
