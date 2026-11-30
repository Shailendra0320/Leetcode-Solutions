# 1357. Apply Discount Every n Orders — Hash Map & Direct Addressing

[![GitHub](https://img.shields.io/badge/GitHub-Shailendra0320-black?logo=github)](https://github.com/Shailendra0320)
[![LeetCode Main](https://img.shields.io/badge/LeetCode-Main-orange?logo=leetcode)](https://leetcode.com/u/Shailu03/)
[![LeetCode Alternate](https://img.shields.io/badge/LeetCode-Alternate-yellow?logo=leetcode)](https://leetcode.com/u/ShailendraLeetcode03/)
[![Portfolio](https://img.shields.io/badge/Portfolio-Shailendra0320-blue?logo=google-chrome)](https://shailendra0320.github.io/shailendra-portfolio/)

---

## Problem Link

[**1357. Apply Discount Every n Orders — LeetCode**](https://leetcode.com/problems/apply-discount-every-n-orders/)

**Difficulty:** Medium  
**Topics:** Array, Hash Table, Design, Simulation

---

## 1. Problem Statement

A supermarket cashier offers a discount of a specified percentage to every `n`-th customer.

The cashier receives:
- `n`: the number of customers between discounted orders.
- `discount`: the discount percentage.
- `products`: product IDs.
- `prices`: the corresponding price of each product.

Implement the `Cashier` class:

- `Cashier(int n, int discount, int[] products, int[] prices)` initializes the cashier.
- `double getBill(int[] product, int[] amount)` calculates the bill for one customer. Each `product[i]` is purchased in quantity `amount[i]`.

If the current customer is the `n`-th customer, or a multiple of `n`, apply the discount to the **entire bill**. Return the final bill.

**Important:** One call to `getBill` represents one customer, regardless of how many products that customer purchases.

---

## 2. Example

**Input**
```text
["Cashier", "getBill", "getBill", "getBill", "getBill", "getBill", "getBill", "getBill"]
[[3, 50, [1, 2, 3, 4, 5, 6, 7], [100, 200, 300, 400, 300, 200, 100]],
 [[1, 2], [1, 2]],
 [[3, 7], [10, 10]],
 [[1, 2, 3, 4, 5, 6, 7], [1, 1, 1, 1, 1, 1, 1]],
 [[4], [10]],
 [[7, 3], [10, 10]],
 [[7, 5, 3, 1], [10, 10, 10, 10]],
 [[5, 6], [10, 10]]]
```

**Output**
```text
[null, 500.0, 4000.0, 800.0, 4000.0, 4000.0, 4000.0, 5000.0]
```

**Explanation**

The cashier gives a 50% discount to every third customer.

| Customer | Order | Original bill | Discount? | Final bill |
|---:|---|---:|---|---:|
| 1 | `[1, 2]`, quantities `[1, 2]` | 500 | No | 500 |
| 2 | `[3, 7]`, quantities `[10, 10]` | 4000 | No | 4000 |
| 3 | All products, quantity 1 each | 1600 | Yes | 800 |
| 4 | Product `[4]`, quantity `[10]` | 4000 | No | 4000 |
| 5 | Products `[7, 3]`, quantities `[10, 10]` | 4000 | No | 4000 |
| 6 | Products `[7, 5, 3, 1]`, quantities 10 each | 8000 | Yes | 4000 |
| 7 | Products `[5, 6]`, quantities `[10, 10]` | 5000 | No | 5000 |

---

## 3. Constraints

- `1 <= n <= 200`
- `0 <= discount <= 100`
- `1 <= products.length <= 200`
- `1 <= products[i] <= 200`
- All values in `products` are unique.
- `prices.length == products.length`
- `1 <= prices[i] <= 1000`
- `1 <= product.length <= products.length`
- `product.length == amount.length`
- `1 <= product[i] <= 200`
- `1 <= amount[i] <= 1000`
- Every purchased product ID is guaranteed to exist in the constructor's `products` list.
- At most `1000` calls will be made to `getBill`.

---

## 4. Key Observations

1. **The cashier is stateful.** The number of customers served must persist between method calls.
2. **Count calls, not items.** Increment the customer counter exactly once per `getBill` call.
3. **Build the price lookup once.** Product prices remain constant, so prepare the lookup in the constructor.
4. **Calculate the complete bill first.** Add `price × quantity` for every product in the current order.
5. **Use modulo for the discount schedule.** A discount is due when `customerCount % n == 0`.
6. **Use floating-point arithmetic.** The discount calculation should not use integer division.

---

## 5. Approach 1 — Hash Map + Customer Counter

### Intuition

A product ID is a key that identifies a product's price. We can store the mapping from product ID to price in a hash map.

Maintain four pieces of state:
- `n`: discount interval.
- `discount`: discount percentage.
- `customerCount`: number of customers served.
- `priceMap`: product ID to product price.

For every customer:
1. Increment `customerCount`.
2. Calculate the total cost of all purchased products.
3. Check whether the current customer number is divisible by `n`.
4. If it is, apply the discount to the total bill.
5. Return the final amount.

### Algorithm

```text
CONSTRUCTOR(n, discount, products, prices):
    store n and discount
    customerCount = 0
    create an empty price map

    for i from 0 to products.length - 1:
        priceMap[products[i]] = prices[i]

GET_BILL(product, amount):
    customerCount = customerCount + 1
    bill = 0

    for i from 0 to product.length - 1:
        bill += priceMap[product[i]] * amount[i]

    if customerCount % n == 0:
        bill *= (100 - discount) / 100.0

    return bill
```

### Flowchart

```mermaid
flowchart TD
    A([Start getBill]) --> B[Increment customer count]
    B --> C[Initialize bill to zero]
    C --> D[Read next product in order]
    D --> E[Look up product price]
    E --> F[Add price multiplied by quantity]
    F --> G{More products?}
    G -- Yes --> D
    G -- No --> H{customerCount modulo n equals zero?}
    H -- Yes --> I[Apply percentage discount]
    H -- No --> J[Return bill]
    I --> J
    J --> K([End])
```

### Java — Approach 1

```java
import java.util.HashMap;
import java.util.Map;

class Cashier {
    private final int n;
    private final int discount;
    private int customerCount;
    private final Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) priceMap.get(product[i]) * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}
```

### C++ — Approach 1

```cpp
#include <bits/stdc++.h>
using namespace std;

class Cashier {
private:
    int n;
    int discount;
    int customerCount;
    unordered_map<int, int> priceMap;

public:
    Cashier(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = discount;
        this->customerCount = 0;

        for (int i = 0; i < (int)products.size(); i++) {
            priceMap[products[i]] = prices[i];
        }
    }

    double getBill(vector<int> product, vector<int> amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < (int)product.size(); i++) {
            bill += 1.0 * priceMap[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
};
```

### Python — Approach 1

```python
class Cashier:

    def __init__(self, n: int, discount: int,
                 products: list[int], prices: list[int]):
        self.n = n
        self.discount = discount
        self.customer_count = 0

        self.price_map = {
            products[i]: prices[i]
            for i in range(len(products))
        }

    def getBill(self, product: list[int], amount: list[int]) -> float:
        self.customer_count += 1

        bill = 0.0

        for i in range(len(product)):
            bill += self.price_map[product[i]] * amount[i]

        if self.customer_count % self.n == 0:
            bill *= (100 - self.discount) / 100.0

        return bill
```

### Complexity Analysis

Let:
- `P` = number of products supplied to the constructor.
- `K` = number of product entries in one customer's order.

| Operation | Time Complexity | Explanation |
|---|---:|---|
| Constructor | `O(P)` expected | Insert each product-price pair |
| One `getBill` call | `O(K)` expected | One expected constant-time hash lookup per order entry |
| Extra space | `O(P)` | Store the price map |

**Per customer:** `O(K)` expected time.  
**Auxiliary space:** `O(P)`.

---

## 6. Approach 2 — Direct Addressing + Customer Counter

### Intuition

The constraints guarantee that every product ID is between `1` and `200`. Therefore, we can use a fixed-size array instead of a hash map.

Store each price at the index represented by its product ID:

```text
price[productId] = productPrice
```

For example:

```text
price[10] = 100
price[20] = 200
```

This provides deterministic constant-time lookup without hashing.

The billing and discount logic is identical to Approach 1.

### Algorithm

```text
CONSTRUCTOR(n, discount, products, prices):
    store n and discount
    customerCount = 0
    create price array of size 201

    for i from 0 to products.length - 1:
        price[products[i]] = prices[i]

GET_BILL(product, amount):
    customerCount = customerCount + 1
    bill = 0

    for i from 0 to product.length - 1:
        bill += price[product[i]] * amount[i]

    if customerCount % n == 0:
        bill *= (100 - discount) / 100.0

    return bill
```

### Flowchart

```mermaid
flowchart TD
    A([Start getBill]) --> B[Increment customer count]
    B --> C[Initialize total bill]
    C --> D[Read next product ID]
    D --> E[Access price array at product ID]
    E --> F[Add price times quantity]
    F --> G{More products?}
    G -- Yes --> D
    G -- No --> H{Is customer count divisible by n?}
    H -- Yes --> I[Apply discount factor]
    H -- No --> J[Return total bill]
    I --> J
    J --> K([End])
```

### Java — Approach 2

```java
class Cashier2 {
    private final int n;
    private final int discount;
    private int customerCount;
    private final int[] price;

    public Cashier2(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.price = new int[201];

        for (int i = 0; i < products.length; i++) {
            price[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < product.length; i++) {
            bill += (double) price[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
}
```

### C++ — Approach 2

```cpp
#include <bits/stdc++.h>
using namespace std;

class Cashier2 {
private:
    int n;
    int discount;
    int customerCount;
    int price[201] = {};

public:
    Cashier2(int n, int discount, vector<int>& products, vector<int>& prices) {
        this->n = n;
        this->discount = discount;
        this->customerCount = 0;

        for (int i = 0; i < (int)products.size(); i++) {
            price[products[i]] = prices[i];
        }
    }

    double getBill(vector<int> product, vector<int> amount) {
        customerCount++;

        double bill = 0.0;

        for (int i = 0; i < (int)product.size(); i++) {
            bill += 1.0 * price[product[i]] * amount[i];
        }

        if (customerCount % n == 0) {
            bill *= (100.0 - discount) / 100.0;
        }

        return bill;
    }
};
```

### Python — Approach 2

```python
class Cashier:

    def __init__(self, n: int, discount: int,
                 products: list[int], prices: list[int]):
        self.n = n
        self.discount = discount
        self.customer_count = 0
        self.price = [0] * 201

        for i in range(len(products)):
            self.price[products[i]] = prices[i]

    def getBill(self, product: list[int], amount: list[int]) -> float:
        self.customer_count += 1

        bill = 0.0

        for i in range(len(product)):
            bill += self.price[product[i]] * amount[i]

        if self.customer_count % self.n == 0:
            bill *= (100 - self.discount) / 100.0

        return bill
```

### Complexity Analysis

Let:
- `P` = number of products in the constructor.
- `K` = number of entries in one customer's order.
- `U = 201` = fixed lookup-array size.

| Operation | Time Complexity | Explanation |
|---|---:|---|
| Constructor | `O(U + P)` | Initialize the array and store product prices |
| One `getBill` call | `O(K)` | One direct array lookup per order entry |
| Extra space | `O(U)` | Fixed-size price array |

Since `U = 201` is fixed by the problem constraints, the lookup structure uses constant space with respect to the input size.

**Per customer:** `O(K)` time.  
**Auxiliary space:** `O(1)` under the fixed product-ID bound.

---

## 7. Detailed Dry Run

Consider:

```text
n = 3
discount = 50

products = [1, 2, 3]
prices   = [100, 200, 300]
```

The lookup structure is:

| Product ID | Price |
|---:|---:|
| 1 | 100 |
| 2 | 200 |
| 3 | 300 |

### Customer 1

```text
product = [1, 2]
amount  = [1, 2]

bill = 100 × 1 + 200 × 2
     = 100 + 400
     = 500
```

Customer count is `1`.

`1 % 3 != 0`, so no discount.

**Final bill = 500.0**

### Customer 2

```text
product = [3]
amount  = [2]

bill = 300 × 2
     = 600
```

Customer count is `2`.

`2 % 3 != 0`, so no discount.

**Final bill = 600.0**

### Customer 3

```text
product = [1, 3]
amount  = [2, 1]

bill = 100 × 2 + 300 × 1
     = 200 + 300
     = 500
```

Customer count is `3`.

`3 % 3 == 0`, so apply the 50% discount:

```text
finalBill = 500 × (100 - 50) / 100
          = 500 × 0.5
          = 250
```

**Final bill = 250.0**

### Customer 4

```text
product = [2]
amount  = [1]

bill = 200 × 1 = 200
```

Customer count is `4`, so no discount.

**Final bill = 200.0**

### Dry Run Summary

| Customer | Customer count | Original bill | Discount applied? | Final bill |
|---:|---:|---:|---|---:|
| 1 | 1 | 500 | No | 500.0 |
| 2 | 2 | 600 | No | 600.0 |
| 3 | 3 | 500 | Yes (50%) | 250.0 |
| 4 | 4 | 200 | No | 200.0 |

---

## 8. Correctness Explanation

The algorithm returns the correct final bill for every customer.

### Lemma 1 — Correct price lookup

During construction, each product ID is associated with its corresponding price. Product IDs are unique, so each mapping is unambiguous.

Therefore, looking up a purchased product returns its correct price.

### Lemma 2 — Correct original bill

For every order entry `i`, the algorithm adds:

```text
price[product[i]] × amount[i]
```

This is the exact cost of that product's purchased quantity. After processing every entry, the accumulated sum equals the customer's original bill.

### Lemma 3 — Correct discount schedule

The counter is incremented exactly once at the beginning of every `getBill` call. Thus, it equals the number of customers served, including the current customer.

The condition:

```text
customerCount % n == 0
```

is true precisely for customers `n`, `2n`, `3n`, and so on. Therefore, the discount is applied to exactly the required customers.

### Theorem

By Lemmas 1 and 2, the algorithm computes the correct original bill. By Lemma 3, it applies the discount to exactly the customers whose positions are multiples of `n`. Multiplying by `(100 - discount) / 100.0` applies the required percentage reduction to the entire bill.

Hence, the algorithm returns the correct final bill for every call.

---

## 9. Approach Comparison

| Feature | Approach 1: Hash Map | Approach 2: Direct Addressing |
|---|---|---|
| Lookup structure | Hash map | Fixed-size array |
| Lookup time | `O(1)` expected | `O(1)` worst case |
| Constructor time | `O(P)` expected | `O(201 + P)` |
| Lookup space | `O(P)` | `O(201)` |
| Requires bounded product IDs | No | Yes |
| Flexibility | Works for large or sparse IDs | Best for small bounded IDs |
| Implementation | General-purpose | Compact and direct |

### Which Approach Is Better?

- **Hash Map:** Prefer this when product IDs can be large, sparse, or not bounded by a small maximum.
- **Direct Addressing:** Prefer this for the given constraints because product IDs are between `1` and `200`. It avoids hashing and offers deterministic constant-time lookup.

Both approaches take `O(K)` time per `getBill` call, where `K` is the number of entries in the customer's order.

---

## 10. Edge Cases

| Case | Expected behavior |
|---|---|
| `n = 1` | Every customer receives the discount |
| `discount = 0` | The bill remains unchanged |
| `discount = 100` | An eligible customer's bill becomes zero |
| One product in an order | Multiply its price by its quantity |
| Multiple products | Sum all subtotals before applying discount |
| Large quantity | Multiply price by the complete quantity |
| First `n - 1` customers | No discount |
| Exactly the `n`-th customer | Apply discount |
| Customer `2n` | Apply discount again |
| Customer immediately after a discounted customer | No discount unless its count is a multiple of `n` |

---

## 11. Common Mistakes

1. **Incrementing the counter inside the product loop.** Increment once per customer, not once per product.
2. **Applying the discount to every customer.** Check `customerCount % n == 0`.
3. **Discounting each product separately.** Calculate the complete bill first and apply the discount once.
4. **Using integer division.** Use `100.0` in the calculation to preserve floating-point arithmetic.
5. **Resetting the counter after a discount.** Do not reset it; modulo handles recurring discount positions.
6. **Rebuilding the lookup for every bill.** Build it once in the constructor.
7. **Allocating an undersized direct-address array.** Product IDs can reach `200`, so use an array with at least `201` slots.
8. **Assuming an order contains only one product.** Iterate through every entry in `product` and `amount`.

---

## 12. Interview Explanation

"I maintain the cashier's state using a customer counter and a product-price lookup. The constructor builds the lookup once. For every customer, I increment the counter, calculate the complete bill by multiplying each product's price by its quantity, and check whether the counter is divisible by `n`. If it is, I apply the percentage discount to the total bill. Since every lookup takes constant time, an order containing `K` entries takes `O(K)` time to process."

If asked to optimize the lookup for the given constraints, explain that product IDs are bounded by `200`, so a fixed-size array can replace the hash map. This provides deterministic constant-time lookup.

---

## 13. Key Takeaways

- This is a **stateful class design** problem.
- Persist the customer count across method calls.
- One `getBill` call corresponds to exactly one customer.
- Use a lookup structure to map product IDs to prices.
- Apply the discount to the total bill, not to individual items.
- Modulo is a clean way to identify every `n`-th customer.
- Constraints can justify replacing a hash map with direct addressing.

---

## 14. Complexity Summary

Let `P` be the number of products in the constructor and `K` the number of entries in one customer's order.

| Approach | Constructor | `getBill` | Auxiliary Space |
|---|---:|---:|---:|
| Hash Map | `O(P)` expected | `O(K)` expected | `O(P)` |
| Direct Addressing | `O(201 + P)` | `O(K)` | `O(201)` |

---

## 15. Repository Structure

```text
C:\Leetcode_Solutions
└── 1300-1399
    └── 1357-Apply Discount Every n Orders
        ├── README.md
        ├── Solution.java
        ├── Solution.cpp
        └── Solution.py
```

---

## 16. VS Code Commands

```powershell
cd C:\Leetcode_Solutions

mkdir "1300-1399"
cd "1300-1399"

mkdir "1357-Apply Discount Every n Orders"
cd "1357-Apply Discount Every n Orders"

ni README.md
ni Solution.java
ni Solution.cpp
ni Solution.py

code .
```

---

## 17. GitHub Upload Commands

```powershell
cd C:\Leetcode_Solutions

git status

git add "1300-1399/1357-Apply Discount Every n Orders"

git status

git commit -m "Add solutions for LeetCode 1357"

git push origin main
```

---

## 18. Final Summary

**Recommended approach:** Direct Addressing + Customer Counter.

The product ID range is small and fixed by the constraints, so a `price[201]` array is sufficient. Increment the customer count once per bill, calculate the complete order total, and apply the discount whenever the count is divisible by `n`.

- **Time per bill:** `O(K)`
- **Auxiliary lookup space:** `O(1)` under the fixed product-ID bound
- **Core concepts:** Design, Simulation, Hash Table, Array, Modulo
