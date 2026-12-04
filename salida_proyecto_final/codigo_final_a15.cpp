// Codigo nativo generado desde 3AC; objetivo: compilador g++ x86-64.
#include <iostream>
#include <cstdlib>
#include <cstdint>

struct PresupuestoPiscina {
};

void inicializar_PresupuestoPiscina(PresupuestoPiscina* self);
long long M_PresupuestoPiscina_calcularPresupuesto_1(PresupuestoPiscina* self, long long largo, long long ancho, long long profundidad, long long metrosPorLitro, long long litrosPorCubeta, long long precioCubeta, long long cubetasPromocion, long long cubetasPagadasPromo, long long precioManoObra);
long long M_PresupuestoPiscina_principal_1(PresupuestoPiscina* self);

void inicializar_PresupuestoPiscina(PresupuestoPiscina* self) {
}

long long M_PresupuestoPiscina_calcularPresupuesto_1(PresupuestoPiscina* self, long long largo, long long ancho, long long profundidad, long long metrosPorLitro, long long litrosPorCubeta, long long precioCubeta, long long cubetasPromocion, long long cubetasPagadasPromo, long long precioManoObra) {
    long long __return_value = 0;
    long long t1 = 0;
    long long areaFondo = 0;
    long long t2 = 0;
    long long t3 = 0;
    long long t4 = 0;
    long long t5 = 0;
    long long areaMuros = 0;
    long long t6 = 0;
    long long areaTotal = 0;
    long long t7 = 0;
    long long t8 = 0;
    long long t9 = 0;
    long long t10 = 0;
    long long litrosNecesarios = 0;
    long long t11 = 0;
    long long t12 = 0;
    long long t13 = 0;
    long long t14 = 0;
    long long cubetasNecesarias = 0;
    long long t15 = 0;
    long long promocionesCompletas = 0;
    long long t16 = 0;
    long long cubetasSueltas = 0;
    long long t17 = 0;
    long long t18 = 0;
    long long cubetasPagadas = 0;
    long long t19 = 0;
    long long costoMaterial = 0;
    long long t20 = 0;
    long long costoManoObra = 0;
    long long t21 = 0;
    long long presupuestoTotal = 0;
    t1 = (largo * ancho);
    areaFondo = t1;
    t2 = 2;
    t3 = (largo + ancho);
    t4 = (t2 * t3);
    t5 = (t4 * profundidad);
    areaMuros = t5;
    t6 = (areaFondo + areaMuros);
    areaTotal = t6;
    t7 = (areaTotal + metrosPorLitro);
    t8 = 1;
    t9 = (t7 - t8);
    if (metrosPorLitro == 0) { std::cerr << "Division por cero" << std::endl; std::exit(2); }
    t10 = (t9 / metrosPorLitro);
    litrosNecesarios = t10;
    t11 = (litrosNecesarios + litrosPorCubeta);
    t12 = 1;
    t13 = (t11 - t12);
    if (litrosPorCubeta == 0) { std::cerr << "Division por cero" << std::endl; std::exit(2); }
    t14 = (t13 / litrosPorCubeta);
    cubetasNecesarias = t14;
    if (cubetasPromocion == 0) { std::cerr << "Division por cero" << std::endl; std::exit(2); }
    t15 = (cubetasNecesarias / cubetasPromocion);
    promocionesCompletas = t15;
    if (cubetasPromocion == 0) { std::cerr << "Division por cero" << std::endl; std::exit(2); }
    t16 = (cubetasNecesarias % cubetasPromocion);
    cubetasSueltas = t16;
    t17 = (promocionesCompletas * cubetasPagadasPromo);
    t18 = (t17 + cubetasSueltas);
    cubetasPagadas = t18;
    t19 = (cubetasPagadas * precioCubeta);
    costoMaterial = t19;
    t20 = (areaTotal * precioManoObra);
    costoManoObra = t20;
    t21 = (costoMaterial + costoManoObra);
    presupuestoTotal = t21;
    std::cout << "Area del fondo (m2): ";
    std::cout << areaFondo;
    std::cout << std::endl;
    std::cout << "Area de los muros (m2): ";
    std::cout << areaMuros;
    std::cout << std::endl;
    std::cout << "Area total (m2): ";
    std::cout << areaTotal;
    std::cout << std::endl;
    std::cout << "Litros necesarios: ";
    std::cout << litrosNecesarios;
    std::cout << std::endl;
    std::cout << "Cubetas necesarias: ";
    std::cout << cubetasNecesarias;
    std::cout << std::endl;
    std::cout << "Cubetas pagadas con promocion: ";
    std::cout << cubetasPagadas;
    std::cout << std::endl;
    std::cout << "Costo del material (MXN): ";
    std::cout << costoMaterial;
    std::cout << std::endl;
    std::cout << "Costo de mano de obra (MXN): ";
    std::cout << costoManoObra;
    std::cout << std::endl;
    std::cout << "PRESUPUESTO TOTAL (MXN): ";
    std::cout << presupuestoTotal;
    std::cout << std::endl;
    return presupuestoTotal;
    return 0;
}

long long M_PresupuestoPiscina_principal_1(PresupuestoPiscina* self) {
    long long __return_value = 0;
    long long t22 = 0;
    long long largo = 0;
    long long t23 = 0;
    long long ancho = 0;
    long long t24 = 0;
    long long profundidad = 0;
    long long t25 = 0;
    long long metrosPorLitro = 0;
    long long t26 = 0;
    long long litrosPorCubeta = 0;
    long long t27 = 0;
    long long precioCubeta = 0;
    long long t28 = 0;
    long long cubetasPromocion = 0;
    long long t29 = 0;
    long long cubetasPagadasPromo = 0;
    long long t30 = 0;
    long long precioManoObra = 0;
    long long t31 = 0;
    long long total = 0;
    t22 = 30;
    largo = t22;
    t23 = 10;
    ancho = t23;
    t24 = 2;
    profundidad = t24;
    t25 = 2;
    metrosPorLitro = t25;
    t26 = 20;
    litrosPorCubeta = t26;
    t27 = 4500;
    precioCubeta = t27;
    t28 = 5;
    cubetasPromocion = t28;
    t29 = 4;
    cubetasPagadasPromo = t29;
    t30 = 100;
    precioManoObra = t30;
    __return_value = M_PresupuestoPiscina_calcularPresupuesto_1(self, largo, ancho, profundidad, metrosPorLitro, litrosPorCubeta, precioCubeta, cubetasPromocion, cubetasPagadasPromo, precioManoObra);
    t31 = __return_value;
    total = t31;
    return total;
    return 0;
}

int main() {
    PresupuestoPiscina instancia;
    inicializar_PresupuestoPiscina(&instancia);
    long long resultado = M_PresupuestoPiscina_principal_1(&instancia);
    std::cout << "RESULTADO DEL EJECUTABLE: " << resultado << std::endl;
    return 0;
}
