dict = {}
corners = set()

def update_grid(value, nbrs):
    if value not in dict:
        dict[value] = set()
    dict[value].update(nbrs)
    if len(dict[value]) < 3:
        corners.add(value)
    else:
        corners.discard(value)

with open("input\\year2026\\input_day6.txt") as f:
    for line in f:
        line = line.rstrip()
        parts = line.split('-')
        value = parts[0]
        nbrs = parts[1].split(',')

        update_grid(value, nbrs)

        for n in nbrs:
            update_grid(n, [value])

print(dict)
print(corners)

visited1 = set()

def go_wide_to_center(level_values):
    next_level_values = set()
    for v in level_values:
        visit_next = dict[v].difference(visited1)
        next_level_values.update(visit_next)
        visited1.add(v)

    if len(next_level_values) == 1:
        return next_level_values.pop()
    else: 
        return go_wide_to_center(next_level_values)

center = go_wide_to_center(corners)

print(center)
print('------------')

target = '2026'
known_dict = {'1': (47, 30), '2': (29, 59), '3': (56, 35)}

def go_wide_to_target(level_values, level, visited):
    next_level_values = set()
    for v in level_values:
        visit_next = dict[v].difference(visited)
        next_level_values.update(visit_next)
        visited.add(v)

    level += 1

    if target in next_level_values:
        return level
    else: 
        return go_wide_to_target(next_level_values, level, visited)

def detect_coordinates(x0, y0, level):
    romb = set()

    for i in range(level):
        j = level - i

        romb.add((x0 + i, y0 + j))
        romb.add((x0 + j, y0 - i))
        romb.add((x0 - i, y0 - j))
        romb.add((x0 - j, y0 + i))

    return romb

romb_intersection = set()

for v, c in known_dict.items():
    level = go_wide_to_target([v], 0, set())
    print(level)

    romb = detect_coordinates(c[0], c[1], level)
    print(romb)

    if len(romb_intersection) == 0:
        romb_intersection.update(romb)
    else:
        romb_intersection.intersection_update(romb)

print('Romb intersection: ' + str(romb_intersection))
