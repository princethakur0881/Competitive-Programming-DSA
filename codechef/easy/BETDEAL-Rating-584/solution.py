# cook your dish here
t = int(input())
while t>0:
    a,b =map(int,input().split())
    if 100-a==200-2*b:
        print("BOTH")
    elif 100-a>200-2*b:
        print("SECOND")
    else:
        print("FIRST")
    t-=1