# cook your dish here
t = int(input())
while t>0:
    a,b = map(int,input().split())
    m,n = a*9,b*10
    if m==n:
        print("EITHER")
    elif m>n:
        print("DINING")
    else:
        print("ONLINE")
    t-=1