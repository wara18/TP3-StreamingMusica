# TP3 - Music Streaming Backend

Backend REST desarrollado en Java 17 + Spring Boot para la materia Programación 3 (UNLaR).

## Tecnologías

- Java 17
- Spring Boot 3.5
- Lombok
- Maven

## Estructura del proyecto

```
src/
└── main/java/Balbe/tp3MusicaStreaming/
    ├── models/
    │   ├── Cancion.java
    │   ├── Album.java
    │   ├── Artista.java
    │   ├── Productora.java
    │   └── GENERO.java
    ├── service/
    │   └── StreamingService.java
    ├── strategy/
    │   ├── EstrategiaRecomendacion.java
    │   ├── RecomendacionPorGenero.java
    │   ├── RecomendacionPorPopularidad.java
    │   └── RecomendacionDescubrimiento.java
    ├── controller/
    │   ├── CancionController.java
    │   ├── ArtistaController.java
    │   ├── AlbumController.java
    │   └── ProductoraController.java
    └── Tp3MusicaStreamingApplication.java
```

## Cómo ejecutar

```bash
git clone <repo>
cd tp3MusicaStreaming
mvn spring-boot:run
```

La aplicación levanta en `http://localhost:8080`. Los datos de prueba se cargan automáticamente al iniciar.

## Endpoints disponibles

### Canciones
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/canciones` | Lista todas las canciones |
| GET | `/api/canciones/{id}` | Busca canción por ID |
| GET | `/api/canciones/buscar?titulo=X&artista=Y` | Búsqueda filtrada |
| POST | `/api/canciones/{id}/reproducir` | Incrementa reproducciones |

### Artistas
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/artistas` | Lista todos los artistas |
| GET | `/api/artistas/{id}` | Busca artista por ID |
| GET | `/api/artistas/buscar?nombre=X` | Busca por nombre |

### Álbumes
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/albumes` | Lista todos los álbumes |
| GET | `/api/albumes/{id}` | Busca álbum por ID |
| GET | `/api/albumes/buscar?nombre=X` | Busca por nombre |
| GET | `/api/albumes/artista/{idArtista}` | Álbumes de un artista |

### Productoras
| Método | URL | Descripción |
|--------|-----|-------------|
| GET | `/api/productoras` | Lista todas las productoras |
| GET | `/api/productoras/{id}` | Busca productora por ID |
| GET | `/api/productoras/buscar?nombre=X` | Busca por nombre |

## Modelo de datos

```
Productora
  └── List<Artista>
  └── List<Album>
        └── List<Cancion>
                └── GENERO (ROCK, POP, JAZZ, ELECTRONICA, CLASICA)
```

## Funcionalidades principales

- **Filtrado compuesto**: por género, artista, rango de años y rating mínimo
- **Top 10**: canciones más reproducidas ordenadas por reproducciones
- **Promedio de duración**: agrupado por género
- **Artista más popular**: basado en reproducciones totales
- **Distribución por décadas**: cantidad de canciones por década
- **Playlist automática**: genera una lista que se ajusta a un tiempo dado (algoritmo recursivo)
- **Búsqueda binaria**: sobre lista ordenada por título
- **Concurrencia**: reproducciones con `AtomicInteger` para manejo thread-safe

## Patrón Strategy - Recomendaciones

| Estrategia | Criterio |
|------------|----------|
| `RecomendacionPorGenero` | Canciones del mismo género, ordenadas por rating |
| `RecomendacionPorPopularidad` | Top 5 más reproducidas |
| `RecomendacionDescubrimiento` | Canciones poco conocidas de género distinto, últimos 2 años |

## Complejidad algorítmica

| Algoritmo | Complejidad |
|-----------|-------------|
| Búsqueda binaria | O(log n) |
| Playlist automática (recursiva) | O(2ⁿ) peor caso |

## Colección Postman

Importar el archivo `TP3_COLECCION_DE_PRUEBAS.json` incluido en el repositorio.

## INTEGRANTES
-Martin Francisco - EISI1534 - ISI - 46.788.188
-Avila Wara - EISI1510 - ISI - 46.870.396
-Peralta Lautaro - EISI1589 - ISI - 46788963
-Nuñez Castelli Santiago - EISI1587 - ISI - 47242651

