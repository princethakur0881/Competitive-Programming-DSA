class Solution:
    def check_array(self, A):
        sum=0
        for i in A:
           sum+=i
        if(sum%2==0):
            return "YES"
        else:
            return "NO"
        
