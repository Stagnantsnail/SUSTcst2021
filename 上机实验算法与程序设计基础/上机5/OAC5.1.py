menu = ['糖醋排骨','豆腐脑','油条','西瓜','苹果','南瓜','冬瓜','北瓜','东瓜','红烧肉'] #1
menu.insert(5,'胡瓜') #2
menu.insert(-1,'鲈鱼')
submenu = ['鲤鱼','黄鱼','金枪鱼','鲳鱼','鳊鱼'] #3
menu.extend(submenu)
menu.sort #4
menu.pop(3) #5
if "红烧肉" in menu: #6in
    print("在")
else:
    print("不在")
if menu.count("红烧肉") != 0: #6count
    print("在")
else:
    print("不在")
print("红烧肉首次出现列表中的位置在{}".format(menu.index('红烧肉')))
menu.remove("红烧肉")
del menu[2:11] #7
for foods in menu: #8
    print(foods,end=",")
menu.clear() #9
