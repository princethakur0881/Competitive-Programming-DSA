def gcd(n,m):
    if m==0:
        return n
    return gcd(m,n%m)
    
t = int(input())
while t>0:
    app,org = map(int,input().split())
    ans = gcd(app,org)
    print(ans)
    t-=1
