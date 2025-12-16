#include <iostream>
using namespace std;
int main() {
    int N;
    cin>>N;
    if (90<N&&N<100||N==100) {
        cout<<"A+";
    }
    else if (80<N&&N<90||N==90) {
        cout<<"A";
    }
    else if (70<N&&N<80||N==80) {
        cout<<"B+";
    }
    else if (60<N&&N<70||N==70) {
        cout<<"B";
    }
    else if (50<N&&N<60||N==60) {
        cout<<"C";
    }
    else {
        cout<<"F";
    }
    return 0;
}