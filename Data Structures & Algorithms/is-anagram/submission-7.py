class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        charToFreq = {}

        for c in s:
            charToFreq[c] = charToFreq.get(c, 0) + 1
        
        for c in t:
            charToFreq[c] = charToFreq.get(c, 0) - 1
            if charToFreq[c] < 0:
                return False
            
        
        return True


        