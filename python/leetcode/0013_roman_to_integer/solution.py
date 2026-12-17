# Pattern: Hash Map
# Time: O(n) where n is number of characters, Space: O(1)

def romanToInt(s: str) -> int:
    roman_numerals = {'I': 1, 'V': 5, 'X': 10, 'L': 50, 'C': 100, 'D': 500, 'M': 1000}
    result, i, n = 0, 0, len(s)

    while i < n :
        if i < n-1 and roman_numerals[s[i]] < roman_numerals[s[i+1]]:
            result += (roman_numerals[s[i+1]] - roman_numerals[s[i]])
            i += 2
        else:
            result += roman_numerals[s[i]]
            i += 1
    
    return result