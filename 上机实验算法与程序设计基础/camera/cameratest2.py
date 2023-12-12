'''
说明：
1、打开摄像头，捕获图像，并保存到视频文件中，按下ESC键退出程序。
2、由于使用了opencv库，如果还未安装opencv库，则在命令提示符窗口中输入命令：
   pip install opencv-python -i https://pypi.tuna.tsinghua.edu.cn/simple
'''
import cv2    # 导入OpenCV模块
from datetime import datetime  # 导入datetime模块中的datetime类
import os
import sys

path = sys.argv[0].replace('\\', '/')  # 当前python文件名
path = path[:path.rfind('/')]  # 去掉文件名，保留目录名
os.chdir(path)  # 当前目录切换到存放python源文件目录
cam = cv2.VideoCapture(0)  # 打开摄像头
width, height = 1280, 720
cam.set(3, width)  # 水平分辨率设置为1280
cam.set(4, height)   # 垂直分辨率设置为720
fourcc = cv2.VideoWriter_fourcc(*'mp4v')
out = cv2.VideoWriter('test.mp4', fourcc, 10, (width, height))
while True:  # 无条件循环
    ret_val, image = cam.read()  # 从摄像头捕获一幅图像
    timestr = datetime.now().strftime('%Y-%m-%d %H:%M:%S')  # 获取当前时间
    # 在左上角显示当前时间
    cv2.putText(image, timestr, (5, 25),  cv2.cv2.FONT_HERSHEY_SIMPLEX, 0.75, (0, 0, 255), 2)
    out.write(image) # 将图像写入MP4文件
    cv2.imshow('Camera', image)  # 将图像显示在一个窗口中，窗口标题为Camera
    if cv2.waitKey(1) == 27:  # 如果按了ESC键
        break  # 跳出循环
out.release()
cv2.destroyAllWindows()  # 关闭窗口