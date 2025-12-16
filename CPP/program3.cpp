#include <iostream>
using namespace std;
void swap(int &a,int &b) {
    int t = a;
    a = b;
    b = t;
}
int main() {
    int i,j;
    cin>>i>>j;
    cout<<"before swapping "<<i<<" "<<j<<endl;
    swap(i,j);
    cout<<"after swapping "<<i<<" "<<j;
    return 0;
}