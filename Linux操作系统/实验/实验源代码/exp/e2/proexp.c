#include <stdio.h>
#include <stdlib.h>
#include <sys/types.h>
#include <unistd.h>
#include <sys/wait.h>

void createProcess() {
    pid_t p1, p2;

    // 创建第一个子进程
    if ((p1 = fork()) == -1) {
        perror("Fork failed");
        exit(EXIT_FAILURE);
    }

    // 父进程和子进程都会执行以下代码
    printf("Parent: Current Process ID: %d\n", getpid());

    // 子进程
    if (p1 == 0) {
        printf("Child1: Current Process ID: %d, Parent Process ID: %d\n", getpid(), getppid());
        exit(EXIT_SUCCESS);  // 子进程结束
    }

    // 创建第二个子进程
    if ((p2 = fork()) == -1) {
        perror("Fork failed");
        exit(EXIT_FAILURE);
    }

    // 父进程和子进程都会执行以下代码
    printf("Parent: Current Process ID: %d\n", getpid());

    // 子进程
    if (p2 == 0) {
        printf("Child2: Current Process ID: %d, Parent Process ID: %d\n", getpid(), getppid());
        exit(EXIT_SUCCESS);  // 子进程结束
    }

    // 等待两个子进程结束
    wait(NULL);
    wait(NULL);

    printf("Parent: All child processes have terminated.\n");
}

void processControl() {
    pid_t p;
    int i;

    for (i = 0; i < 5; ++i) {
        if ((p = fork()) == -1) {
            perror("Fork failed");
            exit(EXIT_FAILURE);
        }

        // 父子进程都会执行以下代码
        printf("Process %d: Current Process ID: %d\n", i + 1, getpid());

        // 子进程
        if (p == 0) {
            printf("Process %d: Child Process ID: %d\n", i + 1, getpid());
            exit(EXIT_SUCCESS);
        }
    }

    // 等待所有子进程结束
    for (i = 0; i < 5; ++i) {
        wait(NULL);
    }

    printf("Parent: All child processes have terminated.\n");
}

int main() {
    printf("=== Experiment 1: Process Creation ===\n");
    createProcess();

    printf("\n=== Experiment 2: Process Control ===\n");
    processControl();

    return 0;
}
