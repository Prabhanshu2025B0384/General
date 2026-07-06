#include <bits/stdc++.h>
using namespace std;
int main() {
    for (int i = 1; i <= 8; i++) {
        int star;
        if (i <= 4) {
            star = i;
        }
        else {
            star = 8 - i;
        }
        for (int k = 1; k <= star; k++) {
            cout << "*";
        }
        for (int s = 1; s <= 8 - (star * 2); s++) {
            cout << " ";
        }
        for (int q = 1; q <= star; q++) {
            cout << "*";
        }
        cout << endl;
    }
    return 0;
}
