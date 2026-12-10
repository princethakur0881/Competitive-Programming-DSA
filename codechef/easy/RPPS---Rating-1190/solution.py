import sys

def solve():
    input_data = sys.stdin.read().split()
    if not input_data:
        return
    S = input_data[0]
    N = len(S)
    if N < 2:
        print(0)
        return
        
    freq = [0] * 676
    for i in range(N - 1):
        code = (ord(S[i]) - 97) * 26 + (ord(S[i + 1]) - 97)
        freq[code] += 1
        
    count = sum(1 for f in freq if f > 1)
    print(count)

if __name__ == '__main__':
    solve()