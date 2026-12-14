def summarize_letters(word):
    dup_list = []
    word = word.lower()
    for count in word:
        if count in "abcdefghijklmnopqrstuvwxyz":
            if count not in dup_list:
                dup_list.append(count)
    new_list = [(count, word.count(count)) for count in dup_list]
    return new_list
    

word = input('Enter word: ')
summary_list = summarize_letters(word)
print(summary_list)
if(len(summary_list) == 26):
    print(f'"{word}" contains every letter of the alphabet')
else:
    print(f'"{word}" contains {len(summary_list)} letters of the alphabet')
