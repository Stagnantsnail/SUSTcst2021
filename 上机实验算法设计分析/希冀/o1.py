import sys
from itertools import permutations

# 获取城市距离矩阵
def get_distance_matrix(n):
    matrix = []
    for i in range(n):
        row = list(map(int, input().split(',')))
        matrix.append(row)
    return matrix

# 计算路径距离
def get_path_distance(path, matrix):
    distance = 0
    for i in range(len(path)-1):
        distance += matrix[path[i]][path[i+1]]
    distance += matrix[path[-1]][path[0]]
    return distance

n = int(input())
distance_matrix = get_distance_matrix(n)

min_distance = sys.maxsize
# 获取所有路径的排列
paths = permutations(range(n))
for path in paths:
    # 只考虑起点为0的路径
    if path[0] != 0:
        break
    # 计算路径距离
    distance = get_path_distance(path, distance_matrix)
    if distance < min_distance:
        min_distance = distance

print(min_distance)