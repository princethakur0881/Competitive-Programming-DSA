# cook your dish here
def solve():
    t = int(input())
    
    for _ in range(t):
        n, k = map(int, input().split())
        print((n // k) * (n // k))

if __name__ == "__main__":
    solve()