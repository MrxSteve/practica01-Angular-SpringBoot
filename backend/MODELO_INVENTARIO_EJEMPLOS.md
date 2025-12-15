# 📦 MODELO DE INVENTARIO - GUÍA DE USO

## ✅ RESUMEN: TU SISTEMA **SÍ** SOPORTA TODOS LOS CASOS

Tu modelo actual con las mejoras implementadas es **profesional, escalable y robusto** para un inventario real.

---

## 🎯 EJEMPLO COMPLETO: "Leche de chocolate Sula"

### 1️⃣ **PRODUCTO BASE** (ProductoEntity)
```java
ProductoEntity producto = ProductoEntity.builder()
    .nombre("Leche de chocolate Sula")
    .descripcion("Deliciosa leche con chocolate de la marca Sula")
    .marca("Sula")
    .unidadBase(UnidadMedida.MILILITRO)
    .estado(true)
    .categoria(categoriaLacteos) // Relación con CategoriaEntity
    .build();
```

**Explicación:** El producto base representa el concepto genérico "Leche de chocolate Sula" sin especificar tamaño.

---

### 2️⃣ **PRESENTACIONES** (ProductoPresentacionEntity)

#### Presentación Pequeña (250ml) a $0.85
```java
ProductoPresentacionEntity presentacionPequena = ProductoPresentacionEntity.builder()
    .sku("LCH-SUL-250ML")
    .nombre("Leche Sula Chocolate 250ml")
    .descripcion("Presentación pequeña ideal para niños")
    .producto(producto)
    .cantidad(new BigDecimal("250"))
    .unidadMedida(UnidadMedida.MILILITRO)
    .precioCompra(new BigDecimal("0.60"))
    .precioVenta(new BigDecimal("0.85"))
    .stock(150)
    .stockMinimo(20)
    .stockMaximo(300)
    .codigoBarra("7501234567890")
    .peso(new BigDecimal("260")) // en gramos
    .ubicacionAlmacen("A-12-3")
    .estado(true)
    .build();
```

#### Presentación Mediana (600ml) a $1.55
```java
ProductoPresentacionEntity presentacionMediana = ProductoPresentacionEntity.builder()
    .sku("LCH-SUL-600ML")
    .nombre("Leche Sula Chocolate 600ml")
    .descripcion("Presentación mediana para toda la familia")
    .producto(producto)
    .cantidad(new BigDecimal("600"))
    .unidadMedida(UnidadMedida.MILILITRO)
    .precioCompra(new BigDecimal("1.10"))
    .precioVenta(new BigDecimal("1.55"))
    .stock(80)
    .stockMinimo(15)
    .stockMaximo(150)
    .codigoBarra("7501234567891")
    .peso(new BigDecimal("620"))
    .ubicacionAlmacen("A-12-4")
    .estado(true)
    .build();
```

#### Presentación Grande (1 Litro) a $2.50
```java
ProductoPresentacionEntity presentacionGrande = ProductoPresentacionEntity.builder()
    .sku("LCH-SUL-1LT")
    .nombre("Leche Sula Chocolate 1L")
    .descripcion("Presentación grande económica")
    .producto(producto)
    .cantidad(new BigDecimal("1"))
    .unidadMedida(UnidadMedida.LITRO)
    .precioCompra(new BigDecimal("1.80"))
    .precioVenta(new BigDecimal("2.50"))
    .stock(50)
    .stockMinimo(10)
    .stockMaximo(100)
    .codigoBarra("7501234567892")
    .peso(new BigDecimal("1050"))
    .ubicacionAlmacen("A-12-5")
    .estado(true)
    .build();
```

---

### 3️⃣ **PROMOCIONES** (PromocionEntity)

#### ✅ Caso: "2 medianas por $3"
```java
PromocionEntity promo2x3 = PromocionEntity.builder()
    .nombre("2x3 - Leche Sula Mediana")
    .descripcion("Compra 2 presentaciones medianas por solo $3")
    .tipoPromocion(TipoPromocion.CANTIDAD_PRECIO_FIJO)
    .presentacion(presentacionMediana)
    .cantidadMinima(2)
    .precioCombo(new BigDecimal("3.00"))
    .fechaInicio(LocalDateTime.now())
    .fechaFin(LocalDateTime.now().plusDays(30))
    .estado(true)
    .build();

// Ejemplo de cálculo:
// - 1 unidad: $1.55 (precio normal)
// - 2 unidades: $3.00 (precio promoción)
// - 3 unidades: $4.55 ($3.00 + $1.55)
// - 4 unidades: $6.00 (2 grupos de 2)
```

#### ✅ Caso: "3x2 - Lleva 3 paga 2"
```java
PromocionEntity promo3x2 = PromocionEntity.builder()
    .nombre("3x2 - Leche Sula Pequeña")
    .descripcion("Lleva 3 unidades y paga solo 2")
    .tipoPromocion(TipoPromocion.LLEVA_X_PAGA_Y)
    .presentacion(presentacionPequena)
    .cantidadLleva(3)
    .cantidadPaga(2)
    .fechaInicio(LocalDateTime.now())
    .fechaFin(LocalDateTime.now().plusDays(15))
    .estado(true)
    .build();

// Ejemplo de cálculo:
// - 3 unidades: $1.70 (paga 2 × $0.85)
// - 6 unidades: $3.40 (paga 4 × $0.85)
```

#### ✅ Caso: "20% OFF en todas las presentaciones"
```java
PromocionEntity promoDescuento = PromocionEntity.builder()
    .nombre("20% OFF - Leche Sula")
    .descripcion("Descuento del 20% en todas las presentaciones")
    .tipoPromocion(TipoPromocion.DESCUENTO_PORCENTUAL)
    .presentacion(presentacionGrande)
    .porcentajeDescuento(new BigDecimal("20.00"))
    .fechaInicio(LocalDateTime.now())
    .fechaFin(LocalDateTime.now().plusDays(7))
    .estado(true)
    .build();

// Ejemplo de cálculo:
// - Precio normal 1L: $2.50
// - Con 20% OFF: $2.00
```

#### ✅ Caso: "Compra 6+ unidades a $0.70 c/u"
```java
PromocionEntity promoEscalonada = PromocionEntity.builder()
    .nombre("Precio por Mayor - 6+ unidades")
    .descripcion("Compra 6 o más unidades pequeñas a solo $0.70 c/u")
    .tipoPromocion(TipoPromocion.PRECIO_ESCALONADO)
    .presentacion(presentacionPequena)
    .cantidadEscalonMinima(6)
    .precioUnitarioEscalon(new BigDecimal("0.70"))
    .estado(true)
    .build();

// Ejemplo de cálculo:
// - 5 unidades: $4.25 (5 × $0.85 precio normal)
// - 6 unidades: $4.20 (6 × $0.70 precio escalón)
// - 12 unidades: $8.40 (12 × $0.70 precio escalón)
```

---

## 📊 ESTRUCTURA COMPLETA DEL MODELO

```
📦 CATEGORÍA (CategoriaEntity)
└── "Lácteos"
    └── 📦 PRODUCTO BASE (ProductoEntity)
        └── "Leche de chocolate Sula"
            ├── 🖼️ IMÁGENES (ImagenEntity)
            │   ├── imagen-principal.jpg (principal=true)
            │   ├── imagen-2.jpg
            │   └── imagen-3.jpg
            │
            └── 📋 PRESENTACIONES (ProductoPresentacionEntity)
                ├── SKU: LCH-SUL-250ML (250ml - $0.85)
                │   └── 🎁 Promoción: 3x2
                │
                ├── SKU: LCH-SUL-600ML (600ml - $1.55)
                │   └── 🎁 Promoción: 2x3
                │
                └── SKU: LCH-SUL-1LT (1L - $2.50)
                    └── 🎁 Promoción: 20% OFF
```

---

## 🔧 CAMPOS CLAVE AGREGADOS

### En ProductoPresentacionEntity:
✅ **sku**: Código único (ej: "LCH-SUL-250ML")
✅ **cantidad + unidadMedida**: Define el tamaño (250ml, 600ml, 1L)
✅ **precioCompra**: Costo de adquisición
✅ **precioVenta**: Precio de venta al público
✅ **stock, stockMinimo, stockMaximo**: Control de inventario
✅ **codigoBarra**: Para escaneo en punto de venta
✅ **peso**: Para cálculos de envío
✅ **ubicacionAlmacen**: Localización física ("A-12-3")
✅ **createdAt, updatedAt**: Auditoría

### En PromocionEntity:
✅ **tipoPromocion**: CANTIDAD_PRECIO_FIJO, LLEVA_X_PAGA_Y, etc.
✅ **Campos específicos por tipo**: cantidadMinima, precioCombo, etc.
✅ **fechaInicio, fechaFin**: Vigencia de la promoción
✅ **Método calcularPrecioConPromocion()**: Lógica de negocio incluida

---

## 🎯 MÉTODOS ÚTILES AGREGADOS

### ProductoPresentacionEntity:
```java
// Verifica si necesita reposición
boolean necesitaReposicion = presentacion.requiereReposicion();

// Calcula margen de ganancia
BigDecimal margen = presentacion.calcularMargenGanancia(); // ej: 41.67%
```

### PromocionEntity:
```java
// Verifica si la promoción está vigente
boolean activa = promocion.isVigente();

// Calcula precio final con promoción
BigDecimal precioFinal = promocion.calcularPrecioConPromocion(2, new BigDecimal("1.55"));
```

### ProductoEntity:
```java
// Verifica si tiene stock disponible en alguna presentación
boolean hayStock = producto.tieneStockDisponible();

// Cuenta presentaciones activas
long totalActivas = producto.contarPresentacionesActivas();
```

---

## ✅ CASOS DE USO SOPORTADOS

| Caso | Soportado | Implementación |
|------|-----------|----------------|
| ✅ Vender 1 presentación pequeña a $0.85 | **SÍ** | `precioVenta` en ProductoPresentacionEntity |
| ✅ Vender 1 presentación mediana a $1.55 | **SÍ** | `precioVenta` en ProductoPresentacionEntity |
| ✅ Vender 2 medianas por $3 | **SÍ** | PromocionEntity con CANTIDAD_PRECIO_FIJO |
| ✅ Promoción 3x2 | **SÍ** | PromocionEntity con LLEVA_X_PAGA_Y |
| ✅ Descuentos porcentuales | **SÍ** | PromocionEntity con DESCUENTO_PORCENTUAL |
| ✅ Precios escalonados | **SÍ** | PromocionEntity con PRECIO_ESCALONADO |
| ✅ Control de stock por presentación | **SÍ** | `stock`, `stockMinimo`, `stockMaximo` |
| ✅ Alertas de reposición | **SÍ** | Método `requiereReposicion()` |
| ✅ Múltiples imágenes por producto | **SÍ** | ImagenEntity con campo `orden` |
| ✅ Código de barras | **SÍ** | `codigoBarra` con índice para búsqueda rápida |
| ✅ Auditoría completa | **SÍ** | `createdAt`, `updatedAt` en todas las entidades |

---

## 🚀 VENTAJAS DEL MODELO MEJORADO

1. **Escalable**: Soporta múltiples presentaciones y promociones por producto
2. **Profesional**: Incluye campos estándar de inventario (SKU, stock mínimo/máximo, ubicación)
3. **Flexible**: 5 tipos diferentes de promociones
4. **Optimizado**: Índices en campos críticos para búsquedas rápidas
5. **Auditable**: Timestamps en todas las entidades
6. **Lógica de negocio**: Métodos auxiliares para cálculos comunes
7. **Preparado para Angular**: Estructura clara para consumo desde frontend

---

## 📝 NOTAS IMPORTANTES

1. **El campo `cantidad` reemplaza a `cantidadEnUnidadBase`**: Ahora es más intuitivo. Si es "250ml", pones `cantidad=250` y `unidadMedida=MILILITRO`.

2. **SKU es obligatorio y único**: Cada presentación debe tener su código único para identificarla.

3. **Las promociones se aplican a PRESENTACIONES**, no a productos base. Esto te da máxima flexibilidad.

4. **Stock se controla por presentación**: Cada SKU tiene su propio inventario independiente.

5. **Los métodos de cálculo en PromocionEntity** incluyen la lógica completa para aplicar cada tipo de promoción.

---

## 🎉 CONCLUSIÓN

**Tu modelo está listo para un inventario profesional y escalable.** Todos los casos que mencionaste están cubiertos y el sistema puede crecer sin problemas. Solo necesitas implementar los servicios y controladores para consumirlo desde Angular.

