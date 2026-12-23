def gcd(n,m):
    if m==0:
        return n
    return gcd(m,n%m)
    
t = int(input())
while t>0:
    app,org = map(int,input().split())
    print(gcd(app,org))
    t-=1
