// Codigo nativo generado desde 3AC; objetivo: compilador g++ x86-64.
#include <iostream>
#include <cstdlib>
#include <cstdint>

struct CalculadoraFinal {
};

void inicializar_CalculadoraFinal(CalculadoraFinal* self);
long long M_CalculadoraFinal_sumar_1(CalculadoraFinal* self, long long a, long long b);
long long M_CalculadoraFinal_principal_1(CalculadoraFinal* self);

void inicializar_CalculadoraFinal(CalculadoraFinal* self) {
}

long long M_CalculadoraFinal_sumar_1(CalculadoraFinal* self, long long a, long long b) {
    long long __return_value = 0;
    long long t1 = 0;
    t1 = (a + b);
    return t1;
    return 0;
}

long long M_CalculadoraFinal_principal_1(CalculadoraFinal* self) {
    long long __return_value = 0;
    long long t2 = 0;
    long long t3 = 0;
    long long t4 = 0;
    long long resultado = 0;
    long long t8 = 0;
    long long t9 = 0;
    long long t5 = 0;
    long long t6 = 0;
    long long t7 = 0;
    t2 = 4;
    t3 = 7;
    __return_value = M_CalculadoraFinal_sumar_1(self, t2, t3);
    t4 = __return_value;
    resultado = t4;
    t8 = 6;
    t9 = (resultado > t8);
    if (!(t9)) goto L1;
    t5 = 10;
    t6 = (resultado + t5);
    return t6;
    L1:;
    t7 = 0;
    return t7;
    L2:;
    return 0;
}

int main() {
    CalculadoraFinal instancia;
    inicializar_CalculadoraFinal(&instancia);
    long long resultado = M_CalculadoraFinal_principal_1(&instancia);
    std::cout << "RESULTADO DEL EJECUTABLE: " << resultado << std::endl;
    return 0;
}
