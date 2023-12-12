import numpy as np

# 定义省份列表
provinces = ["北京", "上海", "天津", "重庆", "哈尔滨", "长春", "沈阳", "呼和浩特", "石家庄", "乌鲁木齐", "兰州", "西宁", "西安", "银川", "郑州", "济南", "太原", "合肥", "长沙", "武汉", "南京", "成都", "贵阳", "昆明", "南宁", "拉萨", "杭州", "南昌", "广州", "福州", "台湾"]

# 定义邻接矩阵
adj_matrix = np.zeros((len(provinces), len(provinces)))

# 填充邻接矩阵
adj_matrix[0][2] = 54.5
adj_matrix[2][8] = 128.5
adj_matrix[7][8] = 62.5
adj_matrix[4][5] = 113.5
adj_matrix[4][7] = 198
adj_matrix[5][6] = 95.5
adj_matrix[5][7] = 177.5
adj_matrix[6][7] = 177.5
adj_matrix[6][8] = 119
adj_matrix[6][13] = 138.5
adj_matrix[6][14] = 82
adj_matrix[8][14] = 62.5
adj_matrix[8][15] = 114
adj_matrix[8][16] = 71.5
adj_matrix[8][18] = 457
adj_matrix[9][18] = 217
adj_matrix[10][18] = 493
adj_matrix[10][20] = 32.5
adj_matrix[10][21] = 135.5
adj_matrix[10][23] = 224
adj_matrix[12][16] = 102
adj_matrix[12][17] = 239
adj_matrix[12][19] = 178.5
adj_matrix[12][20] = 119
adj_matrix[12][22] = 263
adj_matrix[13][15] = 260.5
adj_matrix[13][16] = 265
adj_matrix[14][16] = 178.5
adj_matrix[16][20] = 133
adj_matrix[16][21] = 67
adj_matrix[17][21] = 259
adj_matrix[17][22] = 268.5
adj_matrix[18][19] = 164.5
adj_matrix[18][21] = 310.5
adj_matrix[19][20] = 310.5
adj_matrix[19][21] = 314
adj_matrix[19][27] = 64.5
adj_matrix[19][28] = 316
adj_matrix[20][28] = 119
adj_matrix[20][29] = 174
adj_matrix[21][29] = 263.5
adj_matrix[21][30] = 268
adj_matrix[21][31] = 1840
adj_matrix[22][28] = 302.5
adj_matrix[22][30] = 237
adj_matrix[22][32] = 164.5
adj_matrix[23][31] = 257.5
adj_matrix[24][25] = 183.5
adj_matrix[24][26] = 333
adj_matrix[25][26] = 149.5
adj_matrix[25][27] = 276
adj_matrix[26][27] = 262
adj_matrix[28][29] = 210.5
adj_matrix[29][30] = 122
adj_matrix[30][32] = 137.5
adj_matrix[30][33] = 139
adj_matrix[31][32] = 214
adj_matrix[31][33] = 222.5

print(adj_matrix)
