t = int(input())

while t> 0:
    a,b,c = map(int,input().split())
    if (b<=a<=c) or (c<=a<=b):
        print(a)
    elif (a<=b<=c)or(c<=b<=a):
        print(b)
    else:
        print(c)
    t-=1
    
