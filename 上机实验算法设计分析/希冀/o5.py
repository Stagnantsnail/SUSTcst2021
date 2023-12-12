def find_shortest_path(rows, cols, grid, start, end):
    directions = [(0, 1), (1, 0), (0, -1), (-1, 0)]  # 可以移动的方向：右、下、左、上
    visited = [[False] * cols for _ in range(rows)]  # 记录方格是否已经访问过
    distances = [[float('inf')] * cols for _ in range(rows)]  # 记录方格到起点的最短距离
    parents = [[None] * cols for _ in range(rows)]  # 记录方格的父节点，用于还原路径

    queue = [(start[0] - 1, start[1] - 1, 0)]  # 使用队列进行广度优先搜索
    visited[start[0] - 1][start[1] - 1] = True
    distances[start[0] - 1][start[1] - 1] = 0

    while queue:
        x, y, dist = queue.pop(0)

        if (x, y) == (end[0] - 1, end[1] - 1):
            break  # 找到终点，结束搜索

        for dx, dy in directions:
            nx, ny = x + dx, y + dy
            if 0 <= nx < rows and 0 <= ny < cols and grid[nx][ny] == 0 and not visited[nx][ny]:
                visited[nx][ny] = True
                distances[nx][ny] = dist + 1
                parents[nx][ny] = (x, y)
                queue.append((nx, ny, dist + 1))

    if not visited[end[0] - 1][end[1] - 1]:
        return None  # 无法到达终点

    # 还原最短路径
    path = []
    x, y = end[0] - 1, end[1] - 1
    while (x, y) != (start[0] - 1, start[1] - 1):
        path.append((x + 1, y + 1))
        x, y = parents[x][y]
    path.append(start)
    path.reverse()

    return distances[end[0] - 1][end[1] - 1], path


# 读取输入
rows, cols = map(int, input().split())

grid = []
for _ in range(rows):
    row = list(map(int, input().split()))
    grid.append(row)

start = tuple(map(int, input().split()))
end = tuple(map(int, input().split()))

# 解决问题并输出结果
result = find_shortest_path(rows, cols, grid, start, end)
if result is None:
    print("无法到达终点")
else:
    distance, path = result
    print(distance)
    print("-->".join([f"{x},{y}" for x, y in path]))
