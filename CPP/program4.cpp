#include <iostream>
using namespace std;
int main() {
    double a[2][2];
    for (int i=0;i<2;i++) {
        for (int j=0;j<2;j++){
         cin>>a[i][j];
    }
}
    double det=0;
    det=a[0][0]*a[1][1]-a[0][1]*a[1][0];
    if (det==0) {
        cout<<"Inverse not found"<<endl;
    }
    else {
        double temp=a[0][0];
        a[0][0]=a[1][1];
        a[1][1]=temp;
        a[0][1]=-a[0][1];
        a[1][0]=-a[1][0];

        for (int i=0;i<2;i++) {
            for (int j=0;j<2;j++) {
                a[i][j]/=det;
            }
        }
        for (int i=0;i<2;i++) {
            for (int j=0;j<2;j++) {
                cout<<a[i][j]<<" ";
            }
            cout<<endl;
        }
    }
    return 0;
}