#include <iostream>
using namespace std;
int main() {
    // int arr[5];
    // std::string cars[3] = {"Corvette", "Mustang", "Camry"};
    // std::cout << cars[0] << '\n';
    // sizeof() = determines the size in bytes of a:
    //                   variable, data type, class, objects, etc.
    //std::string students[] = {"Spongebob", "Patrick", "Squidward", "Sandy"};
    // char gradess[] = {'A', 'B', 'C', 'D', 'F'};
    // for(int i = 0; i < sizeof(gradess)/sizeof(gradess[0]); i++){
    //     std::cout << gradess[i] << '\n';
    // }
    // foreach loop = loop that eases the traversal over an
    //                            iterable data set
    // int grades[] = {65, 72, 81, 93};
    // for(int grade : grades){
    //     std::cout << grade << '\n';
    // }
    int a[5];
    cout<<"enter element";
    for(int i=0;i<5;i++) {
        int k;
        cin>>k;
        a[i]=k;
    }
    for(int j=0;j<5;j++){
        cout<<a[j]<<endl;
    }
    return 0;
}