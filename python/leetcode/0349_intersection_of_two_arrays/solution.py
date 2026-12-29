# Pattern: Hash Set and Sorting
# Time: O(nlogn + mlogm), Space: O(min(n, m))

def intersection(nums1: list[int], nums2: list[int]) -> list[int]:
    nums1.sort()
    nums2.sort()
    intersection_nums = set()
    i, j = 0, 0
    n, m = len(nums1), len(nums2)

    while (i < n and j < m):
        if nums1[i] == nums2[j]:
            intersection_nums.add(nums1[i])
            i += 1
            j += 1
        elif nums1[i] > nums2[j]:
            j += 1
        else:
            i += 1

    return list(intersection_nums)