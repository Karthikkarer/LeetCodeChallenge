class Solution(object):
    def reverseWords(self, s):
        n = len(s)
        result = []
        s = s[::-1]
        
        i = 0
        while i < n:
            rev = []
            while i < n and s[i] != ' ':
                rev.append(s[i])
                i += 1
            if rev:
                result.append("".join(rev[::-1]))
            i += 1
            
        return " ".join(result)