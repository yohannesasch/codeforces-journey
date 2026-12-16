# Codeforces: https://codeforces.com/contest/588348/A
# Problem: Plus or Minus
# Submission: https://codeforces.com/contest/588348/submission/306098319
# Language: Python 3
# Submitted: 2025-02-14T15:37:36.000Z
# Rating: 800
def solve():
  a, b, c = map(int, input().split())
  if a + b == c:
    print("+")
  else:
    print("-")

t = int(input())
for _ in range(t):
  solve()
