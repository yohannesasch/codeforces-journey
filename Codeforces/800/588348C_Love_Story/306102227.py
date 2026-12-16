# Codeforces: https://codeforces.com/contest/588348/C
# Problem: Love Story
# Submission: https://codeforces.com/contest/588348/submission/306102227
# Language: Python 3
# Submitted: 2025-02-14T16:04:41.000Z
# Rating: 800
def solve():
    s = input().strip()
    target = "codeforces"
    difference_count = sum(1 for i in range(10) if s[i] != target[i])
    print(difference_count)

t = int(input())
for _ in range(t):
    solve()
