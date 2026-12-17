def number_generator(word):
    new_list = []
    word_list = [('abc'), ('def'), ('ghi'), ('jkl'), ('mno'), ('pqrs'), ('tuv'), ('wxyz')]
    for count in word:
        for index in range(len(word_list)):
            if(count in word_list[index]):
                new_list.append(index + 2)
    return new_list
    
word = input('Enter the word to generator your number: ')
print('Your number is ', end='')
for number in number_generator(word):
    print(f'{number}', end='')
    
print()
