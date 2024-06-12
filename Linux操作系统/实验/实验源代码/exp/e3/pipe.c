#include <stdio.h>
#include <stdlib.h>
#include <unistd.h>
#include <sys/wait.h>

int main() {
    int pipe_fd[2];
    pid_t child1, child2;

    // 创建管道
    if (pipe(pipe_fd) == -1) {
        perror("Pipe creation failed");
        exit(EXIT_FAILURE);
    }

    // 创建子进程1
    if ((child1 = fork()) == -1) {
        perror("Fork 1 failed");
        exit(EXIT_FAILURE);
    }

    if (child1 == 0) {  // 子进程1
        close(pipe_fd[0]); // 关闭读端

        // 写入消息
        write(pipe_fd[1], "Child 1 is sending a message!\n", 30);

        close(pipe_fd[1]); // 关闭写端
        exit(EXIT_SUCCESS);
    } else { // 父进程
        // 等待子进程1写入消息
        waitpid(child1, NULL, 0);

        // 创建子进程2
        if ((child2 = fork()) == -1) {
            perror("Fork 2 failed");
            exit(EXIT_FAILURE);
        }

        if (child2 == 0) { // 子进程2
            close(pipe_fd[0]); // 关闭读端

            // 写入消息
            write(pipe_fd[1], "Child 2 is sending a message!\n", 30);

            close(pipe_fd[1]); // 关闭写端
            exit(EXIT_SUCCESS);
        } else { // 父进程
            // 等待子进程2写入消息
            waitpid(child2, NULL, 0);

            close(pipe_fd[1]); // 关闭写端

            // 读取子进程1的消息
            char buffer1[30];
            read(pipe_fd[0], buffer1, 30);
            printf("%s", buffer1);

            // 睡眠一段时间，确保父进程先接收子进程P1的消息
            sleep(1);

            // 读取子进程2的消息
            char buffer2[30];
            read(pipe_fd[0], buffer2, 30);
            printf("%s", buffer2);

            close(pipe_fd[0]); // 关闭读端
        }
    }

    return 0;
}

