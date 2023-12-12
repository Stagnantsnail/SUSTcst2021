import heapq

def merge_sequences(sequence_lengths):
    total_comparisons = 0
    heap = []

    # 将序列长度添加到最小堆中
    for length in sequence_lengths:
        heapq.heappush(heap, length)

    # 持续合并两个最小的序列直到堆为空
    while len(heap) > 1:
        # 从堆中取出两个最小的序列长度
        length1 = heapq.heappop(heap)
        length2 = heapq.heappop(heap)

        # 计算合并这两个序列的比较次数，并将结果加到总比较次数中
        comparisons = length1 + length2 - 1
        total_comparisons += comparisons

        # 将合并后的序列长度放回堆中
        heapq.heappush(heap, length1 + length2)

    return total_comparisons

# 读取输入
k = int(input())
sequence_lengths = list(map(int, input().split()))

# 调用函数并输出结果
result = merge_sequences(sequence_lengths)
print(result)
