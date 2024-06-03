class OperatorStack:
    def __init__(self):
        self.stack = []

    def push(self, operator):
        self.stack.append(operator)

    def pop(self):
        if not self.is_empty():
            return self.stack.pop()
        else:
            return None

    def top(self):
        if not self.is_empty():
            return self.stack[-1]
        else:
            return None

    def is_empty(self):
        return len(self.stack) == 0

    def precedence(self, operator):
        precedence = {'+': 1, '-': 1, '*': 2, '/': 2, '#': 0}
        return precedence.get(operator, 0)


def infix_to_postfix(expression):
    postfix = []
    operator_stack = OperatorStack()
    expression += '#'  # 添加结束符号
    i = 0
    while i < len(expression):
        char = expression[i]
        if char.isdigit():
            # 数字直接输出
            num_str = ''
            while i < len(expression) and expression[i].isdigit():
                num_str += expression[i]
                i += 1
            postfix.append(num_str)
        else:
            # 是运算符，比较优先级
            if operator_stack.is_empty() or operator_stack.precedence(char) > operator_stack.precedence(operator_stack.top()):
                operator_stack.push(char)
                i += 1
            else:
                top_operator = operator_stack.pop()
                postfix.append(top_operator)
    return postfix


# 用户输入中缀表达式
expression = input("请输入中缀表达式（以#结尾）：")
postfix = infix_to_postfix(expression)
print("中缀表达式:", expression)
print("逆波兰表达式:", ' '.join(postfix))
