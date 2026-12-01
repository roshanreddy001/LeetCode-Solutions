// Problem: 9. Palindrome Number
// URL: https://leetcode.com/problems/palindrome-number/
// Difficulty: Easy
// Primary Topic: Math and Number Theory
// Secondary Topics: None
// LeetCode Tags: Math
// Language: Java
// Performance: Runtime: 14 ms (58.1%) Memory: 45.2 MB (88.7%)
// Synced At: 2026-12-01T11:34:06.122Z


class Solution{
public boolean isPalindrome(int x){
if(x<0 || (x%10==0 && x!=0)){
return false;
}
int reversed=0;
while(x>reversed){
int digit=x%10;
reversed=reversed*10+digit;
x=x/10;
}
return x==reversed || x==reversed/10;
}
}
