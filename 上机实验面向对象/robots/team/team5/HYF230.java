package team.team5;

import robocode.*;
import java.awt.*;
import java.awt.Event;
import javax.lang.model.element.ExecutableElement;
import javax.swing.text.Document;
import robocode.AdvancedRobot;
import robocode.HitByBulletEvent;
import robocode.HitWallEvent;
import robocode.Robot;
import robocode.ScannedRobotEvent;

 public class HYF230 extends AdvancedRobot{
 	private double eDist; //对方的距离
 	private double move; //移动的距离
 	private double radarMove = 45; //雷达移动的角度
 	private double dFirePower; //火力
 	boolean movingForward;

  public void run() {
  eDist = 300;
  setColors(Color.ORANGE, Color.BLUE, Color.RED, Color.WHITE, Color.GRAY);
  while(true){
  	double period = 4*((int)(eDist/80)); //周期；敌人越接近，周期越短，移动越频繁
  	if(getTime()%period == 0){
  		move = (Math.random()*2-1)*(period*8 - 25);
  	    setAhead(move + ((move >= 0) ? 25: -25));
  	}
  	//避免撞墙
  	double heading = getHeadingRadians(); //取得bot方向的弧度数
  	double x = getX() + move*Math.sin(heading); //移动move后将要达到的x坐标
  	double y = getY() + move*Math.cos(heading); //移动move后将要达到的y坐标
  	double dWidth = getBattleFieldWidth(); //战场的宽度
  	double dHeight = getBattleFieldHeight(); //战场的长度
  	//当(x,y)超过指定的范围，则反向移动move
  	if(x < 30 || x > dWidth-30 || y < 30 || y > dHeight-30){
  		setBack(move);
  	}
      turnRadarLeft(radarMove); //转动雷达
      execute();
  }
  }

 public void onHitWall(HitWallEvent e) {
 	reverseDirection();
 }

 public void reverseDirection() 
 {
 	if (movingForward) {
 		setBack(40000);
 		movingForward = false;
 	} else {
 		setAhead(40000);
 		movingForward = true;
 	}
 }

  public void onScannedRobot(ScannedRobotEvent e) {
  eDist = e.getDistance(); //取得对方距离
  radarMove = -radarMove; //设置雷达
  double eBearing = e.getBearingRadians(); //取得和对方相对角度的弧度数
  setTurnLeftRadians(Math.PI/2 - eBearing);
  setTurnGunRightRadians(robocode.util.Utils.normalRelativeAngle(getHeadingRadians() + eBearing - getGunHeadingRadians()));
  dFirePower = 400/eDist;
  if (dFirePower > 3){
     dFirePower = 3;
    }
  fire(dFirePower);
  }

  public void onHitRobot(HitRobotEvent e) {
  // If we're moving the other robot, reverse!
  if (e.isMyFault()) {
  	reverseDirection();
    }
  }
}
