# Codeforces: https://codeforces.com/contest/588348/B
# Problem: Odd One Out
# Submission: https://codeforces.com/contest/588348/submission/306099986
# Language: Python 3
# Submitted: 2025-02-14T15:48:57.000Z
# Rating: 800
def solve():
  a, b, c = map(int, input().split())
  if a == b:
    print(c)
  elif a == c:
    print(b)
  else:
    print(a)

t = int(input())
for _ in range(t):
  solve()
