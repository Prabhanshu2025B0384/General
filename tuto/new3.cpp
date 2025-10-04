#include <iostream>
using namespace std;
namespace first{
    int x = 1;
}
namespace second{
    int x = 2;
}
int main() {

    int x = 0;

    std::cout << x;
    std::cout << first::x;
    std::cout << second::x;

    //name.length()
    //name.empty()=boolean
    //name.append("noob")
    //name.at(0);
    //name.insert(0,"@");
    //name.find("");
    //name.erase(0,3);=3 count nhi hoga

    return 0;
}