// Codigo nativo generado desde 3AC; objetivo: compilador g++ x86-64.
#include <iostream>
#include <cstdlib>
#include <cstdint>

struct CicloFinal {
};

void inicializar_CicloFinal(CicloFinal* self);
long long M_CicloFinal_principal_1(CicloFinal* self);

void inicializar_CicloFinal(CicloFinal* self) {
}

long long M_CicloFinal_principal_1(CicloFinal* self) {
    long long __return_value = 0;
    long long t1 = 0;
    long long contador = 0;
    long long t4 = 0;
    long long t5 = 0;
    long long t2 = 0;
    long long t3 = 0;
    t1 = 0;
    contador = t1;
    L1:;
    t4 = 4;
    t5 = (contador < t4);
    if (!(t5)) goto L2;
    t2 = 1;
    t3 = (contador + t2);
    contador = t3;
    goto L1;
    L2:;
    return contador;
    return 0;
}

int main() {
    CicloFinal instancia;
    inicializar_CicloFinal(&instancia);
    long long resultado = M_CicloFinal_principal_1(&instancia);
    std::cout << "RESULTADO DEL EJECUTABLE: " << resultado << std::endl;
    return 0;
}
