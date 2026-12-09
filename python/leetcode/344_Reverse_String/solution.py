# Pattern: Two Pointers
# Time: O(n), Space: O(1)

def reverseString(s: list[str]) -> None:
    s_length = len(s)

    i, j = 0, s_length-1

    while i < j:
        temp = s[i]
        s[i] = s[j]
        s[j] = temp

        i += 1
        j -= 1