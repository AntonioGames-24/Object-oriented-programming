#include <iostream>

int main() {
    int a, b;
    std::cout << "Ingrese el valor de a: ";
    std::cin >> a;
    std::cout << "Ingrese el valor de b: ";
    std::cin >> b;

    int suma = a + b;
    std::cout << "La suma de a + b es: " << suma << std::endl;

    return 0;
}