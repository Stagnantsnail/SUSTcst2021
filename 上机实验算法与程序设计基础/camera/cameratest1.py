'''
说明：
1、打开摄像头，捕获图像，按下ESC键后把图像保存到test.jpg文件中。
2、由于使用了opencv库，需要先安装opencv，具体方法：在命令提示符窗口中输入命令：
   pip install opencv-python -i https://pypi.tuna.tsinghua.edu.cn/simple
'''
import cv2    # 导入OpenCV模块
import os
import sys

path = sys.argv[0].replace('\\', '/')  # 当前python文件名
path = path[:path.rfind('/')]  # 去掉文件名，保留目录名
os.chdir(path)  # 当前目录切换到存放python源文件目录
cam = cv2.VideoCapture(0)  # 打开摄像头
while True:  # 无条件循环
    ret_val, image = cam.read()  # 从摄像头捕获一幅图像
    if image is None:
        break
    cv2.imshow('Camera', image)  # 将图像显示在一个窗口中，窗口标题为Camera
    if cv2.waitKey(1) == 27:  # 如果按了ESC键
        cv2.imwrite('test.jpg', image)  # 将图像保存到文件
        break  # 跳出循环
cv2.destroyAllWindows()  # 关闭窗口