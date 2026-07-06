#include <iostream>
using namespace std;
int main() {
    int s=(int)('A');
    for (int i=0;i<4;i++) {
        for (int j=0;j<=i;j++) {
            cout<<(char)(s);
            s++;
        }
        cout<<endl;
    }
    return 0;
}