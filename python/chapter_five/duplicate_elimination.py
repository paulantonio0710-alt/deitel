def no_duplicate(item):
    item = sorted(item)
    return [item[count] for count in range(len(item)) if item[count] is not item[count - 1]]
    
print(no_duplicate([10, 9, 8, 7, 6, 5, 4, 3, 2, 1, 10, 9, 8, 7, 6, 5, 4, 3, 2, 1]))
