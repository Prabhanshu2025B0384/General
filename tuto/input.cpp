#include <iostream>
using namespace std;
// cout << (insertion operator)
// cin >> (extraction operator)
int main()
{
    std::string name;
    int age;
    std::cout << "What's your full name?: ";
    std::getline(std::cin >> std::ws, name);
    std::cout << "What's your age?: ";
    std::cin >> age;
    std::cout << "Hello " << name << '\n';
    std::cout << "You are " << age << " years old\n";
    //while looops
    //do while loops -actually useful in cpp
    int number;
    do{
        std::cout << "Enter a positive #: ";
        std::cin >> number;
    }while(number < 0);
    std::cout << "The # is: " << number;
    return 0;
}