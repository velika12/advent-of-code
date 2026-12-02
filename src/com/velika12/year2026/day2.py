from collections import Counter

list = ['r', 'o', 'y', 'g', 'b', 'v']
idx_dict = {e:i for i, e in enumerate(list)}

position1 = 0
position2 = 0
dist1 = 0
dist2 = 0

def move(idx, ch):
    idx_diff = idx_dict[ch] - idx
    if(idx_diff > 0):
        return idx_dict[ch], idx_diff
    
    return idx_dict[ch], idx_diff + len(list)

def rearrange_command():
    result = []
    num = 0
    idx = 0
    while(num < len(list)):
        ch = list[idx]
        count = rearr_dict[ch]
        while(count != 0):
            result.append(ch)
            count -= 1

        num += 1
        idx = len(list) - num
    return result

with open("input\\year2026\\input_day2.txt") as f:
    for line in f:
        for ch in line:
            idx, dist = move(position1, ch)
            position1 = idx
            dist1 += dist

        rearr_dict = Counter(line)

print(dist1)

rearranged_command = rearrange_command()
print(rearranged_command)

for ch in rearranged_command:
    idx, dist = move(position2, ch)
    position2 = idx
    dist2 += dist

print(dist2)