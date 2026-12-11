# Pattern: String manipulation
# Time: O(1), Space: O(n), n is the number of words

def lengthOfLastWord(s: str) -> int:
    s = s.strip()
    list_of_words = s.split(" ")
    return len(list_of_words[-1])