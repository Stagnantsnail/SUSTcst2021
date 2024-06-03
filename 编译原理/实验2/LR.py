from collections import defaultdict

def parse_grammar(rules):
    grammar = {'terminals': set(), 'nonterminals': set(), 'productions': defaultdict(list)}
    for rule in rules:
        head, bodies = rule.split('->')
        head = head.strip()
        grammar['nonterminals'].add(head)
        for body in bodies.split('|'):
            body = tuple(body.strip().split())  # 使用元组替代列表
            grammar['productions'][head].append(body)
            for symbol in body:
                if not symbol.isupper() and symbol != 'ε':
                    grammar['terminals'].add(symbol)
                elif symbol == 'ε':
                    grammar['terminals'].add(symbol)
                else:
                    grammar['nonterminals'].add(symbol)
    grammar['terminals'].add('$')  # 添加输入终止符
    return grammar

def closure(items, grammar):
    closure_set = set(items)
    while True:
        new_items = set(closure_set)
        for head, body, dot_pos in closure_set:
            if dot_pos < len(body):
                symbol = body[dot_pos]
                if symbol in grammar['nonterminals']:
                    for production in grammar['productions'][symbol]:
                        new_items.add((symbol, production, 0))
        if new_items == closure_set:
            break
        closure_set = new_items
    return closure_set

def goto(items, symbol, grammar):
    new_items = set()
    for head, body, dot_pos in items:
        if dot_pos < len(body) and body[dot_pos] == symbol:
            new_items.add((head, body, dot_pos + 1))
    return closure(new_items, grammar)

def items(grammar):
    initial_item = ('S\'', (next(iter(grammar['nonterminals'])),), 0)
    grammar['productions']['S\''] = [(next(iter(grammar['nonterminals'])),)]
    C = [closure({initial_item}, grammar)]
    while True:
        new_C = list(C)  # 将项集族转换为列表
        for I in C:
            for X in grammar['terminals'] | grammar['nonterminals']:
                goto_I_X = goto(I, X, grammar)
                if goto_I_X and goto_I_X not in C:
                    new_C.append(goto_I_X)
        if new_C == C:
            break
        C = new_C
    return C

def construct_lr0_parse_table(grammar, C):
    parse_table = {'action': defaultdict(dict), 'goto': defaultdict(dict)}
    state_map = {tuple(sorted(I)): idx for idx, I in enumerate(C)}  # 使用元组替代集合，以确保可哈希性
    for I in C:
        i = state_map[tuple(sorted(I))]
        for head, body, dot_pos in I:
            if dot_pos < len(body):
                symbol = body[dot_pos]
                goto_I = goto(I, symbol, grammar)
                if symbol in grammar['terminals']:
                    parse_table['action'][i][symbol] = ('s', state_map[tuple(sorted(goto_I))])
                else:
                    parse_table['goto'][i][symbol] = state_map[tuple(sorted(goto_I))]
            else:
                if head == 'S\'' and body == (next(iter(grammar['nonterminals'])),):
                    parse_table['action'][i]['$'] = ('acc',)
                else:
                    for terminal in grammar['terminals']:
                        parse_table['action'][i][terminal] = ('r', head, len(body))
    return parse_table

class LRParser:
    def __init__(self, grammar, parse_table):
        self.grammar = grammar
        self.parse_table = parse_table
        self.symbol_stack = []
        self.state_stack = []

    def parse(self, input_string):
        self.symbol_stack = ['$']
        self.state_stack = [0]
        input_tokens = input_string.split() + ['$']
        index = 0
        
        while True:
            state = self.state_stack[-1]
            current_input = input_tokens[index]
            action = self.parse_table['action'][state].get(current_input)

            if action is None:
                return "Error: Invalid input! Input string is not accepted."

            if action[0] == 's':
                self.symbol_stack.append(current_input)
                self.state_stack.append(action[1])
                index += 1
            elif action[0] == 'r':
                head, length = action[1], action[2]
                for _ in range(length):
                    self.symbol_stack.pop()
                    self.state_stack.pop()
                self.symbol_stack.append(head)
                self.state_stack.append(self.parse_table['goto'][self.state_stack[-1]][head])
            elif action[0] == 'acc':
                return "Input string is accepted."
            else:
                return "Error: Invalid input! Input string is not accepted."

# 示例输入文法
rules = [
    "E -> E + T",
    "E -> T",
    "T -> T * F",
    "T -> F",
    "F -> ( E )",
    "F -> id"
]

grammar = parse_grammar(rules)
C = items(grammar)
parse_table = construct_lr0_parse_table(grammar, C)

# 格式化并输出LR(0)分析表
def format_lr0_parse_table(parse_table):
    formatted_table = "LR(0) 分析表:\n"
    headers = sorted({term for state_actions in parse_table['action'].values() for term in state_actions})
    formatted_table += "State | " + " | ".join(headers) + " | " + " | ".join(sorted(parse_table['goto'][0].keys())) + "\n"
    formatted_table += "-" * (6 + 4 * (len(headers) + len(parse_table['goto'][0].keys()))) + "\n"
    for state, actions in parse_table['action'].items():
        row = [str(state)]
        for term, action in actions.items():
            if action:
                if len(action) > 1:
                    row.append(f"{action[0]}{action[1]}")
                else:
                    row.append(action[0])
            else:
                row.append('')
        row += [str(parse_table['goto'][state].get(nonterm, "")) for nonterm in sorted(parse_table['goto'][0].keys())]
        formatted_table += " | ".join(row) + "\n"
    return formatted_table


formatted_table = format_lr0_parse_table(parse_table)
print(formatted_table)

# 测试语法分析器
parser = LRParser(grammar, parse_table)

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
