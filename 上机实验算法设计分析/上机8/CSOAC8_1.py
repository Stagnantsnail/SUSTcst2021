import pandas as pd
import openpyxl
data_path = r"E:\ABC\上机实验算法设计分析\上机8\price.xlsx"
wb = openpyxl.load_workbook(data_path)
for sheet in wb.worksheets:
    for row in sheet:
        for cell in row:
            if cell.value is not None and isinstance(cell.value, str):
                cell.value = cell.value.encode('gbk', 'ignore').decode('utf-8', 'ignore')
def greed_single_search(idx, pres_idxs, matrix):
    temp_c, temp_idx = 9999, 0
    for (i, c) in enumerate(matrix[idx]):
        # 9999 means unavailable
        if c == 9999:
            continue
        # do not repeat the city
        if i in pres_idxs:
            continue
        temp_c = c
        temp_idx = i
    return temp_c, temp_idx
def grid_all_search(idx, pres_idxs, k, matrix):
    possible_costs, possible_indexes = [], []
    for (i, c) in enumerate(matrix[idx]):
        # 9999 means unavailable
        if c == 9999:
            continue
        # do not repeat the city
        if i in pres_idxs:
            continue
        possible_costs.append(c)
        possible_indexes.append(i)
    possible_options = sorted(
        zip(possible_costs, possible_indexes), key=lambda x: x[0], reverse=False
    )
    possible_costs = [i[0] for i in possible_options]
    possible_indexes = [i[1] for i in possible_options]
    return possible_costs[:k], possible_indexes[:k]
def beam_search(idx, pres_idxs, K, N, matrix):
    costs, indexes = [], []
    possible_costs, possible_indexes = grid_all_search(idx, pres_idxs, K, matrix)
    for (p_cost, p_idx) in zip(possible_costs, possible_indexes):
        total_cost = p_cost
        pres_idxs = [idx]
        pres_idxs.append(p_idx)
        for _ in range(len(matrix)):
            temp_c, temp_idx = greed_single_search(p_idx, pres_idxs, matrix)
            if temp_c == 9999:
                break
            if total_cost + temp_c > N:
                break
            total_cost += temp_c
            pres_idxs.append(temp_idx)
            p_idx = temp_idx
        costs.append(total_cost)
        indexes.append(pres_idxs)
    final_result = sorted(zip(costs, indexes), key=lambda x: len(x[1]), reverse=True)
    return final_result[0]
def main():
    idx = 20
    pres_idxs = [idx]
    N = 1e10
    K = 10


    df = pd.read_excel(data_path).values.tolist()
    matrix = [i[1:] for i in df]
    cities = [i[0] for i in df]
    final_costs, final_indexes = beam_search(idx, pres_idxs, K, N, matrix)
    for i in final_indexes:
        city = cities[i]
        print("->" + str(city), end=" ")
    print("\n最终花费为：%d" % final_costs)

if __name__ == "__main__":
    main()