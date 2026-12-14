prime_list = [True for count in range(1000)]
prime_list[0] = False
prime_list[1] = False
for count in range(2, len(prime_list)):
    if(prime_list[count]):
        for index in range(count * 2, len(prime_list), count):
            prime_list[index] = False
new_list = [count for count in range(len(prime_list)) if prime_list[count]]
print(new_list)
