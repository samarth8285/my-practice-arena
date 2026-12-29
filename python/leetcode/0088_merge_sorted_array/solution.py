# Pattern: Two Pointers And Merging
# Time: O(n+m), Space: O(1)

def merge(nums1: list[int], m: int, nums2: list[int], n: int) -> None:
    i, j, k = m-1, m+n-1, n-1

    while k >= 0:
        if i >= 0 and nums1[i] >= nums2[k]:
            nums1[j] = nums1[i]
            i -= 1
        else:
            nums1[j] = nums2[k]
            k -= 1
        j -= 1
    
    return