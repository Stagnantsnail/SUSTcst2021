import re

# 定义单词种别码
关键字 = 1
标识符 = 2
常数 = 3
运算符 = 4
分隔符 = 5

# 定义关键字列表
keywords = ["main", "if", "int", "for", "while", "do", "return", "break", "continue"]

# 定义识别规则
operators = r'[+\-*/=><!&|%]'
delimiters = r'[,\;{}\(\)]'
constants = r'\b\d+\b'

# 主函数
def main():
    program = "int main() { int a = 10; int b = 20; int sum = a + b; printf('The sum is: %d', sum); return 0; }"
    tokens = tokenize(program)
    print("进行词法分析器输出结果：")
    for token in tokens:
        print(token)

# 将源程序字符串分解为单词序列
def tokenize(program):
    tokens = []
    index = 0
    while index < len(program):
        if program[index].isspace():
            index += 1
            continue
        elif re.match(operators, program[index]):
            tokens.append(("运算符", program[index]))
            index += 1
        elif re.match(delimiters, program[index]):
            tokens.append(("分隔符", program[index]))
            index += 1
        elif re.match(constants, program[index:]):
            match = re.match(constants, program[index:])
            tokens.append(("常数", match.group()))
            index += len(match.group())
        else:
            word = ''
            while index < len(program) and not program[index].isspace() and not re.match(operators, program[index]) and not re.match(delimiters, program[index]):
                word += program[index]
                index += 1
            if word in keywords:
                tokens.append(("关键字", word))
            else:
                tokens.append(("标识符", word))
    return tokens

if __name__ == "__main__":
    main()
