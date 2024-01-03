#include <stdio.h>
#include <pthread.h>
#include <semaphore.h>

sem_t mutex, wrt;
int read_count = 0;

void *reader(void *arg) {
    while (1) {
        sem_wait(&mutex);
        read_count++;
        if (read_count == 1) {
            sem_wait(&wrt);
        }
        sem_post(&mutex);

        // 读操作
        printf("Reader is reading\n");

        sem_wait(&mutex);
        read_count--;
        if (read_count == 0) {
            sem_post(&wrt);
        }
        sem_post(&mutex);

        // 停顿一段时间表示读操作
    }
}

void *writer(void *arg) {
    while (1) {
        sem_wait(&wrt);

        // 写操作
        printf("Writer is writing\n");

        sem_post(&wrt);

        // 停顿一段时间表示写操作
    }
}

int main() {
    // 初始化信号量
    sem_init(&mutex, 0, 1);
    sem_init(&wrt, 0, 1);

    // 创建读者和写者线程
    pthread_t reader_thread, writer_thread;
    pthread_create(&reader_thread, NULL, reader, NULL);
    pthread_create(&writer_thread, NULL, writer, NULL);

    // 主线程等待子线程结束
    pthread_join(reader_thread, NULL);
    pthread_join(writer_thread, NULL);

    // 销毁信号量
    sem_destroy(&mutex);
    sem_destroy(&wrt);

    return 0;
}

