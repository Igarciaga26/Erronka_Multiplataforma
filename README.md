# Kripta

Kripta escape room esperientziak kudeatu eta jolasteko plataforma multiplataforma bat da. WPF bidez garatutako mahaigaineko aplikazioaren bidez, arduradunek escape room-ak sortu eta partidak denbora errealean kontrolatu ahal izango dituzte. Android aplikazioaren bidez, jokalariek partidak sortu, enigmak eta puzzleak ebatzi eta pistak jasoko dituzte.

Bi aplikazioen arteko komunikazioa C#-n garatutako **zerbitzari zentral** baten bidez egingo da, socketak erabiliz.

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
├── MockUp/             Interfazeen zirriborroak eta pantaila-argazkiak
└── README.md
```

## Erabiltzaile motak

Hiru erabiltzaile mota nagusi daude: admin, jokalaria eta gonbidatua.

| Rola | Zer egin dezake |
|---|---|
| **Admin** | Kudeaketa-atalean partiden eta erabiltzaileen informazio guztia kontsultatu. Partidei dagokienez, iraupena eta jokalari kopurua ikus ditzake, besteak beste. Erabiltzaileen kasuan, partida-historiala, erabiltzaile-izena eta pasahitza bezalako datuak ditu eskuragarri. |
| **Gonbidatua** | Bakarrik jokatzeko, kode bidez eta izena aukeratuz partidetara batu. |
| **Jokalaria** | Gonbidatuaren funtzio berberak ditu, baina saioa hasita partidak sor ditzake, QR kodea edo kode normala beste jokalariei pasa eta profil-atal propioa du. |

## Interfazeen zirriborroak

Bi aplikazio desberdin garatuko dira: bat mahaigaineko gailuentzat (administratzaileentzat erreserbatua) eta bestea gailu mugikorrentzat. Orri nagusietarako prototipoaren diseinu berberak mantendu dira, kolore eta estiloa gehituta.

### Mahaigaineko aplikazioa (WPF)

- **Partidak kudeatzeko leihoa:** kodea sartu ondoren partidaren informazioa jasotzen da eta denbora errealean gertatzen dena kontsolara iristen da. Erabiltzaileen zerrenda ere badago, haien izenak ikusteko.
- **Historikoa ikusteko leihoa:** erabiltzaile baten gainean klik eginda, haren historikoa eskuinean agertzen da. Bilatzaileak erabiltzaileak aurkitzea errazten du.
- **Saioa hasteko orria:** erregistro botoi bat dauka erregistro orrira joateko; handik aplikazioaren orri nagusira joan daiteke. Erabiltzaileen informazioa datu-basetik egiaztatzen da. Zerbitzaria integratzen denean, saioa hastea zerbitzaritik pasa beharko da.

### Mugikorreko aplikazioa (Android)

- **Leiho nagusia (1):** hiru gauza egiteko balio du: saioa hasi, kontua sortu eta konturik gabe jolastu.
- **Saioa hasi ondoren (2):** partida sortzeko eta partidetara sartzeko balio du.
- **Gonbidatu gisa (3):** partidetara sartzea bakarrik ahalbidetzen da.
- **Profil leihoa (4):** erabiltzailearen datuak ikusteko.
- **Partida sortzeko leihoa (5):** partida sortzean aukera desberdinak editatzeko.
- **Partida leihoa (6):** partida hasteko itxaroten den leihoa.

Hasiera-pantailan logoa dago goialdean eta, behealdean, saioa hasteko edo erregistratzeko aukerak. Erabiltzaileen datuak Firebase-ko datu-base batean gordetzen dira. Saioa hasi ondoren profilaren atalera sartzen da, non erabiltzaile bakoitzaren irudia eta izena agertzen diren. Horren azpian hiru aukera daude: partida-historia ikustea, profilaren datuak aldatzea eta aplikaziotik saioa ixtea.

<p align="center">
  <img src="MockUp/Pantaila-argazkia%202026-12-21%20094512.png" alt="Android aplikazioaren pantaila (1)" width="280">
  <img src="MockUp/Pantaila-argazkia%202026-12-21%20094550.png" alt="Android aplikazioaren pantaila (2)" width="280">
</p>

## Arkitektura

Proiektuaren ardatz nagusia zerbitzaria da, sistema osoaren kudeaketaz arduratuko baita. Edozein eragiketa egiteko, erabiltzaile mota guztiek zerbitzarira konektatuta egon beharko dute. Konexio horiek TCP/UDP protokoloen bidez gauzatuko dira. Datuen kudeaketarako Firebase Firestore datu-base ez-erlazionala erabiltzen da: zerbitzariak eskaerak bidaliko dizkio datu-baseari, eta honek beharrezko informazioa itzuliko dio.

```
[Android: Jokalaria / Gonbidatua] ──┐
                                    ├── TCP/UDP ──► [Zerbitzaria C#] ──► Firestore
[WPF: Admin] ───────────────────────┘
```

### Oraingo egoera

Oraingoz zerbitzari-bezero konexioa bakarrik dago osatuta. Aurrerago zerbitzaria datu-basera konektatuko da eta bezeroak aplikaziora zerbitzariaren bitartez sartuko dira.

Zerbitzari-bezero konexioa TCP bidez gertatzen da: zerbitzariak entzuten du eta bezeroak honi konektatzen dira. Bezero bakoitzerako zerbitzariak hari bat sortzen du; hari horrek bezeroaren helbidea kontsolan idazten du, "konektatua" mezua bezeroari bidaltzen dio eta konexioa ixten du.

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

Sprint 1 dokumentua (sarrera, erabiltzaile motak, interfazeen zirriborroak eta arkitektura): [`Dokumentazioa/Kripta Sprint1.pdf`](Dokumentazioa/Kripta%20Sprint1.pdf).
