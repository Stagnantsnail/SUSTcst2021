#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>

#define BUFFER_SIZE 5

sem_t mutex, empty, full;

int buffer[BUFFER_SIZE];
int in = 0, out = 0;

void produce_orange() {
    // 模拟生产橙子的操作
    printf("Producing orange\n");
}

void produce_apple() {
    // 模拟生产苹果的操作
    printf("Producing apple\n");
}

void consume_orange() {
    // 模拟消费橙子的操作
    printf("Consuming orange\n");
}

void consume_apple() {
    // 模拟消费苹果的操作
    printf("Consuming apple\n");
}

void *producer(void *arg) {
    while (1) {
        // 生产橙子
        produce_orange();

        sem_wait(&empty);
        sem_wait(&mutex);

        // 放入缓冲区
        buffer[in] = 1; // 1 表示橙子
        in = (in + 1) % BUFFER_SIZE;

        sem_post(&mutex);
        sem_post(&full);

        // 停顿一段时间表示生产操作
    }
}

void *consumer_orange(void *arg) {
    while (1) {
        sem_wait(&full);
        sem_wait(&mutex);

        // 从缓冲区取出橙子
        int item = buffer[out];
        out = (out + 1) % BUFFER_SIZE;

        sem_post(&mutex);
        sem_post(&empty);

        // 消费橙子
        consume_orange();

        // 停顿一段时间表示消费操作
    }
}

void *consumer_apple(void *arg) {
    while (1) {
        sem_wait(&full);
        sem_wait(&mutex);

        // 从缓冲区取出苹果
        int item = buffer[out];
        out = (out + 1) % BUFFER_SIZE;

        sem_post(&mutex);
        sem_post(&empty);

        // 消费苹果
        consume_apple();

        // 停顿一段时间表示消费操作
    }
}

int main() {
    // 初始化信号量
    sem_init(&mutex, 0, 1);
    sem_init(&empty, 0, BUFFER_SIZE);
    sem_init(&full, 0, 0);

    // 创建生产者和消费者线程
    pthread_t producer_thread, consumer_orange_thread, consumer_apple_thread;
    pthread_create(&producer_thread, NULL, producer, NULL);
    pthread_create(&consumer_orange_thread, NULL, consumer_orange, NULL);
    pthread_create(&consumer_apple_thread, NULL, consumer_apple, NULL);

    // 主线程等待子线程结束
    pthread_join(producer_thread, NULL);
    pthread_join(consumer_orange_thread, NULL);
    pthread_join(consumer_apple_thread, NULL);

    // 销毁信号量
    sem_destroy(&mutex);
    sem_destroy(&empty);
    sem_destroy(&full);

    return 0;
}
