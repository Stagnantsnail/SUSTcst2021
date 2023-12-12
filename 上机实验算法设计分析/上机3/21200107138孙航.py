def bron_kerbosch(r, p, x, graph, max_clique):
    if not p and not x:
        if len(r) > len(max_clique):
            max_clique[:] = r
        return
    for v in p.copy():
        if len(r) + len(p) <= len(max_clique):
            return
        if len(r.union([v])) > len(max_clique):
            max_clique[:] = r.union([v])
        bron_kerbosch(r.union([v]), p.intersection(graph[v]), x.intersection(graph[v]), graph, max_clique)
        p.discard(v)
        x.add(v)

def max_clique(graph):
    p = set(graph.keys())
    r = set()
    x = set()
    max_clique = []
    bron_kerbosch(r, p, x, graph, max_clique)
    return len(max_clique)

# 测试 bron_kerbosch 和 max_clique 函数
# 如果正常输出测试通过，则证明算法理论正确
# 如果出现测试问题，则证明问题有误

# 测试1：对于一个空图，最大团的大小应该为0
graph1 = {}
assert max_clique(graph1) == 0

# 测试2：对于单个节点的图，最大团的大小应该为1
graph2 = {'A': set()}
assert max_clique(graph2) == 1

# 测试3：对于两个节点之间的边，最大团的大小应该为2
graph3 = {'A': {'B'}, 'B': {'A'}}
assert max_clique(graph3) == 2

# 测试4：对于一个三角形，最大团的大小应该为3
graph4 = {'A': {'B', 'C'}, 'B': {'A', 'C'}, 'C': {'A', 'B'}} 
assert max_clique(graph4) == 3

# 测试5：对于一个完全图，最大团的大小应该为节点数
graph5 = {'A': {'B', 'C', 'D', 'E'}, 'B': {'A', 'C', 'D', 'E'},
          'C': {'A', 'B', 'D', 'E'}, 'D': {'A', 'B', 'C', 'E'},
          'E': {'A', 'B', 'C', 'D'}}
assert max_clique(graph5) == 5

print("所有测试通过！")