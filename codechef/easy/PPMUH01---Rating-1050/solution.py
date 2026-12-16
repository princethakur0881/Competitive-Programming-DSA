class QueueUsingStacks:
    def __init__(self):
        self.inStack = []
        self.outStack = []

    def pushElement(self, x):
        self.inStack.append(x)

    def popElement(self):
        if not self.outStack:
            while self.inStack:
                self.outStack.append(self.inStack.pop())
        return self.outStack.pop()

    def peekElement(self):
        if not self.outStack:
            while self.inStack:
                self.outStack.append(self.inStack.pop())
        return self.outStack[-1]

    def isEmptyResult(self):
        return not self.inStack and not self.outStack
