import numpy as np 

import matplotlib.pyplot as plt 

from matplotlib.table import Table 

from xml.dom.minidom import Document

#手动输入格子的大小

WORLD_SIZE = int(input("请输入行数:"))

# 起点和终点的位置(下标从0开始,下同)

START_POS = [0,0]

END_POS = [WORLD_SIZE-1, WORLD_SIZE-1]

# 折扣因子

DISCOUNT = 0.9

# 动作集={上,下,左,右}

ACTIONS = [np.array([0, -1]),  # left

           np.array([-1, 0]),  # up

           np.array([0, 1]),   # right

           np.array([1, 0])]   # down

# 策略,每个动作等概率

ACTION_PROB = 0.25
def write_datato_xml(data,name):

    # 实例化一个Domcument

    dom = Document()

    # 创建根节点

    paper = dom.createElement("Paper")

    # 将根节点添加到domcument中

    dom.appendChild(paper)

    # 循环遍历所有数据，写入domcument中

    # 将sortnumber 写入

    for x in range(len(data)):

        # 创建sortnumber标签

        sortnumber = dom.createElement(name)

        # 将sortnumber加入到根节点paper

        paper.appendChild(sortnumber)

        # 取出每一个数据

        x_data = data[x]

        # 创建text标签

        sortnumber_text = dom.createTextNode(x_data)

        # 将text标签加入到sortnumber标签中

        sortnumber.appendChild(sortnumber_text)

        # 添加属性

        sortnumber.setAttribute("迭代次数",'{}'.format(x))

    with open("E:\ABC\机器学习\data.xml",'w',encoding='utf-8') as f:

        # f:文件对象，indent：每个tag前面填充的字符，addindent:每个子节点的缩进字符，newl：每个tag后填充的字符

        dom.writexml(f, indent='\t', newl='\n', addindent='\t')

        f.close()
def draw_image(image):

    fig, ax = plt.subplots()

    ax.set_axis_off()

    tb = Table(ax, bbox=[0, 0, 1, 1])

    nrows, ncols = image.shape

    width, height = 1.0/ ncols, 1.0/ nrows

    # 添加表格

    for (i, j), val in np.ndenumerate(image):

        if [i,j] == START_POS:

            tb.add_cell(i, j, width, height, text=val,

                    loc='center', facecolor='Blue')

        elif [i,j] == END_POS:

            tb.add_cell(i, j, width, height, text=val,

                    loc='center', facecolor='Red')

        else:

            tb.add_cell(i, j, width, height, text=val,

                    loc='center', facecolor='white')

    # 行标签

    for i, label in enumerate(range(len(image))):

        tb.add_cell(i, -1, width, height, text=label + 1, loc='right',

                    edgecolor='none', facecolor='none')

    # 列标签

    for j, label in enumerate(range(len(image))):

        tb.add_cell(WORLD_SIZE, j, width, height / 2, text=label + 1, loc='center',

                    edgecolor='none', facecolor='none')

    ax.add_table(tb)
def step(state, action):

    if state == START_POS:

        return START_POS, 0

    if state == END_POS:

        return END_POS, 0

    next_state = (np.array(state) + action).tolist()

    x, y = next_state

    # 判断是否出界

    if x < 0 or x >= WORLD_SIZE or y < 0 or y >= WORLD_SIZE:

        reward = -1.0

        next_state = state

    else:

        reward = -1.0

    return next_state, reward
def grid_world_value_function():

    # 状态价值函数的初值

    value = np.zeros((WORLD_SIZE, WORLD_SIZE))

    episode = 0

    history = {}

    status = [];

    while True:

        episode = episode + 1

        new_value = np.zeros_like(value)

        for i in range(WORLD_SIZE):

            for j in range(WORLD_SIZE):

                for action in ACTIONS:

                    (next_i, next_j), reward = step([i, j], action)

                    # bellman equation

                    # 由于每个方向只有一个reward和s'的组合，这里的p(s',r|s,a)=1

                    # 贝尔曼期望方程

                    new_value[i, j] += ACTION_PROB * (reward + DISCOUNT * value[next_i, next_j])

        delta  = np.sum(np.abs(new_value - value))

        history[episode] = delta

        # 迭代终止条件: delta小于1e-4

        if delta  < 1e-4:

            draw_image(np.round(new_value, decimals=2))

            plt.title('$v_{\pi}$')

            plt.show()

            plt.close()

            break

        # 观察每一轮次状态价值函数及其delta的变化情况

        value1 = f"第{episode}轮-delta：{np.round(delta ,decimals=5)}:\n{np.round(new_value,decimals=2)}";

        status.append(value1);

#         print(f"{episode}-{np.round(delta ,decimals=5)}:\n{np.round(new_value,decimals=2)}")

        value = new_value

    write_datato_xml(status,"grid_world_value_function")

    return history, value
def grid_world_optimal_policy():

    value = np.zeros((WORLD_SIZE, WORLD_SIZE))

    # 通过一个数组来表示每一个格子的最优动作，1表示在相应的方向上最优的

    optimal_policy = np.zeros((WORLD_SIZE, WORLD_SIZE, len(ACTIONS)))

    episode = 0

    while True:

        episode = episode + 1

        # keep iteration until convergence

        new_value = np.zeros_like(value)

        for i in range(WORLD_SIZE):

            for j in range(WORLD_SIZE):

                # 保存当前格子所有action下的state value

                action_values = []

                for action in ACTIONS:

                    (next_i, next_j), reward = step([i, j], action)

                    # 缓存动作值函数 q(s,a) = r + γ*v(s')

                    action_values.append(reward + DISCOUNT * value[next_i, next_j])

                # 根据贝尔曼最优方程,找出最大的动作值函数 q(s,a) 进行更新

                new_value[i, j] = np.max(action_values)

                # optimal_policy[i, j] = get_optimal_actions(action_values)

        delta  = np.sum(np.abs(new_value - value))

        #迭代终止条件: delta小于1e-4

        if delta  < 1e-4:

            draw_image(np.round(new_value, decimals=2))

            plt.title('$v_{*}$')

            plt.show()

            plt.close()

            break

        # 观察每一轮次状态价值函数及其delta的变化情况

        print(f"第{episode}轮-delta：{np.round(delta ,decimals=5)}:\n{np.round(new_value,decimals=2)}")

        value = new_value
def plot_his(history, title):

    index, delta  = history.keys(), history.values()

    plt.plot(index, delta )

    plt.title(title)

    plt.xlabel("episode")

    plt.ylabel("delta ")

    if len(history) != 1:

        plt.legend(["grid_world_value_function", "grid_world_value_function_in_place"])

plt.show()