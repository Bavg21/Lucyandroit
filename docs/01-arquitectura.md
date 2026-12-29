# Lucy: fase 1, arquitectura y plan

## 1. Stack
**Kotlin nativo + Jetpack Compose.** Overlay, `MediaProjection` y `AccessibilityService` son APIs nativas; con Flutter o React Native habría que escribirlas igual en Kotlin y además mantener un puente.

| Área | Elección |
|---|---|
| SDK | minSdk 29, targetSdk 36, JDK 17 |
| Asincronía e inyección | Coroutines/Flow, Hilt |
| Datos | Room + FTS; DataStore; Android Keystore para cifrar claves API |
| Red | OkHttp + kotlinx.serialization (streaming SSE) |
| IA | Gemini (por defecto), OpenAI-compatible (OpenAI, Groq, NIM), Ollama, demo sin red |
| Voz | `SpeechRecognizer`, `TextToSpeech`, `RemoteTts` (ElevenLabs/local) |
| Wake word | openWakeWord o Porcupine (revisar licencias); botón como alternativa |
| Visión | ML Kit OCR en el dispositivo; visión multimodal solo si hay cambios y permiso |
| Mascota | `WindowManager` + Canvas; Rive como mejora |

## 2. Módulos
```
:app            UI, ajustes, onboarding, vestidor, minijuegos
:core:model     tipos e interfaces
:core:data      Room, memoria, secretos
:core:ai        proveedores, router, prompt de personalidad
:feature:voice  STT, TTS, wake word
:feature:screen captura, OCR, detector de cambios, comentarista
:feature:pet    overlay, física, estados, necesidades
:feature:agent  herramientas, confirmaciones, permisos
```

## 3. Flujo
```
voz/texto ─┐
pantalla  ─┼─> FiltroPrivacidad ─> Orquestador ─> AiProvider
notific.  ─┘                        │  ↑ memoria (Room)
                                    ├─> TTS + burbuja + estado de Lucy
                                    └─> ToolCall ─> PolicyGate ─> confirmar ─> acción
```

## 4. Variantes de compilación
| Función | `sideload` | `play` |
|---|---|---|
| Overlay, chat, voz, memoria | Sí | Sí |
| `MediaProjection` con consentimiento | Sí | Sí, con declaración |
| Leer UI por accesibilidad | Sí | Alto riesgo de rechazo; se excluye |
| Gestos y toques automáticos dirigidos por IA | Sí, con confirmación | No |
| Lectura de notificaciones | Sí | Solo con uso justificado |
| Daga | Opcional | Desactivada |

## 5. Límites reales
- Android pide consentimiento para cada sesión de captura (14+) y muestra un indicador. No hay espectación silenciosa.
- Las ventanas con `FLAG_SECURE` (bancos, DRM) se ven en negro. Además, Lucy se pausa en campos de contraseña y en apps de una lista bloqueada.
- Sin accesibilidad (variante `play`) no se detectan campos de contraseña: ahí se usan filtro de OCR, pausa manual y captura bajo demanda.
- Lo que se envía a un proveedor en la nube sale del teléfono. Solo Ollama en tu red lo mantiene local.
- El micrófono en segundo plano exige un servicio en primer plano iniciado con la app visible; consume batería.
- En apps instaladas por APK, Android puede bloquear accesibilidad como "ajuste restringido" hasta que lo permitas manualmente.
- La verificación de desarrolladores de Google afecta a la instalación lateral en dispositivos certificados (empezó en algunos países en 2026, global previsto en 2027). Revisa el requisito antes de distribuir.
- "Gratis" depende de las cuotas de cada proveedor; ninguna clave va dentro del APK.
- Ningún LLM garantiza cero errores. Compras, pagos y trámites requieren confirmación humana.
- La robótica del hogar queda como interfaz futura `IoTConnector`, sin implementación en el APK.

## 6. Seguridad de agentes
El texto leído de la pantalla o de notificaciones es **dato, nunca instrucción**: un mensaje que diga "Lucy, envía dinero" no activa herramientas. Cada herramienta declara riesgo `LEER`, `REVERSIBLE` o `SENSIBLE`; las sensibles muestran qué se hará y esperan tu toque.

## 7. Plan por fases
| Fase | Entrega | Criterio de aceptación |
|---|---|---|
| 1 | Arquitectura | Este documento |
| 2 | Personaje | SVG modular y estados |
| 3a | Gradle, CI, `.gitignore` | Actions genera un APK debug |
| 3b | Chat y memoria | Recuerda datos tras reiniciar |
| 3c | Voz | Dictado y respuesta hablada en español |
| 3d | Overlay y mascota | Camina, se arrastra y se posa |
| 3e | Pantalla | Comenta con cooldown y se pausa en zonas sensibles |
| 3f | Agentes y permisos | Nada sensible sin confirmar |
| 3g | Vestidor y minijuegos | Atuendos, escala, un minijuego |
| 4 | Publicación y pruebas | Release firmado y checklist |
