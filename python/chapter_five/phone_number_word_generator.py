def word_generator(word):
    new_list = ['']
    word_list = [('abc'), ('def'), ('ghi'), ('jkl'), ('mno'), ('prs'), ('tuv'), ('wxy')]
    for index in word:
        temp_list = []
        for saved_words in new_list:
            for letters in word_list[int(index) - 2]:
                temp_list.append(saved_words + letters)
        new_list = temp_list
    return new_list
    
number = input('Enter number: ')
while('0' in number or '1' in number):
    print('Invalid input!')
    number = input('Enter number: ')
print(word_generator(number))
print(len(word_generator(number)))
    
    
    
    
