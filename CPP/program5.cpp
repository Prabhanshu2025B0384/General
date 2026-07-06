#include <iostream>
using namespace std;
int main() {
    int s=6;
    for (int i=0;i<=3;i++) {
        for (int j=0;j<4-i;j++) {
            cout<<s;
        }
        s--;
        cout<<endl;
    }
    return 0;
}