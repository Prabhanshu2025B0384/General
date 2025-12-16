#include <iostream>
using namespace std;
int main() {
    string s;
    cout<<endl;
    getline(cin,s);
    cout<<"enter the character to be found="<<endl;
    char k;
    cin>>k;
    int cnt=0;
    for (int i=0;i<s.length();i++ ) {
        if (s[i]==k) {
            cnt++;
        }
    }
    cout<<cnt;
    return 0;
}