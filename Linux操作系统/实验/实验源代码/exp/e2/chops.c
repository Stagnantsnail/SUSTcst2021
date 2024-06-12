#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>

#define N 5

sem_t chopsticks[N];

void *philosopher(void *arg) {
    int philo_id = *(int *)arg;
    int left_chopstick = philo_id;
    int right_chopstick = (philo_id + 1) % N;

    while (1) {
        // 思考
        printf("Philosopher %d is thinking\n", philo_id);

        // 拿起左边的筷子
        sem_wait(&chopsticks[left_chopstick]);
        printf("Philosopher %d picks up left chopstick %d\n", philo_id, left_chopstick);

        // 拿起右边的筷子
        sem_wait(&chopsticks[right_chopstick]);
        printf("Philosopher %d picks up right chopstick %d\n", philo_id, right_chopstick);

        // 就餐
        printf("Philosopher %d is eating\n", philo_id);

        // 放下左边的筷子
        sem_post(&chopsticks[left_chopstick]);
        printf("Philosopher %d puts down left chopstick %d\n", philo_id, left_chopstick);

        // 放下右边的筷子
        sem_post(&chopsticks[right_chopstick]);
        printf("Philosopher %d puts down right chopstick %d\n", philo_id, right_chopstick);
    }
}

int main() {
    // 初始化信号量
    for (int i = 0; i < N; i++) {
        sem_init(&chopsticks[i], 0, 1);
    }

    // 创建哲学家线程
    pthread_t philosopher_threads[N];
    int philosopher_ids[N];
    for (int i = 0; i < N; i++) {
        philosopher_ids[i] = i;
        pthread_create(&philosopher_threads[i], NULL, philosopher, &philosopher_ids[i]);
    }

    // 主线程等待子线程结束
    for (int i = 0; i < N; i++) {
        pthread_join(philosopher_threads[i], NULL);
    }

    // 销毁信号量
    for (int i = 0; i < N; i++) {
        sem_destroy(&chopsticks[i]);
    }

    return 0;
}
