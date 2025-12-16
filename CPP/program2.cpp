#include <bits/stdc++.h>
using namespace std;
int main(){
    char arr1[6]="Navya";
    char arr2[6]="Hello";
    char arr3[6];
    cout<<strlen(arr1)<<endl;
    cout<<strcmp(arr1,arr2)<<endl;
    cout<<strcat(arr1,arr2)<<endl;
    strcpy(arr3,arr2);
    cout<<arr3<<endl;
    return 0;
}