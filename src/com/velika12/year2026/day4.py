def verify_pattern(line, candidate, start_idx):
    for i, ch in enumerate(candidate):
        idx = start_idx + i
        if (idx >= len(line)):
            break
        if (ch != '?' and line[idx] != '?' and ch != line[idx]):
            return False
        if (ch == '?'):
            candidate = candidate.copy()
            candidate[i] = line[idx]

    next_start_idx = start_idx + len(candidate)
    if (next_start_idx >= len(line)):
        return True

    return verify_pattern(line, candidate, next_start_idx)

def find_min_pattern(line):
    pattern_candidate = []
    for i, ch in enumerate(line):
        pattern_candidate.append(ch)
        if (verify_pattern(line, pattern_candidate, i + 1)):
            return ''.join(pattern_candidate)

    return ""

sum = 0
single_line = ""

with open("input\\year2026\\input_day4.txt") as f:
    for line in f:
        line = line.rstrip()

        pattern = find_min_pattern(line)
        print(line, len(pattern), pattern)
        sum += len(pattern)

        single_line += line

print(sum)

single_line_pattern = find_min_pattern(single_line)
print(single_line, len(single_line_pattern), single_line_pattern)