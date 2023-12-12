import heapq

# 定义一个全局的 heuristic 函数
def heuristic(node, finish):
    return abs(node[0] - finish[0]) + abs(node[1] - finish[1])

class Node:
    def __init__(self, position, parent=None, cost=0, heuristic=0):
        self.position = position
        self.parent = parent
        self.cost = cost
        self.heuristic = heuristic

    def __lt__(self, other):
        return (self.cost + self.heuristic) < (other.cost + other.heuristic)

def branch_and_bound(board, start, finish):
    pq = []
    visited = set()
    parent = {}
    g = {}  # 实际代价
    f = {}  # 期望代价 (实际代价 + 从当前节点到终点的估算代价)

    # 调用全局的 heuristic 函数
    h = heuristic(start, finish)

    # 向优先队列中添加初始节点
    start_node = Node(start, None, 0, h)
    heapq.heappush(pq, start_node)
    visited.add(start_node.position)
    g[start] = 0
    f[start] = h

    while pq:
        current_node = heapq.heappop(pq)

        # 检查是否到达目标节点
        if current_node.position == finish:
            path = []
            node = current_node
            while node is not None:
                path.append(node.position)
                node = node.parent
            path.reverse()
            return path

        # 遍历下一步
        x, y = current_node.position
        for dx, dy in [(0, 1), (1, 0), (0, -1), (-1, 0)]:  # 上、右、下、左
            next_x, next_y = x + dx, y + dy

            # 检查是否超出了边界或访问过了该节点
            if next_x < 0 or next_x >= len(board[0]) or next_y < 0 or next_y >= len(board):
                continue
            if board[next_y][next_x] == 1:
                continue
            if (next_x, next_y) in visited:
                    continue

            # 计算估算代价和实际代价
            cost = current_node.cost + 1
            _heuristic = heuristic((next_x, next_y), finish)

            # 添加节点到优先队列中
            next_node = Node((next_x, next_y), current_node, cost, _heuristic)
            heapq.heappush(pq, next_node)
            visited.add(next_node.position)
            parent[next_node.position] = current_node
            g[next_node.position] = cost
            f[next_node.position] = cost + _heuristic

    # 未找到路径，返回 None
    return None


# 示例测试代码
board = [
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 1, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
    [0, 0, 0, 0, 0, 0, 0, 0, 0, 0],
]

start = (1, 1)
finish = (8, 8)

path = branch_and_bound(board, start, finish)

if path is not None:
    print(f"寻找到路径为: {path}")
else:
    print("无法找到路径")