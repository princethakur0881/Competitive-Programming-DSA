# cook your dish here
t = int(input())
while t>0:
    n = int(input())
    arr = [int(x) for x in input().split()]
    maxi= arr[0]
    for i in range(1,n):
        if arr[i]>maxi:
            maxi = arr[i]
    
    t-=1
    print(maxi)