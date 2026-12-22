
jersey = [3, 1, 3, 2, 1, 3, 4]

visited = set()

for num in jersey:

    if num not in visited:

        count = 0

        for j in jersey:
            if j == num:
                count += 1

        print(num, "->", count, "player(s)")

        visited.add(num)
