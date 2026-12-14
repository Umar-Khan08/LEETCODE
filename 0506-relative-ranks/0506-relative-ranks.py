class Solution:
    def findRelativeRanks(self, score: list[int]) -> list[str]:
        medals=["Gold Medal","Silver Medal","Bronze Medal"]
        v=sorted(score,reverse=True)
        res=[]
        for val in score:
            if val==v[0]:
                res.append(medals[0])
            elif val==v[1]:
                res.append(medals[1])
            elif val==v[2]:
                res.append(medals[2])
            else:
                res.append(str(v.index(val)+1))
        return res
        