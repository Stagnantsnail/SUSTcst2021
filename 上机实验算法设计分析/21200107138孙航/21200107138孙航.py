from typing import List, Union, Tuple

def find_min_refills(n: int, k: int, distances: List[int]) -> Union[str, List[int]]:
    current_refill = 0  # 当前加油站的索引
    num_refills = 0  # 加油次数
    refills = []  # 加油站列表

    next_refill = None
    while current_refill <= k:
        last_refill = current_refill

        # 找到下一个可以到达的最远的加油站
        while current_refill <= k and (next_refill is None or distances[current_refill] - distances[last_refill] <= n):
            next_refill = current_refill
            current_refill += 1

        # 如果无法到达下一个加油站，则无解
        if next_refill is None:
            return "No Solution"

        # 如果不是最后一个加油站，则加油
        if next_refill <= k:
            num_refills += 1
            refills.append(next_refill)

    return num_refills, refills


# 从输入文件中读取数据
with open('input.txt', 'r') as file:
    n, k = map(int, file.readline().split())
    distances = list(map(int, file.readline().split()))

# 调用函数解决问题
result = find_min_refills(n, k, distances)

# 将结果写入输出文件
with open('output.txt', 'w') as file:
    if isinstance(result, str):
        file.write(result)
    else:
        file.write(str(result[0]) + '\n')
        file.write(' '.join(str(x+1) for x in result[1]))
