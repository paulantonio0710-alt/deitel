my_list = [[1, 2, 3], [1, 2, 3]]
count = 1
for rows in range(len(my_list[0])):
    print(f'\t{rows}', end='')
print()
for rows in range(len(my_list)):
    print(f'{rows}\t', end='')
    for columns in range(len(my_list[rows])):
        my_list[rows][columns] = count
        print(f'{my_list[rows][columns]}\t', end='')
        count += 1
    print()

