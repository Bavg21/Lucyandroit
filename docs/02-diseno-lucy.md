# Lucy: fase 2, diseño del personaje

Lucy es un personaje original, **adulta**, de proporciones chibi (cabeza ≈ 40 % de la altura). Serena y algo distante al principio; cercana según lo que aprende de ti. Comenta poco y con intención.

## Paleta
| Uso | Color |
|---|---|
| Cabello / sombra | `#D9DCE6` / `#A9AFC1` |
| Ojos | `#E0218A` |
| Piel / sombra | `#FBE3DA` / `#EBC3B8` |
| Vestido / canalé | `#17161C` / `#34323D` |
| Rojo geométrico | `#D7263D` |
| Contorno | `#24202B` |
| Daga | `#F08FB5`, `#C9CED8` |

## Capas (de atrás hacia delante)
`pelo-atras`, `piernas`, `vestido`, `brazos`, `cara`, `ojos-*`, `boca-*`, `cicatriz`, `flequillo`, `clip`, `acc-daga`.

La cicatriz cruza el ojo derecho de Lucy (izquierda de quien mira). El flequillo cae más largo hacia el otro lado para no taparla. La daga va oculta por defecto.

## Estados
| Estado | Ojos / boca | Movimiento |
|---|---|---|
| neutral | abiertos / recta | respiración 3 s, parpadeo cada 3–6 s |
| hablando | abiertos / abierta↔recta | boca a 8 Hz mientras suena el TTS |
| escuchando | abiertos / recta | cabeza inclinada 6° |
| espectando | abiertos / recta | mira hacia el centro de la pantalla |
| comentando | abiertos / abierta | pequeño rebote y burbuja |
| feliz | cerrados en arco / sonrisa | rebote suave |
| enfadada | ceño / mueca | sacudida corta |
| dormida | cerrados / recta | respiración 5 s, "z" |
| bailando | feliz / sonrisa | balanceo ±8° al ritmo |
| sentada | neutral | piernas giradas 70° en la cadera, sobre un borde |
| caminando | neutral | piernas alternas ±18°, espejo según dirección |
| teletransporte | neutral | escala X a 0, mover, volver (250 ms) |

Sentarse sobre un cuadro de texto concreto requiere leer sus límites por accesibilidad; en la variante `play` se sienta en los bordes de la pantalla.

## Necesidades estilo Tamagotchi
`energia`, `animo` y `afinidad` (0–100) cambian despacio y eligen el estado en reposo. Sin castigos ni mensajes que te presionen a volver.

## Exportación
- **PNG:** `rsvg-convert -w 600 lucy_base.svg -o neutral.png`; para otra expresión, cambia antes qué grupos tienen `display="none"`.
- **Rive:** importa el SVG, crea huesos para cabeza, coleta, brazos y piernas, y una máquina de estados con los nombres de la tabla.
- **Lottie:** pasa el SVG a After Effects y exporta con Bodymovin.
- **En la app:** Compose no carga SVG directamente; en la fase 3d las capas se traducen a `Path` de Canvas.
