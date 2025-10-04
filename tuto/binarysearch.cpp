#include <iostream>
using namespace std;
//Function to return the index of target element given an array
int search(int arr[],int size,int t) {
    int s=0;//Starting index
    int end=size-1;//Ending index
    while (s<=end) {
        //calculation of middle at every iteration
        int middle=(s+end)/2;
        //check if the target element is at the midle index
        if (arr[middle]==t) {
            return middle;
        }
        //division of array according to condition
        if (arr[middle]>t) {
            end=middle-1;
        }
        //division of array according to the condition
        else {
            s=middle+1;
        }
    }
    return -1;
}
int main()
{
   int arr[8]={1,2,3,4,5,6,7,8};
    int target;
    int size=sizeof(arr)/sizeof(arr[0]);
    cout<<"Enter the number to be searched: ";
    cin>>target;
    int index=search(arr,size,target);
    if(index==-1) {
        cout<<"Number not found\n";
    }
    else {
        cout<<"Number found at index "<<index<<'\n';
    }
    cout<<&arr;
    return 0;
}