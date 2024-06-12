#include <stdio.h>
#include <string.h>
#include <stdlib.h>

#define MAX_COMMAND_LENGTH 100
#define MAX_ARG_LENGTH 50

void clearBuffer() {
    int c;
    while ((c = getchar()) != '\n' && c != EOF);
}

int main() {
    char cmd[MAX_COMMAND_LENGTH];
    char arg1[MAX_ARG_LENGTH];
    char arg2[MAX_ARG_LENGTH];

    while (1) {
        printf("Please input command: ");
        scanf("%s", cmd);

        // 处理输入为end的情况
        if (strcmp(cmd, "end") == 0) {
            printf("Goodbye!\n");
            break;
        }

        // 处理其他命令
        if (strcmp(cmd, "dir") == 0) {
            // dir命令
            printf("Listing current directory.\n");
            system("ls");  // 在Linux/macOS上使用ls，在Windows上使用dir
        } else if (strcmp(cmd, "cop") == 0) {
            // cop命令
            scanf("%s %s", arg1, arg2);
            printf("Copying file %s to %s.\n", arg1, arg2);
            // 在这里添加拷贝文件的逻辑，可以使用系统调用或库函数
        } else if (strcmp(cmd, "era") == 0) {
            // era命令
            scanf("%s", arg1);
            printf("Deleting file %s.\n", arg1);
            // 在这里添加删除文件的逻辑，可以使用系统调用或库函数
        } else if (strcmp(cmd, "disp") == 0) {
            // disp命令
            clearBuffer(); // 清除输入缓冲区
            printf("Please input string: ");
            fgets(arg1, MAX_ARG_LENGTH, stdin);
            arg1[strcspn(arg1, "\n")] = '\0';  // 去除换行符
            printf("Displaying string: %s\n", arg1);
        } else {
            // 无效命令
            printf("Invalid command: %s\n", cmd);
        }
    }

    return 0;
}

