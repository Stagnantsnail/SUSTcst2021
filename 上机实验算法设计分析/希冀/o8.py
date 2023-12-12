def lcs(X, Y):
    m = len(X)
    n = len(Y)
    # 创建一个二维数组，用于记录最长公共子序列的长度
    L = [[0] * (n + 1) for i in range(m + 1)]

    # 填充数组
    for i in range(m + 1):
        for j in range(n + 1):
            if i == 0 or j == 0:
                L[i][j] = 0
            elif X[i-1] == Y[j-1]:
                L[i][j] = L[i-1][j-1] + 1
            else:
                L[i][j] = max(L[i-1][j], L[i][j-1])

    # 获取最长公共子序列
    index = L[m][n]
    lcs = [""] * index

    i = m
    j = n
    while i > 0 and j > 0:
        if X[i-1] == Y[j-1]:
            lcs[index-1] = X[i-1]
            i -= 1
            j -= 1
            index -= 1
        elif L[i-1][j] > L[i][j-1]:
            i -= 1
        else:
            j -= 1

    return lcs

# 读取输入
X = input().split()
Y = input().split()

# 获取最长公共子序列
result = lcs(X, Y)

# 输出结果
print(result)
