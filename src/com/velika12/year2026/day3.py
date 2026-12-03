field = []
square_count = 0

with open("input\\year2026\\input_day3.txt") as f:
    for line in f:
        row = []
        for ch in line:
            if(ch != '\n'):
                row.append(ch)
        field.append(row)

print(field)

def in_square(x1, y1, d, rot):
    x3 = x1 + d
    y3 = y1 - rot
    x4 = x1 + d + rot
    y4 = y1 + d - rot

    if ((x3 >= len(field)) | (x4 >= len(field))):
        return False

    if ((field[x3][y3] == '#') & (field[x4][y4] == '#')):
        return True

    return False

def count_squares(x1, y1):
    count = 0
    for rot in range(0, y1 + 1):
        for y in range(y1 + 1, len(field[x1])):
            x2 = x1 + rot
            y2 = y

            if (x2 >= len(field)):
                return count

            if(field[x2][y2] == '#'):
                if(in_square(x1, y1, y2 - y1, rot)):
                    count += 1

    return count

for x, row in enumerate(field):
    for y, ch in enumerate(row):
        if(ch == '#'):
            square_count += count_squares(x, y)

print(square_count)
                 