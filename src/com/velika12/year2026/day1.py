dict = {}

with open("input\\year2026\\input_day1.txt") as f:
    for x in f:
        num = int(x)
        if num in dict: 
            dict[num] += 1
        else:
            dict[num] = 1

print(dict)

top = []

def pick_position_in_top(x):
    if len(top) == 0:
        return 0
    for idx, top_elem in enumerate(top):
        if (dict[num] >= dict[top_elem]):
            return idx
    return len(top) + 1

for num in dict:
    top_idx = pick_position_in_top(num)
    top.insert(top_idx, num)

print(top)

result1 = top[0]*top[1]*top[2]
print(result1)

result2 = top[-1]*top[-2]*top[-3]
print(result2)