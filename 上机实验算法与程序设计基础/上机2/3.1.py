weight = int(input("现在体重:"))
t = 0.5
for i in range(10):
    weight = weight + t
    print("在地体重:{}kg".format(weight))
    print("在月体重:{}kg".format(weight*0.165))
