class Solution:
    def getMinMax(self, arr: list[int]) -> tuple[int, int]:
        # return(min(arr),max(arr))
        min =arr[0]
        max = arr[0]
        for i in arr:
            if i<min:
                min=i
            elif i>max:
                max =i
        return (min,max)
        