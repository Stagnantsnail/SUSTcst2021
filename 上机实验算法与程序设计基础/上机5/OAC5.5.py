ls = [3, 4, 7, 11, 19, 25, 35, 46, 54, 78, 99]
n = int(input())
ls.insert(-1, n)
x = len(ls)
if ls[1] < ls[2]:
    for i in range(x):
        for j in range(x-i-1):
            if ls[j] > ls[j+1]:
                ls[j],ls[j+1] = ls[j+1],ls[j]
else:
    for i in range(x):
        for j in range(x-i-1):
            if ls[j] < ls[j+1]:
                ls[j],ls[j+1] = ls[j+1],ls[j]
print(ls)
