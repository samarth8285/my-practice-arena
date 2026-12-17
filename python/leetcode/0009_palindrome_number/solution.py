# Pattern: Two Pointers
# Time: O(n) where n is number of digits, Space: O(n)

def isPalindrome(x: int) -> bool:   
    if x < 0:
        return False
    
    elif x < 10:
        return True
    
    str_x = str(x)
    length_of_x = len(str_x)

    i, j = 0, length_of_x-1

    while i < j:
        if str_x[i] != str_x[j]:
            return False
        i += 1
        j -= 1
    
    return True