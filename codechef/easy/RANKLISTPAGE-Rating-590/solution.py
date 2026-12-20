def solve():
    x = int(input())  # Read an integer from input
    ans = (x + 24) // 25  # Calculate the answer using integer division
    print(ans)  # Output the result

def main():
    t = int(input())  # Read the number of test cases
    for _ in range(t):
        solve()  # Solve each test case

# Execute the main function
if __name__ == "__main__":
    main()
   