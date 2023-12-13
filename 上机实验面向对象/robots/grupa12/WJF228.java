package grupa12;
import robocode.*;
//import java.awt.Color;

// API help : https://robocode.sourceforge.io/docs/robocode/robocode/Robot.html

/**
 * WJF20200112228 - a robot by (your name here)
 */
public class WJF228 extends Robot
{
	/**
	 * run: WJF20200112228's default behavior
	 */
	public boolean forward = true;
	public double size;
	public void run() {
		// Initialization of the robot should be put here
		size = getBattleFieldWidth();
		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:

		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar

		// Robot main loop
		while(true) {
			// Replace the next 4 lines with any behavior you would like
			turnLeft(30);
			if(forward)
			ahead(size/5);
			else
			back(size/5);
		}
	}

	/**
	 * onScannedRobot: What to do when you see another robot
	 */
	public void onScannedRobot(ScannedRobotEvent e) {
		// Replace the next line with any behavior you would like
		fire(3);
		turnLeft(90);
	}

	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 */
	public void onHitByBullet(HitByBulletEvent e) {
		// Replace the next line with any behavior you would like
		turnRight(90);
		turnGunLeft(180);
}
	
	/**
	 * onHitWall: What to do when you hit a wall
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		forward = !forward;
	}	
}
