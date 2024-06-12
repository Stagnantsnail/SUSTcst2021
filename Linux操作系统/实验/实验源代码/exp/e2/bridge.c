#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>

#define MAX_PEOPLE 5

sem_t bridge_mutex, on_bridge;
int people_on_bridge = 0;

void cross_bridge() {
    // 模拟通过独木桥的操作
    printf("Crossing the bridge\n");
}

void *person(void *arg) {
    int id = *(int *)arg;
    while (1) {
        sem_wait(&bridge_mutex);
        if (people_on_bridge < MAX_PEOPLE) {
            people_on_bridge++;
            if (people_on_bridge == 1) {
                sem_wait(&on_bridge);
            }
            sem_post(&bridge_mutex);

            // 通过独木桥
            cross_bridge();

            sem_wait(&bridge_mutex);
            people_on_bridge--;
            if (people_on_bridge == 0) {
                sem_post(&on_bridge);
            }
            sem_post(&bridge_mutex);

            // 停顿一段时间表示通过独木桥的操作
        } else {
            sem_post(&bridge_mutex);
            // 如果独木桥上已经有足够多的人，等待一段时间再尝试过桥
        }
    }
}

int main() {
    // 初始化信号量
    sem_init(&bridge_mutex, 0, 1);
    sem_init(&on_bridge, 0, 1);

    // 创建人物线程
    pthread_t people_threads[MAX_PEOPLE];
    int people_ids[MAX_PEOPLE];
    for (int i = 0; i < MAX_PEOPLE; i++) {
        people_ids[i] = i;
        pthread_create(&people_threads[i], NULL, person, &people_ids[i]);
    }

    // 主线程等待人物线程结束
    for (int i = 0; i < MAX_PEOPLE; i++) {
        pthread_join(people_threads[i], NULL);
    }

    // 销毁信号量
    sem_destroy(&bridge_mutex);
    sem_destroy(&on_bridge);

    return 0;
}
