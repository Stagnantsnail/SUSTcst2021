import re
from collections import defaultdict, deque

# 解析文法函数
def parse_grammar(rules):
    grammar = {'terminals': set(), 'nonterminals': set(), 'productions': defaultdict(list)}
    for rule in rules:
        head, bodies = rule.split('->')
        head = head.strip()
        grammar['nonterminals'].add(head)
        for body in bodies.split('|'):
            body = body.strip().split()
            grammar['productions'][head].append(body)
            for symbol in body:
                if not symbol.isupper() and symbol != 'ε':
                    grammar['terminals'].add(symbol)
                elif symbol == 'ε':
                    grammar['terminals'].add(symbol)
                else:
                    grammar['nonterminals'].add(symbol)
    return grammar

# 计算FIRST集合函数
def compute_first_sets(grammar):
    first = {nonterm: set() for nonterm in grammar['nonterminals']}
    first.update((term, {term}) for term in grammar['terminals'])  # 初始化终结符的FIRST集合
    
    def first_of(symbol):
        if symbol in grammar['terminals']:
            return {symbol}
        if symbol == 'ε':
            return {'ε'}
        if first[symbol]:  # 如果已经计算过，直接返回
            return first[symbol]
        result = set()
        for production in grammar['productions'][symbol]:
            for sym in production:
                result |= first_of(sym) - {'ε'}
                if 'ε' not in first_of(sym):
                    break
            else:
                result.add('ε')
        first[symbol] = result
        return result
    
    for nonterm in grammar['nonterminals']:
        first_of(nonterm)
    
    return first

# 计算FOLLOW集合函数
def compute_follow_sets(grammar, first):
    follow = {nonterm: set() for nonterm in grammar['nonterminals']}
    start_symbol = next(iter(grammar['nonterminals']))
    follow[start_symbol].add('$')  # 假设第一个非终结符是开始符号
    
    def follow_of(nonterm):
        for head, productions in grammar['productions'].items():
            for production in productions:
                if nonterm in production:
                    following = production[production.index(nonterm) + 1:]
                    if following:
                        follow[nonterm] |= first_of_string(following, first) - {'ε'}
                    if not following or 'ε' in first_of_string(following, first):
                        follow[nonterm] |= follow[head]
        return follow[nonterm]
    
    def first_of_string(symbols, first):
        result = set()
        for symbol in symbols:
            result |= first[symbol] - {'ε'}
            if 'ε' not in first[symbol]:
                break
        else:
            result.add('ε')
        return result
    
    for nonterm in grammar['nonterminals']:
        follow_of(nonterm)
    
    return follow

# 构造LL(1)分析表函数
def construct_parse_table(grammar, first, follow):
    parse_table = {nonterm: {} for nonterm in grammar['nonterminals']}
    for nonterm in grammar['nonterminals']:
        for production in grammar['productions'][nonterm]:
            first_set = first_of_string(production, first)
            for terminal in first_set - {'ε'}:
                if terminal in parse_table[nonterm]:
                    raise ValueError(f"Grammar is not LL(1), conflict at {nonterm}, {terminal}")
                parse_table[nonterm][terminal] = production
            if 'ε' in first_set:
                for terminal in follow[nonterm]:
                    if terminal in parse_table[nonterm]:
                        raise ValueError(f"Grammar is not LL(1), conflict at {nonterm}, {terminal}")
                    parse_table[nonterm][terminal] = production
    return parse_table

# 计算符号串的FIRST集合函数
def first_of_string(symbols, first):
    result = set()
    for symbol in symbols:
        result |= first[symbol] - {'ε'}
        if 'ε' not in first[symbol]:
            break
    else:
        result.add('ε')
    return result

# 语法分析器
class LL1Parser:
    def __init__(self, grammar, parse_table):
        self.grammar = grammar
        self.parse_table = parse_table
        self.symbol_stack = []
        self.input_string = []
    
    def parse(self, input_string):
        self.symbol_stack = ['$']
        self.symbol_stack.append(next(iter(self.grammar['nonterminals'])))  # 起始符号入栈
        self.input_string = input_string.split() + ['$']
        
        index = 0
        while len(self.symbol_stack) > 0:
            top = self.symbol_stack[-1]
            current_input = self.input_string[index]
            
            if top in self.grammar['terminals'] or top == '$':
                if top == current_input:
                    self.symbol_stack.pop()
                    index += 1
                else:
                    return "Error: Invalid input! Input string is not accepted."
            else:
                if current_input in self.parse_table[top]:
                    self.symbol_stack.pop()
                    production = self.parse_table[top][current_input]
                    if production != ['ε']:
                        self.symbol_stack.extend(reversed(production))
                else:
                    return "Error: Invalid input! Input string is not accepted."
        
        if index == len(self.input_string) - 1:
            return "Input string is accepted."
        else:
            return "Error: Invalid input! Input string is not accepted."

# 示例输入文法
rules = [
    "E -> T X",
    "X -> + T X | ε",
    "T -> F Y",
    "Y -> * F Y | ε",
    "F -> ( E ) | id"
]

grammar = parse_grammar(rules)
first = compute_first_sets(grammar)
follow = compute_follow_sets(grammar, first)
parse_table = construct_parse_table(grammar, first, follow)

# 格式化并输出LL(1)分析表
def format_parse_table(parse_table):
    formatted_table = "LL(1) 分析表:\n"
    headers = sorted({term for transitions in parse_table.values() for term in transitions})
    formatted_table += "非 | " + " | ".join(headers) + "\n"
    formatted_table += "-" * (13 + 4 * len(headers)) + "\n"
    for nonterm, transitions in parse_table.items():
        row = [nonterm] + [" ".join(transitions.get(term, [])) for term in headers]
        formatted_table += " | ".join(row) + "\n"
    return formatted_table

formatted_table = format_parse_table(parse_table)
print(formatted_table)

# 测试语法分析器
parser = LL1Parser(grammar, parse_table)

test_cases = [
    "id + id * id",
    "id * id + id",
    "( id + id ) * id",
    "( id * id ) + id",
    "id + ( id * id )",
    "( id + id * id",
    "id + + id",
    "( id + id ) *"
]

for i, test in enumerate(test_cases):
    result = parser.parse(test)
    print(f"Test case {i+1}: {result}")
