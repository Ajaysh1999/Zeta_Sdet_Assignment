**D1. Reverse Words in a Sentence**
**Approach Explanation**

Split the sentence into individual words using spaces.
Iterate from the last word to the first and build the reversed sentence manually.
Avoid using built-in reversing functions.
Return the reconstructed reversed sentence.
Dry Run Example

Input:
"This is a Round2 Interview"
Steps:
words[] = ["This", "is", "a", "Round2", "Interview"]
Reversed order → Interview Round2 a is This
Output:
"Interview Round2 a is This"

**Explanation** 

I split the sentence into words using spaces as delimiters.
Then I iterate from the last word to the first and build a new reversed sentence manually.
I avoid using built-in reversing helpers (like Collections.reverse()).
Finally, I join the words with spaces and return the result.

**D2. Second Largest Distinct Number**
**Approach Explanation**

Track two variables: largest and secondLargest.
Iterate through the array and update the two values manually.
Skip duplicates of the largest value.
If all values are equal, return null (no second distinct number).
Dry Run Example

Array: [5, 1, 9, 3, 9]

Step	num	largest	secondLargest
1	5	5	null
2	1	5	1
3	9	9	5
4	3	9	5
5	9	9	5

Output → 5

**Explanation**

I track two values: largest and secondLargest as I loop through the array.
When a new number is greater than the current largest, I shift largest → secondLargest.
If the number is less than largest but greater than secondLargest, I update secondLargest.
If all elements are equal, the function returns null (no second distinct number).

**D3. Fibonacci Sequence (First 10 Numbers)**
**Approach Explanation**

Start with two base values: 0 and 1.
Print the current number, then compute the next by summing the previous two.
Shift values for next iteration: a = b, b = next.
Continue until 10 numbers are printed.
Dry Run Example

Sequence generation:
0, 1, 1, 2, 3, 5, 8, 13, 21, 34

Output:
0 1 1 2 3 5 8 13 21 34

**Explanation**

I start with the first two Fibonacci numbers: 0 and 1.
For each iteration, I print the current number and compute the next number by summing the previous two.
Then I shift the window: a becomes b, and b becomes the new next value.
This repeats until 10 numbers are printed.