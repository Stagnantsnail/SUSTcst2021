import re
from collections import defaultdict, deque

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
                        follow[nonterm] |= follow_of(head)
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

def construct_parse_table(grammar, first, follow):
    parse_table = {nonterm: {} for nonterm in grammar['nonterminals']}
    for nonterm in grammar['nonterminals']:
        for production in grammar['productions'][nonterm]:
            first_set = first_of_string(production, first)
            for terminal in first_set - {'ε'}:
                parse_table[nonterm][terminal] = production
            if 'ε' in first_set:
                for terminal in follow[nonterm]:
                    parse_table[nonterm][terminal] = production
    return parse_table

def first_of_string(symbols, first):
    result = set()
    for symbol in symbols:
        result |= first[symbol] - {'ε'}
        if 'ε' not in first[symbol]:
            break
    else:
        result.add('ε')
    return result

def format_parse_table(parse_table):
    formatted_table = "LL(1) Parse Table:\n"
    headers = sorted({term for transitions in parse_table.values() for term in transitions})
    formatted_table += "非终 | " + " | ".join(headers) + "\n"
    formatted_table += "-" * (13 + 4 * len(headers)) + "\n"
    for nonterm, transitions in parse_table.items():
        row = [nonterm] + ["  ".join(transitions.get(term, [])) for term in headers]
        formatted_table += " | ".join(row) + "\n"
    return formatted_table

# 示例输入文法
rules = [
    "S -> AB | aB",
    "A -> a | ε",
    "B -> b"
]

grammar = parse_grammar(rules)
first = compute_first_sets(grammar)
follow = compute_follow_sets(grammar, first)
parse_table = construct_parse_table(grammar, first, follow)

formatted_table = format_parse_table(parse_table)
print(formatted_table)
