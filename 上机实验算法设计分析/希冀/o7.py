def find_max_clique(adj_matrix):
    n = len(adj_matrix)  # 图中顶点的个数

    # 回溯法查找最大团
    def backtrack(curr_clique, candidates):
        if not candidates:  # 所有候选节点都被考察过
            return curr_clique

        max_clique = []
        for candidate in candidates:
            if all(adj_matrix[curr][candidate] == 1 for curr in curr_clique):
                # 将候选节点添加到当前团中
                curr_clique.append(candidate)
                # 从候选节点中删除与该节点相连的顶点
                new_candidates = [v for v in candidates if v != candidate and adj_matrix[v][candidate] == 1]
                # 递归继续查找
                new_clique = backtrack(curr_clique, new_candidates)
                if len(new_clique) > len(max_clique):
                    max_clique = new_clique
                # 回溯，将候选节点从当前团中移除
                curr_clique.pop()

        return max_clique


def main():
    # 读取邻接矩阵
    adj_matrix = []
    while True:
        try:
            row = input().split(',')
            adj_matrix.append(list(map(int, row)))
        except EOFError:
            break

    # 查找最大团
    max_clique = find_max_clique(adj_matrix)

    # 输出结果
    print("最大团顶点个数:", len(max_clique))
    print("最大团为:", max_clique)


if __name__ == '__main__':
    main()
