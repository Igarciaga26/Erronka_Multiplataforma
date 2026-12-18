# Kripta

Kripta escape room esperientziak kudeatu eta jolasteko plataforma multiplataforma bat da. Hiru atal ditu: **C# zerbitzari zentral bat**, arduradunentzako **WPF mahaigaineko aplikazioa** eta jokalarientzako **Android aplikazioa**.

> Egileak: Igor Garcia eta Ander Enciso

## Helburua

Aplikazioaren funtzionalitate nagusiak garatzea, osagaiak integratzea eta segurtasun- eta konkurrentzia-arazoak konpontzea.

## Proiektuaren egitura

```
Erronka_Multiplataforma/
├── Programa/
│   ├── Zerbitzaria/    C# zerbitzaria (TCP, hariak)
│   ├── Bezeroa/        C# kontsola-bezeroa (konexio-proba)
│   └── Intefazea/      WPF mahaigaineko aplikazioa
├── Aplikazioa/         Android aplikazioa (Kotlin + Jetpack Compose)
├── Dokumentazioa/      Sprint 0 dokumentua (Kripta Sprint0.pdf)
├── MockUp/             Interfazeen zirriborroak
└── README.md
```

## Arkitektura

Zerbitzaria da sistemaren ardatza: WPF eta Android aplikazioek zerbitzarira konektatu behar dute edozein eragiketa egiteko (TCP/UDP socketak). Datuak Firebase Firestore datu-base ez-erlazionalean gordetzen dira.

```
[Android: Jokalaria / Gonbidatua] ──┐
                                    ├── TCP/UDP ──► [Zerbitzaria C#] ──► Firestore
[WPF: Admin] ───────────────────────┘
```

## Erabiltzaile motak

| Rola | Zer egin dezake |
|---|---|
| **Admin** | WPF aplikazioan partiden eta erabiltzaileen informazio guztia ikusi (iraupena, jokalari kopurua, historiala...). |
| **Jokalaria** | Saioa hasi, partidak sortu, kodea edo QR-a partekatu eta profil propioa izan. |
| **Gonbidatua** | Kode bidez eta izena aukeratuz partidetara batu, kontu barik. |

## Teknologiak

- **Zerbitzaria eta bezeroa:** C#, .NET 10, TCP socketak, hariak.
- **Mahaigaineko aplikazioa:** WPF (.NET 10).
- **Android:** Kotlin, Jetpack Compose, Material 3.
- **Datu-basea:** Firebase Firestore.

## Nola exekutatu

### Zerbitzaria eta bezeroa

```
dotnet run --project Programa/Zerbitzaria
dotnet run --project Programa/Bezeroa
```

Zerbitzaria `127.0.0.1:5000` helbidean entzuten du. Lehenengo zerbitzaria abiarazi, gero bezeroa.

### WPF aplikazioa (Windows)

```
dotnet run --project Programa/Intefazea
```

Visual Studio-n `Programa/Programa.slnx` ireki daiteke.

### Android aplikazioa

Android Studio-rekin `Aplikazioa/` karpeta ireki eta emulatzailean edo gailu batean exekutatu. Firebase konfigurazioa (`google-services.json`) dagoeneko proiektuan dago.

## Dokumentazioa

Sprint 0 dokumentua (sarrera, erabiltzaile motak, interfazeen zirriborroak eta arkitektura): [`Dokumentazioa/Kripta Sprint0.pdf`](Dokumentazioa/Kripta%20Sprint0.pdf).
