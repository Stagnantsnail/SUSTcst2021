def heapify(arr, n, i):
    largest = i  # 初始化最大元素为根节点
    l = 2 * i + 1  # 左子节点的索引
    r = 2 * i + 2  # 右子节点的索引

    # 如果左子节点比根节点大，则更新最大元素
    if l < n and arr[i] < arr[l]:
        largest = l

    # 如果右子节点比当前最大元素大，则更新最大元素
    if r < n and arr[largest] < arr[r]:
        largest = r

    # 如果最大元素不是根节点，则交换根节点和最大元素
    if largest != i:
        arr[i], arr[largest] = arr[largest], arr[i]

        # 递归地对子树进行堆化
        heapify(arr, n, largest)


def heap_sort(arr):
    n = len(arr)

    # 构建最大堆
    for i in range(n // 2 - 1, -1, -1):
        heapify(arr, n, i)

    # 一个个从堆顶取出元素
    for i in range(n - 1, 0, -1):
        arr[i], arr[0] = arr[0], arr[i]  # 将当前最大元素移到数组末尾
        heapify(arr, i, 0)  # 对剩余的堆进行堆化

    return arr

input_str = input( )
arr = list(map(int, input_str.split(",")))

sorted_arr = heap_sort(arr)

print(",".join(map(str, sorted_arr)))
