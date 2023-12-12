import random
ls = []
for i in range(1000):
    tot = chr(ord('a') + random.randint(0, 26))
    ls.append(tot)
full = {}
for i in ls:
    full[i] = full.get(i, 0)+1
print(full)