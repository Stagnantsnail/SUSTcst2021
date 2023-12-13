import os

def get_files_in_folder(folder_path):
    # 使用 os.listdir 获取文件夹内所有文件和文件夹的列表
    file_list = os.listdir(folder_path)

    # 返回文件列表
    return file_list

# 指定文件夹路径
folder_path = 'E:/ABC/Android/Criminallntent/app/src/main/res/layout'

# 调用函数获取文件夹内所有文件的名字
files = get_files_in_folder(folder_path)

# 打印文件名字
for file in files:
    print(file)
