# DOCUMENTO DE ESPECIFICACIÓN DE REQUERIMIENTOS DE SOFTWARE (SRS)
## SISTEMA INTEGRAL DE BIBLIOTECA - FACULTAD DE INGENIERÍA (FIT)
### UNIVERSIDAD AUTÓNOMA DE TAMAULIPAS (UAT)
#### Basado en el Estándar IEEE 830, Metodología Abbott y el Proyecto Base JavaFX MVC
**Código del Documento:** FIT-SRS-2026-BIB-01  
**Fecha de Emisión:** 2 de Octubre de 2026  
**Versión:** 2.0 (Definitiva con Observaciones de Comité Integradas)

---

# PARTE I: INTRODUCCIÓN A LA DOCUMENTACIÓN DE ESPECIFICACIÓN DE REQUISITOS (ESTÁNDAR IEEE 830 / PLANTILLA 2026)

## 1.1. Propósito del Documento y del Sistema
El presente Documento de Especificación de Requisitos de Software (SRS) tiene como propósito definir formalmente las funciones, límites, reglas de negocio y operatividad del **Sistema Integral de Biblioteca de la Facultad de Ingeniería (FIT - UAT)**. El software reemplaza el sistema legado inestable y los registros manuales en papel y hojas de cálculo de Excel, eliminando las discrepancias en el inventario, el descontrol en los préstamos y la falta de auditoría en sanciones económicas.

### Cuestionario de Definición del Propósito (Tabla 2 del Modelo)
Para asegurar que el propósito responda a las necesidades reales de los stakeholders, se aplicó el marco tripartito de pensamiento:

| Pregunta Guía | Tipo de Pensamiento | Propósito y Respuesta en el Contexto del Proyecto FIT |
| :--- | :---: | :--- |
| **¿Cuál es el problema principal que el sistema debe resolver?** | **Crítico** | Resolver la inconsistencia en los datos del inventario físico frente al digital, los congelamientos en mostrador entre clases, la pérdida de seguimiento en alumnos morosos y la falta de control estadístico sobre el acervo y uso de equipos de cómputo. |
| **¿Quién se beneficiará directamente del sistema y cómo?** | **Diseño** | **(1) Auxiliares de mostrador:** flujo ágil de préstamo express (< 1 minuto) guiado por semáforo visual; **(2) Jefatura de biblioteca:** auditoría total, reportes de rotación y control estricto de multas; **(3) Coordinadores de Civil, Industrial y Negocios:** métricas de demanda por materia para acreditación CACEI; **(4) Estudiantes y Docentes:** certidumbre de disponibilidad, renovación solo con matrícula y agilidad en cartas de no adeudo. |
| **¿Cuáles son los objetivos de negocio que debe cumplir?** | **Crítico / Diseño** | Minimizar la pérdida de libros en un 95%, reducir el tiempo de atención en ventanilla a menos de 1 minuto, automatizar el cobro exacto de multas ($20/día hábil), garantizar el arqueo de caja foliado por turno y controlar el acceso a salas y computadoras. |
| **¿Qué sucede actualmente sin este sistema?** | **Crítico / Diseño** | Se presentan filas de hasta 15 minutos en mostrador, el software anterior se traba, se recurre a libretas de papel de emergencia que generan duplicidad y registros fantasma, no hay alertas de morosidad y las cartas de no adeudo tardan hasta 3 días hábiles. |
| **¿Qué valor agregado aportará a la organización?** | **Crítico** | Trazabilidad unitaria de cada copia física mediante el **Sistema Decimal Dewey** y **Tarjetas con Folio Consecutivo Único**, transparencia financiera en multas cobradas, equidad en el préstamo y respaldo automatizado para titulación. |
| **¿El sistema reemplazará algún sistema existente?** | **Computacional** | Reemplaza en su totalidad al software antiguo de mostrador y las libretas de apoyo, operando sobre arquitectura modular Modelo - Vista - Controlador (MVC) en JavaFX con interfaces declarativas FXML. |
| **¿El propósito está expresado en términos comprensibles?** | **Diseño** | Sí, redactado en términos del dominio bibliotecario y académico universitario (préstamos, devoluciones, días hábiles, multas, Dewey, tarjetas, computadoras y lectores), sin tecnicismos innecesarios. |

---

## 1.2. Alcance del Proyecto (Técnica de Caja Negra)
El sistema gestionará integralmente las operaciones bibliográficas de la Facultad de Ingeniería (FIT - UAT), abarcando el acervo especializado de las coordinaciones de **Ingeniería Civil**, **Ingeniería Industrial**, **Licenciatura en Negocios y Tecnologías**, y el área de **Ciencias Básicas / Tronco Común**.

### Cuestionario para la Delimitación del Alcance (Tabla 3 del Modelo)
* **¿Cuáles son las funciones principales que el sistema debe incluir? (Listado inicial):**
  1. Ventanilla Express de Préstamos basada en escaneo dual (Matrícula + Folio de Tarjeta Dewey).
  2. Semáforo visual en tiempo real de estatus de lectores (Verde = Solvente, Rojo = Moroso/Adeudo, Amarillo = Límite alcanzado).
  3. Cálculo automatizado de fecha de devolución en **2 días hábiles** (omitiendo fines de semana; si se presta viernes o en fin de semana, se entrega martes).
  4. Módulo de Prórrogas / Renovaciones solicitadas **únicamente con la matrícula** (sin presentar el libro físico), con un límite estricto de hasta **2 prórrogas** (+2 días hábiles c/u).
  5. Recepción de devoluciones con cálculo automático de mora a **$20.00 pesos por día hábil de retraso** y activación de **regla de enfriamiento (cooldown de 1 día hábil)** para volver a pedir el mismo título.
  6. Catálogo bibliográfico organizado por **Clasificación Decimal Dewey**, con búsqueda por **palabras clave**, **recomendador automático de temas** e identificación del **Lector Actual**.
  7. Módulo de Recepción / Entrada a Biblioteca: captura de matrícula para **Consulta en Sala** o **Asignación de Computadora** con horas autorizadas y horario límite.
  8. Cobro de multas en ventanilla y condonación autorizada con motivo por Jefatura.
  9. Arqueo y Corte de Caja foliado por turno con exportación a archivo plano (.txt).
  10. Validación y emisión automática de la **Constancia Oficial de No Adeudo** para titulación y residencias.
* **¿Qué funciones quedan excluidas en esta versión del sistema?:**
  * Pasarelas de pago electrónico con tarjeta de crédito/débito en línea (los cobros son en efectivo en caja física).
  * Facturación electrónica CFDI ante el SAT.
  * Estantería inteligente robotizada mediante chips RFID (se utiliza lector de código de barras USB y tarjetas Dewey).
  * Múltiples sucursales foráneas (se circunscribe a la biblioteca del Campus Sur de la FIT).
  * Auto-préstamo desasistido sin validación del auxiliar de mostrador.

---

## 1.3. Glosario de Términos, Acrónimos y Abreviaturas (Tabla 4 del Modelo)

| Término / Acrónimo | Tipo de Pensamiento | Definición Operativa en el Sistema FIT |
| :--- | :---: | :--- |
| **Clasificación Dewey** | Computacional | Sistema numérico estándar internacional para catalogar libros por materia (ej. 624.15 Geotecnia, 658.5 Industrial, 382 Negocios, 515 Cálculo). |
| **Tarjeta de Préstamo** | Computacional | Documento físico de control asociado a cada copia individual de un libro, provisto de un **Folio Consecutivo Único** e irrepetible (`TARJ-0001`, `TARJ-0002`...). |
| **Plazo Hábil (2 Días)** | Crítico / Diseño | Período legal de préstamo a domicilio de 2 días laborales. Excluye sábados y domingos (si se pide viernes o fin de semana, vence el martes). |
| **Prórroga / Renovación**| Diseño | Extensión del plazo de préstamo por 2 días hábiles adicionales. Se solicita en mostrador **únicamente con la matrícula del alumno**, sin requerir la presencia física del libro. |
| **Límite de Prórrogas** | Crítico | Restricción reglamentaria: un préstamo solo puede prorrogarse un **máximo de 2 veces**. La tercera prórroga está estrictamente bloqueada. |
| **Cooldown (Enfriamiento)**| Crítico / Diseño| Regla de negocio que obliga al alumno a esperar al menos **1 día hábil** después de devolver un libro para poder volver a solicitar ese mismo título. |
| **Mora / Sanción** | Crítico | Penalización económica aplicada a razón de **$20.00 pesos por cada día hábil de retraso** en la entrega del material bibliográfico. |
| **Lector Actual** | Diseño | Atributo visible en catálogo que expone la matrícula y nombre del alumno que tiene prestado un ejemplar y su fecha límite de retorno. |
| **Recomendador de Temas**| Computacional | Motor de filtrado que sugiere las temáticas académicas más demandadas en la facultad para agilizar la localización de obras. |
| **Registro de Acceso** | Computacional | Bitácora de entrada a biblioteca capturada solo con matrícula, distinguiendo consulta en sala o asignación de PC por horas. |
| **Corte de Caja** | Crítico | Comprobante de balance foliado que consolida las multas cobradas en efectivo por un operador durante su turno. |
| **Carta de No Adeudo** | Crítico / Diseño | Certificación oficial obligatoria para iniciar trámites de titulación o residencias; su emisión se bloquea si el usuario tiene adeudos. |
| **MVC / FXML** | Computacional | Patrón arquitectónico Modelo-Vista-Controlador implementado en JavaFX mediante archivos declarativos XML y estilos CSS. |

---

## 1.4. Funcionalidades Incluidas y Excluidas (Tabla 5 del Modelo)

### Funcionalidades Incluidas (FI)
| Código | Función del Sistema | Objetivo de Negocio |
| :---: | :--- | :--- |
| **FI-01** | **Ventanilla Express de Préstamos** | Asignar libros físicos a lectores mediante lectura rápida de matrícula y tarjeta Dewey. |
| **FI-02** | **Semáforo Visual Operativo** | Identificar instantáneamente el estado del lector: Verde (Apto), Rojo (Moroso) y Amarillo (Tope). |
| **FI-03** | **Cálculo de Plazo de 2 Días Hábiles** | Computar la fecha de devolución brincando automáticamente fines de semana. |
| **FI-04** | **Gestión de Prórrogas Solo con Matrícula**| Conceder hasta 2 prórrogas (+2 días hábiles c/u) sin exigir el libro físico. |
| **FI-05** | **Recepción de Devoluciones** | Registrar retorno físico, actualizar estatus del ejemplar y activar regla de cooldown (1 día). |
| **FI-06** | **Cálculo Automático de Multa ($20/día)** | Generar sanción de $20 pesos diarios por día hábil de mora e inhabilitar al deudor. |
| **FI-07** | **Caja y Cobro en Ventanilla** | Registrar pago en efectivo de multas y desbloquear la cuenta del alumno. |
| **FI-08** | **Condonación Autorizada de Multas** | Permitir a la Jefatura condonar sanciones económicas con registro de justificación. |
| **FI-09** | **Catálogo Dewey con Lector Actual** | Consultar acervo con clasificación Dewey, estantes y estatus de quién lo tiene prestado. |
| **FI-10** | **Búsqueda por Palabras Clave y Temas** | Filtrar obras por palabras clave y seleccionar temas sugeridos por la facultad. |
| **FI-11** | **Recepción y Asignación de Cómputo** | Registrar acceso de alumnos por matrícula a sala o computadoras con horas asignadas. |
| **FI-12** | **Deshacer Último Préstamo (Reversión)** | Cancelar inmediatamente un préstamo erróneo restaurando inventario y cuotas. |
| **FI-13** | **Constancia Oficial de No Adeudo** | Auditar solvencia y expedir comprobante membretado oficial para titulación. |
| **FI-14** | **Corte de Caja Diario Foliado** | Emitir comprobante de arqueo de turno para entrega de valores a la Jefatura. |
| **FI-15** | **Reportes de Demanda por Carrera (CACEI)**| Generar métricas de uso desagregadas para Ingeniería Civil, Industrial y Negocios. |
| **FI-16** | **Exportación a Archivos de Texto (.txt)** | Guardar reportes, tickets de corte y constancias en archivos de texto con timestamp. |

### Funcionalidades Excluidas (FE)
* **FE-01:** Cobros electrónicos con terminal punto de venta bancaria o transferencias SPEI en línea.
* **FE-02:** Facturación electrónica timbrada ante el SAT.
* **FE-03:** Préstamo automático por reconocimiento facial o RFID en estantería inteligente.
* **FE-04:** Sincronización en la nube multi-campus (el sistema opera en la red local de la FIT).
* **FE-05:** Gestión de nómina del personal bibliotecario.

---

## 1.5. Límites del Sistema: Qué Entra y Qué Sale (Tabla 6 del Modelo)

```mermaid
flowchart LR
    subgraph Entradas["ELEMENTOS QUE ENTRAN AL SISTEMA"]
        E1["Escaneo de Matrícula de Alumno/Docente"]
        E2["Lectura de Tarjeta Dewey / Código de Ejemplar"]
        E3["Petición de Prórroga (Solo Matrícula)"]
        E4["Selección de Servicio: Sala o PC con Horas"]
        E5["Criterios de Búsqueda / Palabras Clave"]
        E6["Registro de Pago en Efectivo de Multa"]
        E7["Justificación de Condonación (Jefatura)"]
    end

    subgraph Nucleo["SISTEMA INTEGRAL DE BIBLIOTECA (FIT - UAT)"]
        N1["Motor de Reglas de Negocio (RN-01 a RN-10)"]
        N2["Algoritmo de Días Hábiles (2 Días / Excluye Fines)"]
        N3["Gestor de Tarjetas Consecutivas y Dewey"]
        N4["Control de Prórrogas (Máx 2) y Cooldown (1 Día)"]
        N5["Módulo de Cómputo y Temporizador"]
        N6["Caja y Arqueo de Turno"]
    end

    subgraph Salidas["ELEMENTOS QUE SALEN DEL SISTEMA"]
        S1["Semáforo Visual (Verde / Rojo / Amarillo)"]
        S2["Comprobante Virtual de Préstamo con Fecha Límite"]
        S3["Alerta de Bloqueo por Multa ($20/día hábil)"]
        S4["Constancia Oficial de No Adeudo (Titulación)"]
        S5["Ticket de Corte de Caja Foliado (.txt)"]
        S6["Reporte de Demanda por Carrera (CACEI)"]
        S7["Asignación de PC con Hora Límite de Entrega"]
    end

    Entradas --> Nucleo
    Nucleo --> Salidas
```

---

## 1.6. Reglas de Negocio (RN) y Restricciones del Sistema (RS) (Tabla 7 del Modelo)

### Reglas de Negocio Oficiales (RN)
* **RN-01 (Cuota Máxima):** Alumnos tienen un límite estricto de hasta **3 libros simultáneos**; docentes hasta **5 libros**.
* **RN-02 (Plazo Base de 2 Días Hábiles):** El préstamo dura **2 días hábiles**. Fines de semana no cuentan:
  * Préstamo en **viernes** $\rightarrow$ se regresa el **martes**.
  * Préstamo en **fin de semana (sábado/domingo)** $\rightarrow$ se regresa el **martes**.
  * Préstamo en **jueves** $\rightarrow$ se regresa el **lunes**.
* **RN-03 (Exclusión de Consulta Interna / Sala):** Los libros catalogados con Dewey de "Reserva" o "Consulta Interna" (normas técnicas de construcción, códigos SCT, leyes aduaneras) tienen estrictamente prohibida la salida a domicilio.
* **RN-04 (Tasa de Multa Actualizada):** Por cada día hábil de retraso en la entrega de un libro se acumula una multa de **$20.00 pesos diarios**.
* **RN-05 (Bloqueo Automático por Adeudo):** El sistema bloquea de manera inmediata cualquier nuevo préstamo si el usuario presenta cualquier saldo pendiente de multa.
* **RN-06 (Prórrogas Limitadas a 2):**
  * Se tramitan **únicamente con la matrícula del alumno** (sin traer el libro físico).
  * Cada prórroga otorga **2 días hábiles adicionales**.
  * El sistema prohíbe una 3ra prórroga; al llegar a `2 de 2`, el alumno debe entregar el libro.
* **RN-07 (Regla de Cooldown / Enfriamiento):** Tras devolver un libro, debe transcurrir al menos **1 día hábil** para que el mismo estudiante pueda volver a solicitar el mismo título (evita monopolio de libros).
* **RN-08 (Folio Único Consecutivo de Tarjeta):** Toda copia física se identifica con un folio consecutivo irrepetible (`TARJ-0001`, `TARJ-0002`...) que respalda su ficha Dewey.
* **RN-09 (Control de Cómputo por Horas):** El acceso a equipos de cómputo se otorga por matrícula fijando horas límite (1 a 4 horas).
* **RN-10 (Condición de No Adeudo para Titulación):** Ningún estudiante puede titularse ni iniciar residencias si tiene libros prestados o multas sin liquidar.

### Restricciones del Sistema (RS)
* **RS-01:** Implementado en lenguaje **Java**, compatible con OpenJDK 21+ y Eclipse IDE.
* **RS-02:** Interfaz gráfica desarrollada en **JavaFX con FXML y estilos CSS** bajo el patrón **MVC**.
* **RS-03:** Compatibilidad absoluta con lectores ópticos de código de barras USB tipo pistola.
* **RS-04:** Cobro de multas estrictamente manual en ventanilla (no pasarelas bancarias en línea).
* **RS-05:** Persistencia local de datos y exportación de reportes y tickets en formato texto (.txt).

---

## 1.7. Usuarios y Actores Involucrados (Tabla 8 del Modelo)

| Actor / Rol | Descripción en la Organización | Principales Responsabilidades |
| :--- | :--- | :--- |
| **Auxiliar de Mostrador** | Personal operativo de ventanilla (Mariana Rojas). | Registrar préstamos express (< 1 min), recepcionar devoluciones, aplicar prórrogas solo con matrícula, cobrar multas en efectivo y emitir corte de caja. |
| **Administrativo de Biblioteca**| Personal técnico de catálogo (Jesus Vázquez). | Catalogar libros bajo sistema Dewey, generar tarjetas físicas con folio único, actualizar estado a "En Reparación" y conciliar existencias. |
| **Jefa de Biblioteca** | Responsable directiva del acervo (Getsel Giadans). | Supervisar auditorías, condonar multas justificadas, validar firmas de corte de caja y emitir constancias oficiales de no adeudo. |
| **Coordinador de Carrera** | Directores de Ingeniería Civil, Industrial y Negocios. | Consultar estadísticas de demanda por asignatura, verificar cumplimiento bibliográfico ante CACEI y solicitar compras de acervo. |
| **Lector (Alumno / Docente)** | Comunidad universitaria de la FIT. | Consultar catálogo y lector actual, solicitar material, renovar préstamos con su matrícula y solicitar cartas de no adeudo. |

---

## 1.8. Impacto en los Procesos Actuales (Tabla 9 del Modelo)

| Proceso | Situación Actual (Problemática) | Impacto Esperado con el Nuevo Sistema |
| :--- | :--- | :--- |
| **Préstamo de Libros** | Sistema lento, se traba entre clases; captura manual en libretas; 15 min de fila. | **Ventanilla Express en menos de 1 minuto** con semáforo visual y cálculo automático de 2 días hábiles. |
| **Renovaciones** | El alumno debía cargar físicamente con los libros pesados hasta la biblioteca. | **Prórroga solo con la matrícula** en segundos, con control estricto de máximo 2 renovaciones. |
| **Gestión de Morosos** | Revisión manual cruzando Excel y libretas; deudores extraviados. | **Bloqueo automático en pantalla (Semáforo Rojo)** ante cualquier multa pendiente ($20/día). |
| **Devolución de Material** | Pérdida de control si el libro devuelto estaba dañado; cálculo manual de multas. | Registro inmediato de condición (*Disponible* / *En Reparación*), cobro de mora y activación de **cooldown de 1 día**. |
| **Consulta de Catálogo** | Incertidumbre; alumnos hacían fila solo para que les dijeran "ya se lo llevaron". | **Catálogo Dewey con Lector Actual**, búsqueda por palabras clave y recomendador de temas. |
| **Acceso a Cómputo** | Uso sin registro de tiempo; disputas por equipos. | **Recepción con matrícula**, asignación de PC (`PC-01` a `15`) y horario límite en horas. |
| **Trámite de Titulación** | Peregrinaje de 3 días para conseguir firmas y sellos de no adeudo. | **Emisión digital instantánea de Carta de No Adeudo** si el alumno está 100% libre de pendientes. |
| **Corte de Turno** | Fichas de papel sueltas con riesgo de descuadres financieros. | **Ticket de corte de caja foliado** emitido al cierre de turno con total exacto en efectivo. |

---

## 1.9. Datos que Manejará el Sistema (Tabla 10 del Modelo)

| Categoría de Datos | Información Gestionada y Estructura |
| :--- | :--- |
| **Usuarios / Lectores** | Matrícula (ID único), Nombre, Apellido, Correo Institucional, Carrera (Civil, Industrial, Negocios, Tronco Común), Tipo (Alumno/Docente), Semestre, Estado Disciplinario y Semáforo. |
| **Libros (Obras)** | ISBN (ID único), Clasificación Dewey, Título, Autor, Editorial, Año, Carrera Asignada, Palabras Clave, Indicador de Consulta Interna (Reserva) y Ubicación en Estante. |
| **Ejemplares (Copias Físicas)**| Código de Barras Único, **Folio de Tarjeta Dewey Consecutivo** (`TARJ-XXXX`), Número de Copia, Estado Físico (`Disponible`, `Prestado`, `En Reparación`, `Consulta Interna`) y Referencia a Lector Actual. |
| **Transacciones de Préstamo** | Folio de Préstamo, Matrícula de Usuario, Ejemplar/Tarjeta, Fecha de Salida, Fecha Límite (2 días hábiles), Fecha Real de Devolución, Contador de Prórrogas (0, 1 o 2) y Operador Responsable. |
| **Multas y Sanciones** | Folio de Multa, Préstamo Origen, Usuario, Días Hábiles de Retraso, Monto Acumulado ($20/día), Estado (`Pendiente`, `Pagada`, `Condonada`), Fecha de Pago y Cajero. |
| **Control de Acceso / Cómputo**| Folio de Acceso, Matrícula, Tipo de Servicio (`Sala` o `Computadora`), Número de PC asignada, Horas Concedidas, Hora de Entrada, Hora Límite y Estado de Sesión. |
| **Corte de Caja** | Folio de Corte, Fecha/Hora, Operador de Turno, Detalle de Multas Cobradas y Total en Efectivo. |

---

## 1.10. Criterios de Aceptación Básicos (Tabla 11 del Modelo)

| ID | Criterio de Aceptación Básico |
| :---: | :--- |
| **CA-01** | El sistema debe registrar un préstamo express asociando matrícula y tarjeta Dewey en menos de 1 segundo. |
| **CA-02** | El sistema debe calcular automáticamente la fecha de entrega en 2 días hábiles, omitiendo sábados y domingos (si se saca viernes se devuelve martes). |
| **CA-03** | El sistema debe permitir registrar prórrogas acudiendo únicamente con la matrícula del alumno (máximo 2 prórrogas). |
| **CA-04** | El sistema debe rechazar una tercera prórroga e impedir renovar préstamos que ya se encuentren vencidos con mora. |
| **CA-05** | El sistema debe bloquear inmediatamente nuevos préstamos a lectores que mantengan multas pendientes sin liquidar. |
| **CA-06** | El sistema debe calcular la sanción económica a razón exacta de $20.00 pesos por cada día hábil de retraso. |
| **CA-07** | El sistema debe impedir que un usuario vuelva a pedir el mismo título el mismo día en que lo devolvió (cooldown de 1 día hábil). |
| **CA-08** | El sistema debe permitir registrar visitantes por matrícula asignando computadoras con horas autorizadas. |
| **CA-09** | El catálogo debe mostrar las obras con clasificación Dewey, palabras clave, recomendaciones temáticas y quién tiene prestada cada copia. |
| **CA-10** | El sistema debe bloquear la expedición de Cartas de No Adeudo a usuarios con pendientes y generarla membretada a usuarios solventes. |

---

## 1.11. Marco Cognitivo en el SRS (Tablas 12 y 13 del Modelo)

| Actividad de Requisitos | Pensamiento Crítico | Pensamiento de Diseño | Pensamiento Computacional |
| :--- | :--- | :--- | :--- |
| **Definición del Propósito** | Identifica el cuello de botella real en ventanilla y audita las multas. | Centra la solución en reducir las filas y el estrés entre clases. | Modela objetivos medibles: atención < 1 min, cálculo de mora $20/día. |
| **Delimitación del Alcance** | Descarta cobros bancarios en línea o RFID por falta de presupuesto. | Prioriza atajos de teclado Enter/Esc y semáforos de lectura rápida. | Estructura el software en 7 módulos independientes y complementarios. |
| **Reglas de Negocio** | Fija límites equitativos (máx 2 prórrogas y cooldown de 1 día). | Facilita renovaciones sin obligar al alumno a cargar el libro físico. | Traduce políticas a algoritmos de días hábiles y tablas hash de cooldown. |
| **Identificación de Datos** | Distingue una obra bibliográfica (ISBN) de sus copias físicas (Tarjetas). | Muestra al alumno la ubicación en estante y quién tiene la copia. | Diseña entidades relacionales con llaves foráneas y tipos enumerados. |
| **Criterios de Aceptación** | Verifica que las multas y cortes cuadren al centavo ante auditorías. | Asegura que el operador pueda corregir errores con "Deshacer último". | Formula pruebas unitarias y de integración bajo sintaxis Gherkin. |

---

# PARTE II: MODELADO DE REQUISITOS Y CASOS DE USO MEDIANTE LA METODOLOGÍA ABBOTT

## 2.1. Metodología Abbott y Enfoque Gramatical
Siguiendo las directrices del **Capítulo 3 (pp. 86-133)**, se procesó la narrativa obtenida en las entrevistas aplicando la analogía del *"Guion de Cine"* para los Casos de Uso y el *"Plano de Ingeniería"* para el diseño estructural, donde:
* **Sustantivos $\rightarrow$ Clases / Actores / Entidades:** Alumno, Auxiliar, Jefa, Coordinador, Libro, Tarjeta, Préstamo, Multa, Computadora.
* **Verbos $\rightarrow$ Métodos / Casos de Uso:** Escanear, Validar, Prestar, Prorrogar, Devolver, Cobrar, Condonar, Asignar, Generar Carta.
* **Adjetivos $\rightarrow$ Atributos / Estados:** Activo, Moroso, Disponible, En Reparación, Consulta Interna, Vencido, Pagada.

---

## 2.2. Análisis Gramatical de Oraciones (Sujeto + Verbo + Objeto)

| # | Oración Extraída de la Entrevista | Sujeto (Actor) | Acción (Verbo) | Objeto (Entidad sobre la que actúa) |
|---|---|---|---|---|
| 1 | El Auxiliar escanea la matrícula del estudiante. | Auxiliar | escanea | Matrícula de Usuario |
| 2 | El sistema valida el semáforo disciplinario y multas. | Sistema | valida | Estatus y Adeudos del Lector |
| 3 | El Auxiliar captura el folio de la tarjeta Dewey del libro. | Auxiliar | captura | Folio de Tarjeta / Ejemplar |
| 4 | El sistema calcula la fecha de entrega en 2 días hábiles. | Sistema | calcula | Fecha Límite (Omite Fines de Semana) |
| 5 | El Auxiliar registra el préstamo de la obra. | Auxiliar | registra | Préstamo de Ejemplar |
| 6 | El Auxiliar revierte el último préstamo registrado por error. | Auxiliar | revierte | Última Transacción (Deshacer) |
| 7 | El Alumno solicita prórroga presentando solo su matrícula. | Alumno | solicita | Prórroga (Sin Libro Físico) |
| 8 | El sistema verifica que el préstamo tenga menos de 2 prórrogas. | Sistema | verifica | Límite de Renovaciones (Máx 2) |
| 9 | El sistema añade 2 días hábiles a la fecha de vencimiento. | Sistema | añade | 2 Días Hábiles Adicionales |
| 10 | El Auxiliar recibe el libro físico en devolución. | Auxiliar | recibe | Devolución de Ejemplar |
| 11 | El sistema calcula los días hábiles de mora y genera la multa. | Sistema | calcula y genera | Sanción de $20.00 Pesos por Día |
| 12 | El sistema activa el cooldown de 1 día hábil para ese título. | Sistema | activa | Regla de Enfriamiento (1 Día) |
| 13 | El Auxiliar cobra la multa en efectivo en ventanilla. | Auxiliar | cobra | Multa Pendiente |
| 14 | La Jefa de Biblioteca condona una sanción justificada. | Jefa | condona | Multa por Causa Médica/Académica |
| 15 | El Visitante registra su entrada con matrícula para sala o PC. | Visitante | registra | Acceso a Biblioteca |
| 16 | El sistema asigna equipo de cómputo y horas límite de uso. | Sistema | asigna | Computadora y Horas de Sesión |
| 17 | El Alumno busca libros por palabras clave y temas sugeridos. | Alumno | busca | Catálogo por Palabras Clave |
| 18 | El sistema muestra el lector actual que posee la copia física. | Sistema | muestra | Información de Lector Actual |
| 19 | El Administrativo marca un ejemplar dañado En Reparación. | Administrativo | actualiza | Estado Físico de Ejemplar |
| 20 | El sistema emite la constancia oficial de no adeudo al alumno limpio.| Sistema | emite | Constancia de No Adeudo para Titulación|
| 21 | El Auxiliar cierra el turno y emite el corte de caja foliado. | Auxiliar | emite | Corte de Caja de Turno (.txt) |
| 22 | El Coordinador consulta las métricas de demanda por carrera. | Coordinador | consulta | Estadísticas de Circulación CACEI |

---

## 2.3. Análisis Cognitivo de los Elementos Extraídos (Tabla 14 del Modelo)

| Elemento Analizado | Pensamiento Crítico | Pensamiento de Diseño | Pensamiento Computacional |
| :--- | :--- | :--- | :--- |
| **Sujetos (Actores)** | Distingue entre operadores de mostrador, directivos con permisos de condonación, coordinadores y lectores. | Comprende el apuro del alumno entre clases y simplifica la interacción a solo ingresar matrícula. | Abstrae a los actores en clases con herencia y roles: `Usuario`, `Alumno`, `Docente`, `Operador`. |
| **Verbos (Funcionalidades)** | Discrimina transacciones principales de validaciones obligatorias (`<<include>>`) y extensiones (`<<extend>>`). | Diseña pantallas fluidas con atajos Enter/Esc y botones de acción accesibles. | Descompone los procesos en métodos atómicos: `validarPrestamo()`, `aplicarProrroga()`, `calcularMora()`. |
| **Objetos (Entidades)** | Entiende que un libro tiene ISBN, pero cada copia física tiene una tarjeta Dewey consecutiva única. | Expone en pantalla quién tiene prestado el libro y en qué estante se localiza. | Modela estructuras de datos relacionales, listas observables `ObservableList` y diccionarios de datos. |

---

## 2.4. Identificación y Clasificación de Actores

1. **Auxiliar de Mostrador (Operador de Ventanilla):** Actor primario encargado del registro de préstamos, recepción de devoluciones, aplicación de prórrogas solo con matrícula, cobro de multas y corte de turno.
2. **Administrativo de Biblioteca:** Responsable del catálogo, asignación de clasificaciones Dewey y tarjetas físicas, y mantenimiento del acervo (*En Reparación*).
3. **Jefa de Biblioteca:** Responsable de auditorías, reportes globales, emisión de constancias de titulación y condonación autorizada de multas.
4. **Coordinador Académico (Civil / Industrial / Negocios):** Consulta la demanda bibliográfica por materia para acreditar planes de estudio ante CACEI.
5. **Lector (Alumno / Docente):** Beneficiario del préstamo, consultas de catálogo, renovación sin libro físico y solicitante de no adeudo.
6. **Visitante de Biblioteca:** Usuario que acude a recepción a registrarse con matrícula para lectura en sala o asignación de PC.

---

## 2.5. Identificación de Casos de Uso y Relaciones UML

| Acción Identificada | Caso de Uso | Tipo de Relación | Caso Relacionado | Justificación |
|---|---|---|---|---|
| Registrar salida con tarjeta Dewey | **CU-01 Registrar Préstamo Express** | Caso Principal | - | Núcleo transaccional de ventanilla. |
| Validar reglas de usuario | **CU-02 Validar Reglas de Préstamo** | `<<include>>` | CU-01 | Obligatorio para auditar cupo, adeudo y cooldown. |
| Verificar restricción de sala | **CU-03 Verificar Consulta Interna** | `<<include>>` | CU-01 | Obligatorio por regla RN-03 (Reserva no sale). |
| Calcular plazo en 2 días hábiles | **CU-04 Calcular Vencimiento Hábil** | `<<include>>` | CU-01, CU-06 | Computa fecha saltándose sábados y domingos. |
| Revertir error inmediato | **CU-05 Deshacer Último Préstamo** | `<<extend>>` | CU-01 | Condicional si el operador presiona el botón Deshacer. |
| Tramitar prórroga con matrícula | **CU-06 Aplicar Prórroga de Préstamo**| Caso Principal | - | Añade 2 días hábiles sin requerir el libro físico. |
| Validar límite de 2 prórrogas | **CU-07 Validar Máximo 2 Prórrogas** | `<<include>>` | CU-06 | Obligatorio: prohíbe renovar por 3ra ocasión. |
| Recepcionar libro físico | **CU-08 Registrar Devolución** | Caso Principal | - | Cierra el ciclo del préstamo. |
| Calcular multa a $20/día | **CU-09 Calcular Multa por Mora** | `<<include>>` | CU-08 | Si fecha retorno > límite, calcula días hábiles * $20. |
| Activar espera de 1 día | **CU-10 Activar Cooldown de Título** | `<<include>>` | CU-08 | Fija fecha para impedir préstamo inmediato reincidente. |
| Cobrar multa en ventanilla | **CU-11 Cobrar Multa en Caja** | Caso Principal | - | Cobra efectivo, libera usuario y suma a corte de caja. |
| Condonar multa por jefatura | **CU-12 Condonar Multa** | Caso Principal | - | Exclusivo de Jefatura con motivo formal. |
| Registrar acceso y computadoras | **CU-13 Registrar Entrada y Cómputo** | Caso Principal | - | Captura matrícula para sala o asigna PC por horas. |
| Liberar equipo de cómputo | **CU-14 Finalizar Sesión Cómputo** | `<<extend>>` | CU-13 | Libera la computadora al terminar las horas. |
| Buscar en acervo Dewey | **CU-15 Consultar Catálogo Dewey** | Caso Principal | - | Búsqueda por palabras clave, temas y lector actual. |
| Expedir carta de titulación | **CU-16 Generar Carta de No Adeudo** | Caso Principal | - | Audita 0 adeudos y emite documento membretado. |
| Realizar arqueo de caja | **CU-17 Emitir Corte de Caja de Turno**| Caso Principal | - | Consolida ingresos de multas del turno en archivo .txt. |
| Consultar demanda por carrera | **CU-18 Consultar Métricas CACEI** | Caso Principal | - | Estadísticas para Civil, Industrial y Negocios. |

---

## 2.6. Especificación Detallada de Casos de Uso (Plantillas Estándar)

### CU-01: Registrar Préstamo Express con Tarjeta Dewey
| Campo | Descripción |
| :--- | :--- |
| **Identificador** | **CU-01** |
| **Nombre** | Registrar Préstamo Express con Tarjeta Dewey |
| **Actor Principal** | Auxiliar de Mostrador |
| **Objetivo** | Entregar en préstamo un libro calculando fecha de entrega en 2 días hábiles y asociando la tarjeta Dewey única. |
| **Descripción** | El auxiliar escanea la matrícula del lector y la tarjeta/código del ejemplar. El sistema valida cuotas, morosidad, cooldown y restricción de reserva, asignando fecha límite brincando fines de semana. |
| **Precondiciones** | Lector activo en Servicios Escolares. Ejemplar físico disponible. |
| **Flujo Principal** | 1. El operador escanea la matrícula del lector.<br>2. El sistema busca al lector y evalúa su semáforo operativo.<br>3. El operador escanea el código o folio de la tarjeta Dewey (`TARJ-XXXX`).<br>4. El sistema incluye CU-02 (Validar Reglas) y CU-03 (Verificar Consulta Interna).<br>5. El sistema incluye CU-04 (Calcular Vencimiento Hábil en 2 días hábiles).<br>6. El sistema cambia el estado del ejemplar a `PRESTADO`, almacena la referencia del Lector Actual y emite comprobante virtual en pantalla.<br>7. El operador entrega el ejemplar con la fecha límite estipulada. |
| **Flujos Alternativos** | **3a. Usuario Moroso (RN-05):** Semáforo Rojo en pantalla; alerta adeudo de multa y bloquea la operación.<br>**3b. Límite Alcanzado (RN-01):** Semáforo Amarillo; lector tiene 3 libros (o 5 docente); no se autoriza.<br>**4a. Consulta Interna (RN-03):** El libro es de reserva/sala; sistema rechaza salida a domicilio.<br>**4b. Cooldown Activo (RN-07):** El lector devolvió este mismo libro hoy; sistema exige esperar 1 día hábil. |
| **Postcondiciones** | Disminuye inventario disponible; se genera registro de préstamo con fecha estipulada. |
| **Prioridad** | **Alta (Crítica)** |

---

### CU-06: Aplicar Prórroga de Préstamo (Solo con Matrícula)
| Campo | Descripción |
| :--- | :--- |
| **Identificador** | **CU-06** |
| **Nombre** | Aplicar Prórroga de Préstamo (Solo con Matrícula) |
| **Actor Principal** | Alumno / Auxiliar de Mostrador |
| **Objetivo** | Renovar el plazo de entrega por 2 días hábiles adicionales sin que el estudiante deba traer el libro físico. |
| **Descripción** | El alumno acude al mostrador y proporciona únicamente su matrícula. El sistema consulta sus préstamos vigentes, valida que no haya alcanzado el tope de 2 prórrogas y añade 2 días hábiles a la fecha límite. |
| **Precondiciones** | El alumno debe tener un préstamo activo vigente (no vencido con mora). |
| **Flujo Principal** | 1. El operador teclea la matrícula del alumno en la pestaña de Prórrogas.<br>2. El sistema despliega la lista de libros activos con el número de prórrogas utilizadas (`0 de 2`, `1 de 2`).<br>3. El operador selecciona el libro a renovar y presiona "Otorgar Prórroga".<br>4. El sistema incluye CU-07 validando que `numeroProrrogas < 2`.<br>5. El sistema incluye CU-04 sumando 2 días hábiles a la fecha límite actual.<br>6. El sistema incrementa el contador de prórrogas y notifica la nueva fecha de devolución. |
| **Flujos Alternativos** | **4a. Límite de 2 Prórrogas Agotadas (RN-06):** El sistema bloquea el botón y emite mensaje: *"Límite máximo de 2 prórrogas alcanzado; debe devolver el ejemplar físicamente a biblioteca"**.<br>**4b. Préstamo Vencido con Multa:** El sistema rechaza la prórroga indicando que el libro ya causó mora. |
| **Postcondiciones** | La fecha de vencimiento se extiende en 2 días hábiles y el contador queda en `1/2` o `2/2`. |
| **Prioridad** | **Alta** |

---

### CU-08: Registrar Devolución y Cooldown de 1 Día
| Campo | Descripción |
| :--- | :--- |
| **Identificador** | **CU-08** |
| **Nombre** | Registrar Devolución y Cooldown de 1 Día |
| **Actor Principal** | Auxiliar de Mostrador |
| **Objetivo** | Recibir la copia física devuelta, registrar condición física, tasar multa si hubo mora y activar enfriamiento. |
| **Descripción** | El operador lee el folio de tarjeta o código del libro devuelto. El sistema calcula si hubo retraso en días hábiles; de existir, aplica multa de $20 pesos diarios. Registra la fecha para exigir 1 día hábil de enfriamiento. |
| **Precondiciones** | El ejemplar debe figurar en préstamo activo. |
| **Flujo Principal** | 1. El auxiliar escanea la tarjeta Dewey o código del libro.<br>2. El sistema recupera la transacción activa y compara la fecha de retorno con la fecha límite.<br>3. Si la entrega es a tiempo, fija estado `DEVUELTO_A_TIEMPO`.<br>4. Si hay demora, incluye CU-09 calculando días hábiles * $20.00 pesos, genera la `Multa` y bloquea al usuario.<br>5. El sistema incluye CU-10 registrando la fecha de devolución para la regla de cooldown (1 día hábil).<br>6. El ejemplar se reincorpora a estantería como `Disponible` (o `En Reparación` si presenta daño). |
| **Postcondiciones** | El libro se desvincula del usuario; si hubo retraso, se asienta la deuda en caja. |
| **Prioridad** | **Alta** |

---

### CU-13: Registrar Entrada a Biblioteca y Asignación de Computadoras
| Campo | Descripción |
| :--- | :--- |
| **Identificador** | **CU-13** |
| **Nombre** | Registrar Entrada a Biblioteca y Asignación de Computadoras |
| **Actor Principal** | Visitante (Alumno/Docente) / Auxiliar |
| **Objetivo** | Controlar la asistencia por matrícula y regular el tiempo de uso de las computadoras del centro de cómputo. |
| **Descripción** | El usuario proporciona su matrícula al entrar. Si va a cubículos o mesas de lectura, se asienta como Consulta en Sala. Si requiere equipo de cómputo, se le asigna una PC (`PC-01` a `15`) y tiempo en horas (1 a 4 horas). |
| **Precondiciones** | Matrícula válida registrada en la base institucional. |
| **Flujo Principal** | 1. El usuario proporciona su matrícula en recepción.<br>2. Se selecciona el tipo de servicio: Consulta en Sala o Uso de Computadora.<br>3. Si es Computadora, se elige el número de PC y las horas autorizadas (ej. 2 horas).<br>4. El sistema calcula la hora límite de entrega del equipo (`horaEntrada + horasAsignadas`).<br>5. Se registra la sesión activa en el monitor de recepción. |
| **Postcondiciones** | Queda registrada la visita y el equipo de cómputo figura como ocupado con horario límite. |
| **Prioridad** | **Media-Alta** |

---

### CU-16: Generar Carta Oficial de No Adeudo para Titulación
| Campo | Descripción |
| :--- | :--- |
| **Identificador** | **CU-16** |
| **Nombre** | Generar Carta Oficial de No Adeudo para Titulación |
| **Actor Principal** | Jefa de Biblioteca / Administrativo |
| **Objetivo** | Validar la solvencia bibliográfica de un egresado y emitir la constancia membretada requerida para titulación. |
| **Descripción** | El sistema audita que el alumno tenga 0 libros prestados y $0.00 pesos en multas pendientes. Si cumple, emite el documento oficial membretado; si debe algo, bloquea la expedición y desglosa los adeudos. |
| **Precondiciones** | El alumno debe estar registrado en el padrón de la FIT. |
| **Postcondiciones** | Constancia oficial emitida con firma digital de la Jefatura. |
| **Prioridad** | **Alta** |

---

## 2.7. Especificación Detallada de Requisitos Funcionales (RF)

| ID | Nombre del Requisito Funcional | Descripción Técnica Detallada |
| :---: | :--- | :--- |
| **RF-01** | **Lectura Rápida y Semáforo Visual** | El sistema deberá permitir la captura por lector de código de barras de la matrícula del lector y presentar de inmediato un semáforo visual: Verde (solvente), Rojo (moroso por multas) y Amarillo (límite de libros alcanzado). |
| **RF-02** | **Plazo de 2 Días Hábiles** | El sistema deberá calcular la fecha de entrega de todo préstamo ordinario a 2 días hábiles, saltándose sábados y domingos (si sale viernes, se devuelve martes; si sale en fin de semana, se devuelve martes) (RN-02). |
| **RF-03** | **Control de Cuota por Tipo de Usuario** | El sistema deberá impedir préstamos si un alumno ya cuenta con 3 libros o un docente con 5 libros en su poder (RN-01). |
| **RF-04** | **Restricción de Libros de Consulta Interna**| El sistema deberá denegar la salida a domicilio de cualquier ejemplar catalogado como Reserva o Consulta Interna (normas, planos, leyes aduaneras) (RN-03). |
| **RF-05** | **Bloqueo Inmediato por Multas Pendientes** | El sistema deberá bloquear automáticamente cualquier intento de préstamo a usuarios con saldo deudor de multas sin liquidar (RN-05). |
| **RF-06** | **Prórrogas Solo con Matrícula (Sin Libro)** | El sistema deberá permitir renovar un préstamo activo solicitándolo en mostrador únicamente con la matrícula del estudiante, sin requerir el libro físico en ventanilla (RN-06). |
| **RF-07** | **Límite Estricto de 2 Prórrogas** | El sistema deberá controlar que ningún préstamo reciba más de 2 prórrogas. Concluida la segunda prórroga (+2 días c/u), el sistema deberá bloquear renovaciones y exigir la devolución física (RN-06). |
| **RF-08** | **Reversión Inmediata (Deshacer Préstamo)** | El sistema deberá contar con un botón "Deshacer último" que permita revertir instantáneamente un préstamo registrado por error, liberando el libro y la cuota del lector (CA-03). |
| **RF-09** | **Cálculo de Multa a $20/Día Hábil** | Al registrar la devolución, si la fecha de retorno excede la fecha límite, el sistema deberá calcular la multa multiplicando los días hábiles de mora por $20.00 pesos (RN-04). |
| **RF-10** | **Regla de Enfriamiento (Cooldown 1 Día)** | Tras registrar la devolución de un libro, el sistema deberá impedir que ese mismo lector vuelva a solicitar el mismo título antes de transcurrir 1 día hábil (RN-07). |
| **RF-11** | **Gestión de Condición del Ejemplar** | El sistema deberá permitir registrar el estado de retorno de un libro como "Disponible" o "En Reparación" si presenta deterioro físico. |
| **RF-12** | **Caja y Cobro de Multas en Mostrador** | El sistema deberá permitir registrar el cobro en efectivo de multas pendientes, actualizando el estatus a "Pagada" y desbloqueando la cuenta del alumno en tiempo real. |
| **RF-13** | **Condonación Exclusiva de Jefatura** | El sistema deberá restringir la condonación de sanciones económicas exclusivamente a la Jefa de Biblioteca mediante captura de motivo justificado. |
| **RF-14** | **Registro de Entrada a Biblioteca** | El sistema deberá capturar la asistencia de usuarios en recepción únicamente con su matrícula, permitiendo elegir Consulta en Sala o Cómputo (RN-09). |
| **RF-15** | **Asignación de Computadoras por Horas** | El sistema deberá asignar números de equipo (`PC-01` a `15`) y bloques de horas (1 a 4 horas), calculando la hora límite de entrega de la computadora. |
| **RF-16** | **Catálogo con Clasificación Dewey y Tarjetas**| El sistema deberá organizar las obras bajo la Clasificación Decimal Dewey y asignar a cada copia un folio consecutivo único e irrepetible de tarjeta (`TARJ-XXXX`) (RN-08). |
| **RF-17** | **Visualización de Lector Actual** | La tabla del catálogo deberá exhibir claramente si la copia está disponible o la matrícula, nombre y fecha de devolución del alumno que la tiene prestada. |
| **RF-18** | **Búsqueda por Palabras Clave y Temas Sugeridos**| El sistema deberá permitir búsquedas libres por tags temáticos y proveer un menú con temas recomendados por la facultad (Geotecnia, Estructuras, Calidad, Incoterms, etc.). |
| **RF-19** | **Constancia Oficial de No Adeudo Titulación** | El sistema deberá auditar que el alumno no tenga adeudos ni préstamos activos y emitir la carta membretada para titulación (RN-10). |
| **RF-20** | **Arqueo y Corte de Caja por Turno** | El sistema deberá emitir el comprobante de corte de turno detallando folios cobrados, operador y monto total recaudado, exportable a archivo .txt. |

---

## 2.8. Matriz de Trazabilidad (Casos de Uso vs Requisitos Funcionales)

| Requisito Funcional | Casos de Uso Asociados |
|:---|:---|
| **RF-01** (Lectura Rápida y Semáforo Visual) | CU-01 Registrar Préstamo Express |
| **RF-02** (Plazo de 2 Días Hábiles) | CU-01 Registrar Préstamo, CU-04 Calcular Vencimiento Hábil |
| **RF-03** (Control de Cuota 3 y 5 Libros) | CU-02 Validar Reglas de Préstamo |
| **RF-04** (Restricción Consulta Interna / Sala) | CU-03 Verificar Consulta Interna |
| **RF-05** (Bloqueo Automático por Multas) | CU-02 Validar Reglas de Préstamo |
| **RF-06** (Prórrogas Solo con Matrícula) | CU-06 Aplicar Prórroga de Préstamo |
| **RF-07** (Límite Estricto de 2 Prórrogas) | CU-07 Validar Máximo 2 Prórrogas |
| **RF-08** (Deshacer Último Préstamo) | CU-05 Deshacer Último Préstamo |
| **RF-09** (Multa de $20/Día Hábil de Mora) | CU-08 Registrar Devolución, CU-09 Calcular Multa |
| **RF-10** (Regla de Cooldown de 1 Día) | CU-10 Activar Cooldown de Título, CU-02 Validar Reglas |
| **RF-11** (Estado del Ejemplar En Reparación) | CU-08 Registrar Devolución |
| **RF-12** (Caja y Cobro en Ventanilla) | CU-11 Cobrar Multa en Caja |
| **RF-13** (Condonación Exclusiva Jefatura) | CU-12 Condonar Multa |
| **RF-14** (Registro de Entrada a Biblioteca) | CU-13 Registrar Entrada y Cómputo |
| **RF-15** (Asignación de PC con Horas Límite) | CU-13 Registrar Entrada y Cómputo, CU-14 Finalizar Sesión |
| **RF-16** (Catálogo Dewey y Tarjetas Únicas) | CU-15 Consultar Catálogo Dewey |
| **RF-17** (Visualización de Lector Actual) | CU-15 Consultar Catálogo Dewey |
| **RF-18** (Palabras Clave y Recomendador) | CU-15 Consultar Catálogo Dewey |
| **RF-19** (Constancia de No Adeudo Titulación) | CU-16 Generar Carta de No Adeudo |
| **RF-20** (Arqueo y Corte de Turno en TXT) | CU-17 Emitir Corte de Caja de Turno |

---

## 2.9. Requisitos No Funcionales (RNF)

| ID | Atributo de Calidad | Especificación Técnica |
|:---|:---|:---|
| **RNF-01** | **Usabilidad Operativa** | La interfaz de ventanilla debe permitir procesar un préstamo mediante atajos de teclado (`ENTER` para procesar y `ESC` para limpiar) sin depender obligatoriamente del ratón. |
| **RNF-02** | **Rendimiento** | El tiempo de respuesta en la validación de semáforos, búsqueda por tarjeta Dewey y cálculo de fechas no debe exceder de 1 segundo. |
| **RNF-03** | **Disponibilidad** | Operación ininterrumpida de 7:00 a 20:00 hrs en los equipos de mostrador y recepción de la facultad. |
| **RNF-04** | **Confiabilidad e Integridad** | Toda transacción debe actualizar en tiempo real los contadores de copias disponibles, el estado de tarjetas y la cuota del lector. |
| **RNF-05** | **Seguridad por Roles** | Acceso diferenciado: solo la Jefa de Biblioteca puede condonar multas y emitir cartas de no adeudo oficiales. |
| **RNF-06** | **Portabilidad en Eclipse IDE** | Desarrollado en lenguaje Java estándar compatible con OpenJDK 21/24 y JavaFX SDK, importable de forma nativa en Eclipse. |
| **RNF-07** | **Mantenibilidad Arquitectónica**| Organización modular estricta bajo el patrón Modelo - Vista - Controlador (MVC), con interfaz declarativa en FXML y estilos CSS. |
| **RNF-08** | **Auditoría Financiera** | Todo ingreso en efectivo debe quedar registrado en un corte de turno foliado con fecha, hora e identificación del cajero. |

---

## 2.10. Criterios de Aceptación Detallados (Formato Gherkin: Dado - Cuando - Entonces)

```gherkin
Escenario: CA-01 Préstamo ordinario con regla de 2 días hábiles (Fin de semana no cuenta)
  Dado que un alumno solvente acude a ventanilla un día viernes
  Cuando el auxiliar escanea su matrícula y la tarjeta Dewey de un libro disponible
  Entonces el sistema autoriza el préstamo, fija la fecha de devolución para el siguiente martes y genera el comprobante en pantalla.

Escenario: CA-02 Solicitud de prórroga solo con matrícula (Sin libro físico)
  Dado que un estudiante acude a biblioteca sin el libro físico y proporciona su matrícula
  Cuando el operador consulta sus préstamos activos y presiona "Otorgar Prórroga"
  Entonces el sistema valida que tenga menos de 2 prórrogas, añade 2 días hábiles a la fecha límite y actualiza el contador a 1/2 o 2/2.

Escenario: CA-03 Bloqueo de tercera prórroga
  Dado que un préstamo ya cuenta con 2 prórrogas registradas (2 de 2)
  Cuando el alumno solicita una prórroga adicional
  Entonces el sistema bloquea la acción, emite una alerta indicando que se agotó el límite reglamentario y exige la devolución física del libro.

Escenario: CA-04 Bloqueo automático por morosidad ($20/día)
  Dado que un alumno mantiene un adeudo de multa pendiente de pago
  Cuando el operador escanea su matrícula en ventanilla
  Entonces la pantalla enciende el semáforo rojo, muestra el monto de la deuda y bloquea cualquier intento de préstamo.

Escenario: CA-05 Cálculo de multa por devolución tardía
  Dado que un alumno devuelve un ejemplar con 3 días hábiles de mora
  Cuando el auxiliar procesa la devolución en el sistema
  Entonces el sistema genera una multa automática de $60.00 pesos (3 días * $20.00) e inhabilita al alumno hasta que liquide en caja.

Escenario: CA-06 Regla de enfriamiento (Cooldown de 1 día hábil)
  Dado que un alumno devuelve un libro el día de hoy
  Cuando ese mismo alumno intenta volver a pedir en préstamo el mismo título el mismo día
  Entonces el sistema deniega el préstamo por regla de cooldown, requiriendo esperar al menos 1 día hábil.

Escenario: CA-07 Reversión inmediata con Deshacer Último
  Dado que el operador escaneó por error un libro equivocado
  Cuando presiona el botón "↩ Deshacer Último Préstamo"
  Entonces el sistema cancela el préstamo, regresa el ejemplar a Disponible y restituye la cuota del lector en un solo clic.

Escenario: CA-08 Asignación de computadora en centro de cómputo
  Dado que un estudiante ingresa a la biblioteca y solicita uso de equipo de cómputo
  Cuando el recepcionista captura su matrícula y asigna la PC-04 por 2 horas
  Entonces el sistema asienta la sesión activa, fija la hora límite de entrega y descuenta el equipo de la lista de disponibles.

Escenario: CA-09 Búsqueda en catálogo con Lector Actual y Temas
  Dado que un docente busca material sobre "Cimentaciones"
  Cuando teclea la palabra clave o selecciona el tema recomendado "Geotecnia y Suelos"
  Entonces el sistema lista las obras de Braja M. Das, su clasificación Dewey y el estado de cada copia indicando si está en estante o quién la tiene prestada.

Escenario: CA-10 Bloqueo de Carta de No Adeudo para Titulación
  Dado que un egresado solicita su Carta de No Adeudo pero debe un libro o una multa de $20
  Cuando se solicita generar la constancia en el módulo de lectores
  Entonces el sistema bloquea la expedición y emite reporte detallando los adeudos pendientes que impiden su titulación.
```

---

## 2.11. Diagrama UML de Casos de Uso (OMG 2.5.1)

```mermaid
flowchart LR
    subgraph Actores["Actores del Sistema"]
        direction TB
        A_Aux["Auxiliar de Mostrador (Mariana Rojas)"]
        A_Adm["Administrativo (Jesus Vázquez)"]
        A_Jef["Jefa de Biblioteca (Getsel Giadans)"]
        A_Coord["Coordinador de Carrera (Civil/Ind/Neg)"]
        A_Lec["Lector (Alumno / Docente)"]
        A_Vis["Visitante de Biblioteca"]
    end

    subgraph Sistema["Sistema Integral de Biblioteca (FIT - UAT)"]
        direction TB
        CU01(["CU-01 Registrar Préstamo con Tarjeta Dewey"])
        CU02(["CU-02 Validar Reglas de Préstamo"])
        CU03(["CU-03 Verificar Consulta Interna"])
        CU04(["CU-04 Calcular Vencimiento Hábil (2 Días)"])
        CU05(["CU-05 Deshacer Último Préstamo"])
        CU06(["CU-06 Aplicar Prórroga (Solo Matrícula)"])
        CU07(["CU-07 Validar Límite 2 Prórrogas"])
        CU08(["CU-08 Registrar Devolución"])
        CU09(["CU-09 Calcular Multa por Mora ($20/día)"])
        CU10(["CU-10 Activar Cooldown de 1 Día"])
        CU11(["CU-11 Cobrar Multa en Caja"])
        CU12(["CU-12 Condonar Multa (Jefatura)"])
        CU13(["CU-13 Registrar Entrada y Cómputo"])
        CU14(["CU-14 Finalizar Sesión Cómputo"])
        CU15(["CU-15 Consultar Catálogo Dewey y Temas"])
        CU16(["CU-16 Generar Carta de No Adeudo"])
        CU17(["CU-17 Emitir Corte de Caja de Turno"])
        CU18(["CU-18 Consultar Métricas CACEI"])
    end

    %% Asociaciones Actores
    A_Aux --> CU01
    A_Aux --> CU06
    A_Aux --> CU08
    A_Aux --> CU11
    A_Aux --> CU17

    A_Vis --> CU13
    A_Aux --> CU13
    A_Aux --> CU14

    A_Adm --> CU08
    A_Adm --> CU15

    A_Jef --> CU12
    A_Jef --> CU16
    A_Jef --> CU17
    A_Jef --> CU18

    A_Coord --> CU15
    A_Coord --> CU18

    A_Lec --> CU06
    A_Lec --> CU15
    A_Lec --> CU16

    %% Relaciones <<include>>
    CU01 -.->|"<<include>>"| CU02
    CU01 -.->|"<<include>>"| CU03
    CU01 -.->|"<<include>>"| CU04

    CU06 -.->|"<<include>>"| CU07
    CU06 -.->|"<<include>>"| CU04

    CU08 -.->|"<<include>>"| CU09
    CU08 -.->|"<<include>>"| CU10

    %% Relaciones <<extend>>
    CU05 -.->|"<<extend>>"| CU01
    CU14 -.->|"<<extend>>"| CU13
```

### Especificación en Lenguaje Textual PlantUML

```plantuml
@startuml
skinparam actorStyle awesome
left to right direction

actor "Auxiliar de Mostrador" as Aux
actor "Administrativo" as Adm
actor "Jefa de Biblioteca" as Jef
actor "Coordinador de Carrera" as Coord
actor "Lector / Alumno" as Lec
actor "Visitante" as Vis

rectangle "Sistema Integral de Biblioteca (FIT - UAT)" {
    usecase "CU-01 Registrar Préstamo con Tarjeta Dewey" as CU01
    usecase "CU-02 Validar Reglas de Préstamo" as CU02
    usecase "CU-03 Verificar Consulta Interna" as CU03
    usecase "CU-04 Calcular Vencimiento Hábil (2 Días)" as CU04
    usecase "CU-05 Deshacer Último Préstamo" as CU05
    usecase "CU-06 Aplicar Prórroga (Solo Matrícula)" as CU06
    usecase "CU-07 Validar Límite 2 Prórrogas" as CU07
    usecase "CU-08 Registrar Devolución" as CU08
    usecase "CU-09 Calcular Multa por Mora ($20/día)" as CU09
    usecase "CU-10 Activar Cooldown de 1 Día" as CU10
    usecase "CU-11 Cobrar Multa en Caja" as CU11
    usecase "CU-12 Condonar Multa" as CU12
    usecase "CU-13 Registrar Entrada y Cómputo" as CU13
    usecase "CU-14 Finalizar Sesión Cómputo" as CU14
    usecase "CU-15 Consultar Catálogo Dewey y Temas" as CU15
    usecase "CU-16 Generar Carta de No Adeudo" as CU16
    usecase "CU-17 Emitir Corte de Caja de Turno" as CU17
    usecase "CU-18 Consultar Métricas CACEI" as CU18

    CU01 ..> CU02 : <<include>>
    CU01 ..> CU03 : <<include>>
    CU01 ..> CU04 : <<include>>
    CU05 ..> CU01 : <<extend>>

    CU06 ..> CU07 : <<include>>
    CU06 ..> CU04 : <<include>>

    CU08 ..> CU09 : <<include>>
    CU08 ..> CU10 : <<include>>

    CU14 ..> CU13 : <<extend>>
}

Aux --> CU01
Aux --> CU06
Aux --> CU08
Aux --> CU11
Aux --> CU17
Aux --> CU13

Vis --> CU13

Adm --> CU08
Adm --> CU15

Jef --> CU12
Jef --> CU16
Jef --> CU17
Jef --> CU18

Coord --> CU15
Coord --> CU18

Lec --> CU06
Lec --> CU15
Lec --> CU16
@enduml
```

---

# PARTE III: VINCULACIÓN CON LA ARQUITECTURA DEL PROYECTO (PATRÓN MVC JAVAFX & FXML)

El prototipo funcional implementado en Eclipse IDE refleja con fidelidad cada uno de los requisitos del SRS:

```
src/fit/biblioteca/
├── modelo/                      <- [MODELO]
│   ├── Usuario.java             <- Control de cuota (RN-01), morosidad (RN-05) y semáforo visual (RF-01).
│   ├── Libro.java               <- Clasificación Dewey (RN-08), ISBN, palabras clave y recomendador (RF-18).
│   ├── Ejemplar.java            <- Tarjeta con folio único consecutivo TARJ-XXXX (RN-08) y Lector Actual (RF-17).
│   ├── Prestamo.java            <- Plazo base de 2 días hábiles (RN-02) y contador de hasta 2 prórrogas (RN-06).
│   ├── Multa.java               <- Tasa actualizada de $20.00 pesos por día hábil de mora (RN-04).
│   ├── RegistroAcceso.java      <- Entrada con matrícula para Sala o PC con horas autorizadas (RF-14, RF-15).
│   └── CorteCaja.java           <- Arqueo foliado y ticket de balance de turno (RF-20).
│
├── servicio/                    <- [LÓGICA DE NEGOCIO Y REGLAS]
│   ├── BibliotecaService.java   <- Implementa validación de 2 días hábiles, cooldown de 1 día, prórrogas y cortes.
│   └── ResultadoValidacion.java <- Objeto de veredicto con código de regla (RN-XX).
│
├── controlador/                 <- [CONTROLADOR]
│   └── MainController.java      <- Inyección FXML, bindings de tablas, listeners de búsqueda y eventos de teclado.
│
├── vista/                       <- [VISTA]
│   ├── MainView.fxml            <- Definición declarativa con las 7 pestañas operativas.
│   ├── styles.css               <- Hojas de estilo institucional UAT (tarjetas, semáforos verde/rojo).
│   └── MainApp.java             <- Lanzador a prueba de fallos multi-ruta para Eclipse IDE.
│
└── datos/
    └── DatosIniciales.java      <- Acervo precargado para Civil, Industrial, Negocios y casos de prueba.
```

---

## 3. Conclusión
El presente Documento de Especificación de Requisitos de Software (SRS) establece una correspondencia bidireccional y trazable entre las necesidades de los usuarios recopiladas en las entrevistas de la Facultad de Ingeniería y la solución tecnológica materializada en el prototipo **JavaFX MVC**. Se garantiza el cumplimiento de las normativas académicas, la equidad en el servicio bibliotecario y la solidez técnica requerida para la acreditación institucional.
