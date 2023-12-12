dayup = 0.01
F = [10, 15]
for k in F:
    now = 1
    s = 0
    for i in range(365):
        if i%k != 0:
            if (i-(k+1)*s)%7 not in [1, 2, 0]:
                now = now*(1 + dayup)
            else:
                now = now
        else:
            s += 1
            now  = now
    print("每{}天休息一次。365天后的能力为{:.2f}".format(k,now))
