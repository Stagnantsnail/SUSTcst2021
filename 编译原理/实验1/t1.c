#include <stdio.h>
#include <ctype.h>
#include <string.h>

// 定义单词种别码
#define KEYWORD 1
#define IDENTIFIER 2
#define CONSTANT 3
#define OPERATOR 4
#define DELIMITER 5

// 关键字列表
char *keywords[] = {"main", "if", "int", "for", "while", "do", "return", "break", "continue"};

// 函数声明
int isKeyword(char *word);
int isOperator(char ch);
int isDelimiter(char ch);

// 主函数
int main() {
    char program[] = "main() {\nint a,b;\na = 10;\nb = a + 20;\n}";
    char word[50];
    int i = 0;

    printf("词法分析结果：\n");

    while (program[i] != '\0') {
        int j = 0;
        char ch = program[i];

        // 跳过空白字符
        if (isspace(ch)) {
            i++;
            continue;
        }

        // 判断是否为运算符
        if (isOperator(ch)) {
            printf("运算符: %c\n", ch);
            i++;
            continue;
        }

        // 判断是否为分隔符
        if (isDelimiter(ch)) {
            printf("分隔符: %c\n", ch);
            i++;
            continue;
        }

        // 识别标识符或关键字
        while (!isspace(ch) && !isOperator(ch) && !isDelimiter(ch) && ch != '\0') {
            word[j++] = ch;
            i++;
            ch = program[i];
        }
        word[j] = '\0';

        if (isKeyword(word)) {
            printf("关键字: %s\n", word);
        } else {
            printf("标识符: %s\n", word);
        }
    }

    return 0;
}

// 函数定义

// 判断是否为关键字
int isKeyword(char *word) {
    int i;
    for (i = 0; i < sizeof(keywords) / sizeof(keywords[0]); i++) {
        if (strcmp(word, keywords[i]) == 0) {
            return 1;
        }
    }
    return 0;
}

// 判断是否为运算符
int isOperator(char ch) {
    char operators[] = {'+', '-', '*', '/', '=', '>', '<', '!', '&', '|', '%'};
    int i;
    for (i = 0; i < sizeof(operators) / sizeof(operators[0]); i++) {
        if (ch == operators[i]) {
            return 1;
        }
    }
    return 0;
}

// 判断是否为分隔符
int isDelimiter(char ch) {
    char delimiters[] = {',', ';', '{', '}', '(', ')'};
    int i;
    for (i = 0; i < sizeof(delimiters) / sizeof(delimiters[0]); i++) {
        if (ch == delimiters[i]) {
            return 1;
        }
    }
    return 0;
}
