class Solution:
    def check_odd_pairs(self, A, B, C):
       if(A+B)%2!=0 or (B+C)%2!=0 or (C+A)%2!=0:
           return "YES"
       else:
           return "NO"
        
