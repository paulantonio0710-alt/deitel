def rotate(arg1, arg2, arg3):
    return (arg3, arg1, arg2)
    
a, b, c = "Doug", 22, 1984
a = rotate(a, b, c)
b = rotate(a, b, c)
c = rotate(a, b, c)
print(a)
print(b)
print(c)
