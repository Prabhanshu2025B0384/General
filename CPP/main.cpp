#include <bits/stdc++.h>
using namespace std;

void backtrack(vector<vector<int>>& result,
               vector<int>& current,
               vector<int>& nums,
               int index) {

    if (index == nums.size()) {
        result.push_back(current);
        return;
    }

    // Take
    current.push_back(nums[index]);
    backtrack(result, current, nums, index + 1);

    // Backtrack
    current.pop_back();

    // Not take
    backtrack(result, current, nums, index + 1);
}

int main() {
    vector<int> nums = {1, 2, 3};

    vector<vector<int>> result;
    vector<int> current;

    backtrack(result, current, nums, 0);

    // Print result
    for (auto& subset : result) {
        cout << "[ ";
        for (int x : subset) {
            cout << x << " ";
        }
        cout << "]\n";
    }

    return 0;
}