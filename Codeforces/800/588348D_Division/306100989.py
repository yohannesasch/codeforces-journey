# Codeforces: https://codeforces.com/contest/588348/D
# Problem: Division?
# Submission: https://codeforces.com/contest/588348/submission/306100989
# Language: Python 3
# Submitted: 2025-02-14T15:55:51.000Z
# Rating: 800
def solve():
    rating = int(input())
    if rating >= 1900:
        print("Division 1")
    elif rating >= 1600:
        print("Division 2")
    elif rating >= 1400:
        print("Division 3")
    else:
        print("Division 4")

t = int(input())
for _ in range(t):
    solve()
