# Pattern: Two pointers, String manipulation
# Time: O(n) where n is the length of the string, Space: O(1)

def isPalindrome(s: str) -> bool:
    i, j = 0, len(s)-1

    while i < j:
        if s[i].isalnum() and s[j].isalnum():
            char_1 = s[i].lower()
            char_2 = s[j].lower()

            if char_1 != char_2:
                return False
            i += 1
            j -= 1
        elif not s[i].isalnum():
            i += 1
        else:
            j -= 1

    return True