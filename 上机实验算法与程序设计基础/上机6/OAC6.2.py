def isPrime(n):
    if n == 2:
        return True
    for i in range(2,n):
        if n %i == 0:
            return False
        else:
            return True


isPrime(10000)
for i in range(4, 10000, 2):
    for l in range(2, i):
        q = i - l
        if isPrime(l) and isPrime(q):
            print("{}={}+{}".format(i, l, q))