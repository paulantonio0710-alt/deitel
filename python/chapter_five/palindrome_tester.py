def isPalindrome(word):
    word_list = []
    new_list = []
    duplicate = []
    state = False
    for characters in word:
        if characters not in "!,./\\()-*&-?\"\"' '\'\';:~`":
            word_list.append(characters.lower())
    duplicate.extend(word_list)
    for characters in word_list:
        new_list.append(duplicate.pop())
    if new_list == word_list:
        state = True
    return state
            
    
word = input("Enter word: ")
if(isPalindrome(word)):
    print(f"({word}) is a palindrome.")
else:
    print(f"({word}) is not a palindrome.")
        
