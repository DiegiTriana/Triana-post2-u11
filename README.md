# U11 - Post-Contenido 2: Refactorización Avanzada

## Objetivo

Refactorizar condicionales complejos (alta complejidad ciclomática) aplicando las técnicas de *Replace Conditional with Polymorphism* y *Guard Clauses*.

## Técnicas Aplicadas

1. **Replace Conditional with Polymorphism**:
   Se eliminó el bloque `switch` en el cálculo de envíos. En su lugar, se creó la interfaz `EstrategiaEnvio` con múltiples implementaciones (`EnvioEstandar`, `EnvioExpress`, `EnvioMismoDia`) y se utilizó el mapa de dependencias de Spring para inyectar dinámicamente las estrategias en `EnvioService`.

2. **Guard Clauses**:
   Se eliminó el *arrow code* (múltiples `if` anidados) en la función `aprobarCredito`. Las comprobaciones negativas ahora retornan anticipadamente, dejando el camino feliz al final de la función. Esto mejora drásticamente la legibilidad.

## Reflexión Open/Closed Principle
El patrón **Strategy** aplicado en `EnvioService` permite agregar nuevos tipos de envío (por ejemplo, `EnvioInternacional`) unicamente creando una nueva clase que implemente `EstrategiaEnvio` con su anotación de componente. No es necesario modificar la clase `EnvioService` existente, cumpliendo de manera estricta el principio *Open/Closed*.

## Métricas Comparativas SonarQube

| Métrica | Antes de Refactorizar | Después de Refactorizar |
| --- | --- | --- |
| **CC de `calcularEnvio`** | 5 | 1 |
| **CC de `aprobarCredito`** | 6 | 2 |

![alt text](image.png)
