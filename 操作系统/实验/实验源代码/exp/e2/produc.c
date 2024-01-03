#include <stdio.h>
#include <stdlib.h>
#include <sys/types.h>
#include <unistd.h>
#include <sys/wait.h>
#include <pthread.h>
#include <semaphore.h>

#define BUFFER_SIZE 5

int buffer[BUFFER_SIZE];
int in = 0, out = 0;

sem_t mutex, empty, full;

void produce_item() {
    // 模拟生产一个产品
    printf("Producing item\n");
}

void consume_item(int item) {
    // 模拟消费一个产品
    printf("Consuming item\n");
}

void *producer(void *arg) {
    int item;
    while (1) {
        produce_item();  // 生成一个产品
        sem_wait(&empty);
        sem_wait(&mutex);

        // 放入缓冲区
        // buffer[in] = item; // 假设 produce_item() 已经修改了共享变量
        in = (in + 1) % BUFFER_SIZE;

        sem_post(&mutex);
        sem_post(&full);
    }
}

void *consumer(void *arg) {
    int item;
    while (1) {
        sem_wait(&full);
        sem_wait(&mutex);

        // 从缓冲区取出产品
        // item = buffer[out]; // 假设 consume_item() 需要一个参数
        out = (out + 1) % BUFFER_SIZE;

        sem_post(&mutex);
        sem_post(&empty);

        consume_item(item);  // 消费产品
    }
}

int main() {
    // 初始化信号量
    sem_init(&mutex, 0, 1);
    sem_init(&empty, 0, BUFFER_SIZE);
    sem_init(&full, 0, 0);

    // 创建生产者和消费者线程
    pthread_t producer_thread, consumer_thread;
    pthread_create(&producer_thread, NULL, producer, NULL);
    pthread_create(&consumer_thread, NULL, consumer, NULL);

    // 主线程等待子线程结束
    pthread_join(producer_thread, NULL);
    pthread_join(consumer_thread, NULL);

    // 销毁信号量
    sem_destroy(&mutex);
    sem_destroy(&empty);
    sem_destroy(&full);

    return 0;
}

