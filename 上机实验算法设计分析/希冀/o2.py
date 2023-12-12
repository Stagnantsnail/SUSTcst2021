import itertools

def calculate_distance(point1, point2):
    """
    计算两个点之间的曼哈顿距离
    """
    x1, y1 = point1
    x2, y2 = point2
    return abs(x1 - x2) + abs(y1 - y2)

def calculate_total_distance(post_office, resident_points):
    """
    计算居民点到邮局的距离总和
    """
    total_distance = 0
    for point in resident_points:
        total_distance += calculate_distance(point, post_office)
    return total_distance

def find_best_post_office(resident_points):
    """
    找到最佳邮局位置
    """
    min_total_distance = float('inf')
    best_post_office = None

    # 遍历所有居民点作为邮局位置的组合
    for post_office in itertools.combinations(resident_points, 1):
        total_distance = calculate_total_distance(post_office[0], resident_points)
        if total_distance < min_total_distance:
            min_total_distance = total_distance
            best_post_office = post_office[0]

    return min_total_distance

# 读取输入
n = int(input())
resident_points = []
for _ in range(n):
    x, y = map(int, input().split())
    resident_points.append((x, y))

# 找到最佳邮局位置并计算最小距离总和
min_distance = find_best_post_office(resident_points)

# 输出结果
print(min_distance)
