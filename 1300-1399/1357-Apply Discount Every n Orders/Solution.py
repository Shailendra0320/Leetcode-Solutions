
#Approach-1 (Hash Map + Customer Counter)
#T.C: O(P) constructor, O(K) per getBill (expected)
#S.C: O(P)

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


#Approach-2 (Direct Addressing + Customer Counter)
#T.C: O(201 + P) constructor, O(K) per getBill
#S.C: O(201) = O(1) under given constraints

class Cashier2:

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
