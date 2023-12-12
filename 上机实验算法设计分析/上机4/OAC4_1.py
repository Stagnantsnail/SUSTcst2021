def lcs1(X, Y):
    m, n = len(X), len(Y)
    # 初始化dp矩阵
    dp = [[0] * (n + 1) for _ in range(m + 1)]
    # 通过dp填充矩阵
    for i in range(1, m + 1):
        for j in range(1, n + 1):
            if X[i - 1] == Y[j - 1]:        # 当前字符相等，是公共子序列的一个字符
                dp[i][j] = dp[i - 1][j - 1] + 1
            else:                           # 当前字符不相等，不是公共子序列的字符，取之前的最大值
                dp[i][j] = max(dp[i - 1][j], dp[i][j - 1])

    # 判断是否存在公共子序列，如果存在，构建最长公共子序列
    lcs_len = dp[m][n]
    if lcs_len == 0:
        print("不存在公共子序列")
        return None    # 如果不存在公共子序列，返回 None
    
    # 倒序遍历dp矩阵，构建最长公共子序列
    indices = []
    i, j = m, n
    while i > 0 and j > 0:
        if X[i - 1] == Y[j - 1]:
            indices.append(i - 1)
            i -= 1
            j -= 1
        elif dp[i][j - 1] > dp[i - 1][j]:
            j -= 1
        else:
            i -= 1
    return ''.join(X[idx] for idx in reversed(indices))


X = 'ABCBDAB'
Y = 'E'
lcs2 = lcs1(X, Y)
print(lcs2)