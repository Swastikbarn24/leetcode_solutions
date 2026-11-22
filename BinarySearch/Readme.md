Binary Search – Conceptual Patterns
1. Search in Sorted Space
- Kab: Jab search space sorted ho aur target element find karna ho.
- Intuition: Mid ke basis par decide karo ki answer left mein hai ya right mein.
- Example: Binary Search in Sorted Array.
- 
2. Find First / Last Occurrence
- Kab: Jab duplicate elements hon aur unki first ya last position find karni ho.
- Intuition: Element milne ke baad bhi ek direction mein search continue karo, taaki boundary mil sake.
  
3. Find Lower Bound / Upper Bound
- Kab: Jab kisi target ke according insertion position ya boundary find karni ho.
- Intuition: Element ke bajaye aisi position search karo jahan ek particular condition first time satisfy hoti hai.
  
4. Search in Monotonic Space
- Kab: Jab search space mein condition ek direction mein change hoti ho.
- Intuition: Ek point ke baad condition hamesha True ya hamesha False ho jaati hai. Transition point find karo.
- Example: FFFFTTTT or TTTTFFFF.
  
5. Find Minimum Valid Answer (First True)
- Kab: Jab minimum days, speed, capacity, time etc. find karna ho.
- Intuition: Ek possible answer check karo. Possible hai toh aur chhota answer try karo.
  
6. Find Maximum Valid Answer (Last True)
- Kab: Jab maximum distance, maximum minimum value etc. find karna ho.
- Intuition: Ek possible answer check karo. Possible hai toh aur bada answer try karo.
  
7. Search on Increasing Sequence
- Kab: Jab values increasing order mein hon, ya function continuously increase kar raha ho.
- Intuition: Mid ki value target se compare karke decide karo ki target kis direction mein ho sakta hai.
- Example: Find an element in an increasing array.
  
8. Search on Decreasing Sequence
- Kab: Jab values decreasing order mein hon.
- Intuition: Increasing array ke opposite direction mein elimination karo.
- Example: Search in a reverse sorted array.
  
9. Search on Bitonic / Mountain Sequence
- Kab: Jab sequence pehle increase aur phir decrease hota ho.
- Intuition: Pehle peak identify karo, phir dono sorted portions mein search karo.
- Example: Search in Mountain Array.

10. Search in Rotated Sorted Space
- Kab: Jab sorted array ko kisi pivot se rotate kar diya gaya ho.
- Intuition: Identify karo kaunsa half sorted hai, phir target ki possible location decide karo.

11. Find Minimum in Rotated Sorted Space
- Kab: Jab rotated sorted array ka minimum element find karna ho.
- Intuition: Mid ko high se compare karke identify karo ki minimum kis half mein ho sakta hai.

12. Search on Slope / Direction
- Kab: Jab array mein increasing ya decreasing trend ho aur peak/valley find karni ho.
- Intuition: Mid aur uske neighbour ka comparison karke direction identify karo.
- Example: Find Peak Element.

13. Search on Mathematical Function
- Kab: Jab kisi mathematical function ka answer find karna ho aur function monotonic ho.
- Intuition: Input change karne par output kis direction mein ja raha hai, uska use karke search space eliminate karo.
- Example: Square Root, Nth Root.

14. Search in 2D Sorted Space
- Kab: Jab matrix ki rows/columns ya flattened elements sorted hon.
- Intuition: Matrix ko searchable ordered space mein convert karke binary search lagao.

15. Floating Point Binary Search
- Kab: Jab answer decimal mein chahiye.
- Intuition: Har iteration mein interval half karo, jab tak required precision achieve na ho.
