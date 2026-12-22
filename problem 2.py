
readings = [4, -15, 6, 9, 7, 11]

danger_found = False

for i in range(len(readings)):

    if readings[i] < -10:
        print("Skipped Glitch :", readings[i], "C")
        continue

    if readings[i] > 8:
        print("Danger Spike Halted at Reading #", i + 1,
              "(", readings[i], "C)")
        danger_found = True
        break

if danger_found == False:
    print("All Safe")
