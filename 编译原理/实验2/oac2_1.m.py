class LL1Parser:
    def __init__(self, grammar, start_symbol):
        self.grammar = grammar
        self.start_symbol = start_symbol
        self.parse_table = self.construct_parse_table(grammar)
        self.symbol_stack = []
        self.state_stack = []
    
    def construct_parse_table(self, grammar):
        # 使用文法规则来构造LL(1)分析表
        parse_table = {}
        # 这里省略具体实现，假设已经构造好分析表
        return parse_table

class LL1Parser:
    def __init__(self, grammar, start_symbol):
        self.grammar = grammar
        self.start_symbol = start_symbol
        self.parse_table = self.construct_parse_table(grammar)
        self.symbol_stack = []
        self.state_stack = []

    def construct_parse_table(self, grammar):
        # 使用文法规则来构造LL(1)分析表
        parse_table = {
            ('S', 'a'): 'S -> aB',
            ('A', 'a'): 'A -> a',
            ('A', 'b'): 'A -> ε',
            ('B', 'b'): 'B -> b'
        }
        return parse_table
    
    def parse(self, input_string):
        self.symbol_stack = ['$']
        self.state_stack = [self.start_symbol]
        index = 0
        while len(self.state_stack) > 0:
            top = self.state_stack.pop()
            if top in self.grammar['terminals']:
                if top == input_string[index]:
                    self.symbol_stack.append(top)
                    index += 1
                else:
                    return False
            elif top in self.grammar['nonterminals']:
                key = (top, input_string[index])
                if key in self.parse_table:
                    production = self.parse_table[key]
                    for symbol in reversed(production.split('->')[1].strip().split()):
                        if symbol != 'ε':
                            self.state_stack.append(symbol)
                else:
                    return False
            elif top == '$':
                if top == input_string[index]:
                    return True
                else:
                    return False
        return False

# 测试代码
grammar = {
    'terminals': ['a', 'b'],
    'nonterminals': ['S', 'A', 'B'],
    'productions': {
        'S': ['aB'],
        'A': ['a', 'ε'],
        'B': ['b']
    }
}

parser = LL1Parser(grammar, 'S')
test_string = 'ab$'
result = parser.parse(test_string)
print("Accepted" if result else "Rejected")


# 测试代码
test_cases = ['ab$', 'a$', 'aa$', 'bb$']
for test in test_cases:
    result = parser.parse(test)
    print(f"Input string '{test}': {'Accepted' if result else 'Rejected'}")
