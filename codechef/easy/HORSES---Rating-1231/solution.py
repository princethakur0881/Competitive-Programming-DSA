t = int(input())
for _ in range(t):
    n = int(input())
    s = list(map(int, input().split()))
    # your code goes here
    s.sort()
    minimal = float('INF')
    for i in range(1,n):
        minimal = min(minimal,s[i]-s[i-1])
    print(minimal)
