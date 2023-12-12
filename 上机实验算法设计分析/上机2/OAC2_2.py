def postal_service(locations):
    """
    :param locations: 一个包含居民点坐标的列表，每个坐标为一个元组 (x, y)
    :return: 邮局的坐标，一个元组 (x, y)
    """
    # 按照 x 坐标排序
    locations.sort(key=lambda loc: loc[0])

    # 递归求解
    return find_postal(locations, 0, len(locations) - 1)


def find_postal(locations, start, end):
    # 递归终止条件
    if start == end:
        return locations[start]

    # 计算中间位置
    mid = (start + end) // 2

    # 分别递归求解左右两边的邮局位置
    postal_left = find_postal(locations, start, mid)
    postal_right = find_postal(locations, mid + 1, end)

    # 计算左右两边的邮局到中间位置的距离之和
    distance_left = 0
    distance_right = 0
    for loc in locations:
        distance_left += abs(loc[0] - postal_left[0])
        distance_right += abs(loc[0] - postal_right[0])

    # 返回距离之和更小的那个邮局位置
    if distance_left < distance_right:
        return postal_left
    else:
        return postal_right