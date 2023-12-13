
package grupa9;
import robocode.*;
//import java.awt.Color;此行控制机器人、武器、雷达颜色
 
// API help : http://robocode.sourceforge.net/docs/robocode/robocode/Robot.html
 
/**
 * Wangkai - a robot by (your name here)
 */
public class WKZ131 extends Robot
{
	/**
	 * run: Wangkai's default behavior
	 * run方法，控制机器人机动
	 */
	public void run() {
		// Initialization of the robot should be put here
 
		// After trying out your robot, try uncommenting the import at the top,
		// and the next line:
 
		// setColors(Color.red,Color.blue,Color.green); // body,gun,radar
 
		// Robot main loop
		while(true) {
			// Replace the next 4 lines with any behavior you would like
			turnRight(60);
			ahead(200);//前进100像素
			turnGunRight(360);
			turnRight(60);
			back(200);
			turnLeft(60);
			ahead(120);		
			turnGunRight(360);
			turnRight(60);
			ahead(200);
			turnGunRight(360);
			back(200);
		}
	}
 
	/**
	 * onScannedRobot: What to do when you see another robot
	 * 事件触发方法，当雷达扫到敌人时所进行的操作
	 */
	public void onScannedRobot(ScannedRobotEvent e) {
		// Replace the next line with any behavior you would like
		fire(3);
	}
 
	/**
	 * onHitByBullet: What to do when you're hit by a bullet
	 * 事件触发方法，当被别人击中时的操作
	 */
	public void onHitByBullet(HitByBulletEvent e) {	
		
		back(100);
		turnRight(60);
		ahead(100);
	}
	
	/**
	 * onHitWall: What to do when you hit a wall
	 * 撞墙时的操作
	 */
	public void onHitWall(HitWallEvent e) {
		// Replace the next line with any behavior you would like
		turnRight(60);
		back(300);
		turnRight(60);
	}	
}