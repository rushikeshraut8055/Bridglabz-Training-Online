
units = [180, 220, 195, 310, 275, 200]

total = 0
peak = units[0]
peak_month = 1

# First pass
for i in range(len(units)):
    total += units[i]

    if units[i] > peak:
        peak = units[i]
        peak_month = i + 1

average = total / len(units)

# Second pass
count = 0

for i in range(len(units)):
    if units[i] > average:
        count += 1

print("6-Month Average :", format(average, ".2f"), "units")
print("Peak Month : Month", peak_month, "(", peak, "units)")
print("Above-Average Mos :", count)
