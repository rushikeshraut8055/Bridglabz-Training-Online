
seals = [1, 2, 4, 5, 6]

n = len(seals) + 1

expected_sum = n * (n + 1) // 2

actual_sum = 0

for num in seals:
    actual_sum += num

missing = expected_sum - actual_sum

print("Missing Seal Number:", missing)
