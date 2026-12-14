import random as randy
def anagram(word):
    total = 1;
    for count in range (2, len(word) + 1):
        total *= count
    return total
    
def shuffle(word):
    string = ''
    my_list = []
    my_list += word
    for count in word:
       random = randy.randrange(len(my_list))
       string += my_list[random]
       my_list.remove(my_list[random])
       
    return string
    
word = input('Enter word: ')
my_list = []
for count in range(anagram(word)):
    string = ''
    for index in range(len(word)):
        string += f'{index}'
    shuffled = shuffle(string)
    while(shuffled in my_list):
        shuffled = shuffle(string)
    my_list.append(shuffled)
for count in my_list:
    for index in count:
        print(word[int(index)], end='')
    print()
print(my_list)
