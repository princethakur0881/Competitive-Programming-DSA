def isValidParenthesis(s: str) -> bool:
    stack = []
    for char in s:
        if char == '(':
            stack.append(char)
        elif char == ')':
            if not stack:
                return False
            stack.pop()
    return len(stack) == 0

if __name__ == "__main__":
    T = int(input().strip())
    for _ in range(T):
        S = input().strip()
        print(1 if isValidParenthesis(S) else 0)