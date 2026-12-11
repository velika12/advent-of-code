points = {}
rules = {}
mirror_rules = {}

def to_coords(str):
    return tuple(map(int, str.split(',')))

#print('to_coords ',to_coords("123,456"))
#print('to_coords ',to_coords("-2,+8"))

def revert(coord):
    return (-coord[0], -coord[1])

#print('mirror', mirror((-91, 60)))

def mirror(point, rule):
    result = {}
    if ('from' in rule):
        parts = rule.split(' from ')
        diff = to_coords(parts[0])
        m_diff = revert(diff)
        m_rule = str(m_diff[0]) + ',' + str(m_diff[1]) + ' from ' + point
        result[parts[1]] = m_rule
    elif ('between' in rule):
        parts = rule.split(' and ')
        p1 = parts[0].replace('between ', '')
        p2 = parts[1]
        m_rule1 = 'mr ' + p2 + ' of ' + point
        m_rule2 = 'mr ' + p1 + ' of ' + point
        result[p1] = m_rule1
        result[p2] = m_rule2
    return result

#print(mirror('B', '+17,-161 from A'))
print(mirror('X', 'between F and C'))

with open("input\\year2026\\input_day7.txt") as f:
    for line in f:
        line = line.rstrip()
        parts = line.split(' is ')
        
        point = parts[0]
        rule = parts[1]

        if line == 'SJTG is between FF and GMRCKQ':
            pass

        if (rule.startswith('at')):
            points[point] = rule.replace('at ', '')
        else:
            if point not in rules:
                rules[point] = []
            rules[point].append(rule)

            m_rules = mirror(point, rule)
            for p, m_rule in m_rules.items():
                if (p not in mirror_rules):
                    mirror_rules[p] = []
                mirror_rules[p].append(m_rule)

print(points)
print(len(rules))
print(mirror_rules)

def add(coord1, coord2):
    return (coord1[0] + coord2[0], coord1[1] + coord2[1])

#print('add ', add((123,456),(-2,+8)))

def between(coord1, coord2):
    return (int(0.5 * (coord1[0] + coord2[0])), int(0.5 * (coord1[1] + coord2[1])))

#print('bw', between((123,456), (121,464)))

def mrof(coord1, coord2):
    return ((2 * coord2[0] - coord1[0]), (2 * coord2[1] - coord1[1]))

#print('mrof', mrof((1,1), (0,0)))

visited = set()

def from_visited(r):
    parts = r.split(' from ')
    return parts[1] in visited

def detect_point(p):
    if p == 'FF':
        pass
    visited.add(p)

    if (p in points):
        return to_coords(points[p])

    repeat = True
    while (repeat):
        if (p in rules and len(rules[p]) > 0):
            print(rules[p])
            r = rules[p].pop(0)
            print('debug r :', p, r)
        else:
            print(mirror_rules[p])
            r = mirror_rules[p].pop(0)
            print('debug mr:', p, r)

        if ('from' in r and from_visited(r)):
            pass
        else:
            repeat = False

    p_coord = tuple()

    if ('from' in r):
        parts = r.split(' from ')
        diff = to_coords(parts[0])
        p0_coord = detect_point(parts[1])
        p_coord = add(p0_coord, diff)
    elif ('between' in r):
        parts = r.split(' and ')
        p1 = parts[0].replace('between ', '')
        p2 = parts[1]
        p1_coord = detect_point(p1)
        p2_coord = detect_point(p2)
        p_coord = between(p1_coord, p2_coord)
    else:
        parts = r.split(' of ')
        p1 = parts[0].replace('mr ', '')
        p2 = parts[1]
        p1_coord = detect_point(p1)
        p2_coord = detect_point(p2)
        p_coord = mrof(p1_coord, p2_coord)

    points[p] = str(p_coord[0]) + "," + str(p_coord[1])
    return p_coord

print(detect_point('SHOVEL'))
print(len(points))
print('-------------')

print(detect_point('X'))
print(len(points))