def add(a):
    return lambda x: a if (x == '0') else x + a

def replace(a, b):
    return lambda x: x.replace(a, b)

def bksp():
    return lambda x: '0' if len(x) == 1 else x[:-1]

def divide(a):
    return lambda x: str(int(int(x) / int(a)))

def octal():
    return lambda x: oct(int(x))[2:]

def multiply(a):
    return lambda x: str(int(x) * int(a))

buttons = []

with open("input\\year2026\\input_day5.txt") as f:
    for line in f:
        for word in line.split():
            word = word[1:-1]

            if (word == 'oct'):
                buttons.append(octal())
                continue
            if (word == 'bksp'):
                buttons.append(bksp())
                continue
            if (word[0] == '*'):
                num = word[1:]
                buttons.append(multiply(num))
                continue
            if (word[0] == '/'):
                num = word[1:]
                buttons.append(divide(num))
                continue
            if (len(word) == 4 and word[1] == '-'):
                num1 = word[0]
                num2 = word[3]
                buttons.append(replace(num1, num2))
                continue
            else:
                buttons.append(add(word))

numbers1 = set()

for button1 in buttons:
    for button2 in buttons:
        for button3 in buttons:
            result = button3(button2(button1('0')))
            numbers1.add(int(result))

print(numbers1)
print(sum(numbers1))

def safe(button):
    return lambda x: x if len(button(x)) > 4 else button(x)

def go_wide(level_values, unique_values):
    next_level_values = set()
    for v in level_values:
        for button in buttons:
            safe_button = safe(button)
            result = safe_button(v)
            if result not in unique_values:
                unique_values.add(result)
                next_level_values.add(result)

    if (len(next_level_values) == 0):
        return unique_values
    else:
        return go_wide(next_level_values, unique_values)

numbers2 = {int(v) for v in go_wide('0', set())}

print(numbers2)
print(sum(numbers2))