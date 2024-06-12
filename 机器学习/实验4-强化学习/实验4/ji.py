import numpy as np
import matplotlib.pyplot as plt

# 定义格子世界的大小
WORLD_SIZE = 5

# 定义起点和终点位置
START_POS = [0, 0]
END_POS = [WORLD_SIZE-1, WORLD_SIZE-1]

# 定义动作集
ACTIONS = ['up', 'down', 'left', 'right']

# 设置折扣因子
DISCOUNT = 0.9

# 设置学习率
LEARNING_RATE = 0.1

# 设置探索率
EPSILON = 0.1

# 初始化Q值表
Q_values = np.zeros((WORLD_SIZE, WORLD_SIZE, len(ACTIONS)))

# 定义状态转移函数
def step(state, action):
    x, y = state
    if action == 'up':
        next_state = [max(x-1, 0), y]
    elif action == 'down':
        next_state = [min(x+1, WORLD_SIZE-1), y]
    elif action == 'left':
        next_state = [x, max(y-1, 0)]
    else:
        next_state = [x, min(y+1, WORLD_SIZE-1)]
    if next_state == END_POS:
        reward = 1.0
    else:
        reward = 0.0
    return next_state, reward

# Q-learning算法
def q_learning(episodes=10000):
    q_values_history = []
    policy_history = []
    
    for episode in range(episodes):
        state = START_POS
        episode_q_values = np.copy(Q_values)
        episode_policy = np.zeros((WORLD_SIZE, WORLD_SIZE), dtype=str)
        
        while state != END_POS:
            # 选择动作
            if np.random.random() < EPSILON:
                action = np.random.choice(ACTIONS)
            else:
                action = ACTIONS[np.argmax(Q_values[state[0], state[1]])]
            
            # 执行动作并获得奖励
            next_state, reward = step(state, action)
            
            # 更新Q值
            Q_values[state[0], state[1], ACTIONS.index(action)] += LEARNING_RATE * (reward + DISCOUNT * np.max(Q_values[next_state[0], next_state[1]]) - Q_values[state[0], state[1], ACTIONS.index(action)])
            
            # 更新状态
            state = next_state
        
        q_values_history.append(episode_q_values)
        
        for i in range(WORLD_SIZE):
            for j in range(WORLD_SIZE):
                best_action = np.argmax(Q_values[i, j])
                episode_policy[i, j] = ACTIONS[best_action]
                
        policy_history.append(episode_policy)
    
    return Q_values, q_values_history, policy_history

# 执行Q-learning算法
optimal_Q_values, q_values_history, policy_history = q_learning()

# 绘制状态值的逼近曲线
def plot_q_values(q_values_history):
    plt.figure(figsize=(12, 8))
    for state in [(0, 0), (2, 2), (4, 4)]:
        state_values = [np.max(q_values[state[0], state[1]]) for q_values in q_values_history]
        plt.plot(state_values, label=f"State {state}")
    plt.xlabel("Episode")
    plt.ylabel("State Value")
    plt.title("State Value Approximation Over Time")
    plt.legend()
    plt.show()

# 绘制策略改进曲线
def plot_policy(policy_history):
    fig, axs = plt.subplots(1, len(policy_history) // 1000, figsize=(15, 15))
    for i, ax in enumerate(axs):
        policy = policy_history[i * 1000]
        ax.matshow(policy != ' ', cmap="coolwarm")
        for x in range(WORLD_SIZE):
            for y in range(WORLD_SIZE):
                ax.text(y, x, policy[x, y], va='center', ha='center')
        ax.set_title(f"Episode {i * 1000}")
        ax.axis('off')
    plt.show()

# 绘制图像
plot_q_values(q_values_history)
plot_policy(policy_history)
