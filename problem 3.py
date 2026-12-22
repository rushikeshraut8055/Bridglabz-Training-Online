
marks = [
    [80, 70, 90],
    [60, 80, 70],
    [100, 90, 80]
]

# Student averages (Row-wise)
for i in range(3):
    total = 0

    for j in range(3):
        total += marks[i][j]

    average = total / 3
    print("Student", i + 1, "Avg:", format(average, ".2f"))

# Subject averages (Column-wise)
for j in range(3):
    total = 0

    for i in range(3):
        total += marks[i][j]

    average = total / 3
    print("Subject", j + 1, "Avg:", format(average, ".2f"))
