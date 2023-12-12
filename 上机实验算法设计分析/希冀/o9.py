def cover(board, lab=1, top=0, left=0, side=None):
    if side is None: side = len(board)

    # side length of subboard:
    s = side // 2

    # offsets for outer/inner squares of subboards:
    offsets = (0, -1), (side-1, 0)

    for dy_outer, dy_inner in offsets:
        for dx_outer, dx_inner in offsets:
            # if the outer corner is not set...
            if not board[top+dy_outer][left+dx_outer]:
                # ...label the inner corner:
                board[top+s+dy_inner][left+s+dx_inner] = lab

    # next label:
    lab += 1
    if s > 1:
        for dy in [0, s]:
            for dx in [0, s]:
                # recursive calls, if s is at least 2:
                lab = cover(board, lab, top+dy, left+dx, s)

    # return the next available label:
    return lab

def main():
    k = int(input())
    row, col = map(int, input().split())

    # build the board:
    board = [[0]*2**k for _ in range(2**k)]
    board[row-1][col-1] = -1

    # run the recursive algorithm:
    cover(board)

    # print the board:
    for row in board:
        print(" ".join(str(x) for x in row))

if __name__ == "__main__":
    main()
