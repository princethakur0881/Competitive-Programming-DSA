# cook your dish here
n =int(input())
arr =[]
for _ in range(n):
    x = int(input())
    arr.append(x)
arr.sort()

for num in arr:
    print(num)