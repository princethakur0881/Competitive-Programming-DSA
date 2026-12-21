t = int(input())
while t>0:
    a,b,c = map(int,input().split())
    if a+b+c<=5 :
        print("NO")
    else:
        print("YES")
    t-=1