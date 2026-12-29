# 412 Fizz Buzz

## Problem
Return a list of strings for 1 to n. Use "Fizz" for multiples of 3, "Buzz" for multiples of 5, "FizzBuzz" for multiples of both, and the number as a string otherwise.

**Link:** https://leetcode.com/problems/fizz-buzz/description/

## Solution
~~~py
def fizzBuzz(n: int) -> list[str]:
    result = []
    for i in range(1, n+1):
        if i % 15 == 0:
            result.append("FizzBuzz")
        elif i % 3 == 0:
            result.append("Fizz")
        elif i % 5 == 0:
            result.append("Buzz")
        else:
            result.append(str(i))

    return result
~~~

**Pattern:** Simulation / Modulo Checks

**Time Complexity:** O(n)

**Space Complexity:** O(n) for the output list

## Explanation
The problem wanted to display the following under various conditions:
| Condition | Output |
| :- | :- |
| Divisible by both 3 and 5 | FizzBuzz |
| Divisible by only 3 | Fizz |
| Display by only 5 | Buzz |
| Divisible neither by 3 and 5 | Number in String form |

The input was a number which upto which I had to perform the operations and return the result in an array form.

Thus I used the if else condition and inside which I check the remainder value, if it was 0 then the condition passed and the string was appended in the array.

The result array was then returned.

## Result
|Parameter | Value | Beats |
| :- | :- | :- |
| Runtime | 0ms | 100.00%
| Memory Used | 19.6MB | 16.47% |
