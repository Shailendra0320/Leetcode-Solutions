
#include <bits/stdc++.h>
using namespace std;

//Approach-1 (Hash Map + Customer Counter)
//T.C: O(P) constructor, O(K) per getBill (expected)
//S.C: O(P)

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


//Approach-2 (Direct Addressing + Customer Counter)
//T.C: O(201 + P) constructor, O(K) per getBill
//S.C: O(201) = O(1) under given constraints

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
