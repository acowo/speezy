# Speezy

## Prosjektbeskrivelse

Speezy er en musikkbibliotek-app som lar brukeren søke etter musikk via MusicBrainz sitt åpne API og lagre låter lokalt i et personlig bibliotek. Appen støtter innlogging med brukernavn, slik at hver bruker får sitt eget separate bibliotek som lagres i en fil på maskinen. Dette gjør at data bevares mellom økter uten behov for ekstern database.

Brukeren kan søke etter låter ved å filtrere på artist og/eller tittel, og resultatene vises i en liste der hver sang kan legges til eller fjernes fra biblioteket med ett klikk. Biblioteket er implementert med JavaFX ObservableList, som gjør at brukergrensesnittet oppdateres dynamisk når endringer skjer.

Appen tilbyr også grunnleggende funksjonalitet for sortering av biblioteket etter tittel eller artist, samt beregning av total avspillingstid for alle lagrede låter. I tillegg finnes lagremekanismen som gir brukeren kontroll over når endringer bevares.

## Diagram

[![](https://img.plantuml.biz/plantuml/svg/TLJ1Kjim4BthAtPoSWw4UwS6JA0G9ZGP7EYbbusyJJGLaf5aTzB_wArVrozXPKWdZiN5dj6-ztRVFjaNFg0BpRCM0cMm3XuzEI5gFbHIrMW257KzjIOugpMN3YltZLVoqg4olqjohPBKAuyEwb0iPoD07zyzq5oj7RhTFHhS7CcNrcocf7NlSB7c0LjSQveh7uJ8SoYlYuVfBNoPBxv1dWiHBS39MNzm-0Ha0ZaFdj39BRmqv7RVZTHA_lGmAhlJaUYJM6LeagNUD1v8MbSfi_5PfpOM8e6EaondJBfThPPmSxs2KxSdddUyV3APY8Wv-QZVNRdu2evyROsdT9U4uRYXpt6BPsBegx_8pbCejCwuIwE37uiZmA11GlCnsgoKhpNku5q8bEa6ULBqgukhkBe2jdCp36mVE8kynxBbFOVJVt__W9BMYFy01lSl3bEmgc8zy_pW98xgAGPB1jwXVwES9oY39N6JVOF4VWuCD7M5WK1pYGnVkzxi0zmiq7EM7Bh4bkOMAuPcjWxA6jHZy7oQmYSkGPm0v1RDXYgWbZ-23t9pz8CZspAXquIs2-o2JCM_XrS0)](https://editor.plantuml.com/uml/TLJ1Kjim4BthAtPoSWw4UwS6JA0G9ZGP7EYbbusyJJGLaf5aTzB_wArVrozXPKWdZiN5dj6-ztRVFjaNFg0BpRCM0cMm3XuzEI5gFbHIrMW257KzjIOugpMN3YltZLVoqg4olqjohPBKAuyEwb0iPoD07zyzq5oj7RhTFHhS7CcNrcocf7NlSB7c0LjSQveh7uJ8SoYlYuVfBNoPBxv1dWiHBS39MNzm-0Ha0ZaFdj39BRmqv7RVZTHA_lGmAhlJaUYJM6LeagNUD1v8MbSfi_5PfpOM8e6EaondJBfThPPmSxs2KxSdddUyV3APY8Wv-QZVNRdu2evyROsdT9U4uRYXpt6BPsBegx_8pbCejCwuIwE37uiZmA11GlCnsgoKhpNku5q8bEa6ULBqgukhkBe2jdCp36mVE8kynxBbFOVJVt__W9BMYFy01lSl3bEmgc8zy_pW98xgAGPB1jwXVwES9oY39N6JVOF4VWuCD7M5WK1pYGnVkzxi0zmiq7EM7Bh4bkOMAuPcjWxA6jHZy7oQmYSkGPm0v1RDXYgWbZ-23t9pz8CZspAXquIs2-o2JCM_XrS0)

## Spørsmål
1. Pensum i prosjektet

Flere deler av pensum er tydelig representert i koden. Først og fremst brukes innkapsling gjennom klasser som Song, LibraryManager og UserManager, hvor data holdes private og eksponeres via metoder. Dette sikrer kontrollert tilgang til tilstand og reduserer kobling mellom komponenter.

Videre brukes delegering aktivt. For eksempel delegerer AppController ansvar for søk til MusicBrainzService, og lagring til SaveLoad. Dette følger god praksis ved å holde controlleren relativt tynn og flytte ansvar til spesialiserte klasser.

Prosjektet bruker også observer pattern gjennom ObservableList i LibraryManager. Dette gjør at brukergrensesnittet automatisk oppdateres når biblioteket endres, uten eksplisitte kall til refresh. Dette er særlig synlig i koblingen mellom LibraryManager og ListView i JavaFX.

I tillegg er det brukt filhåndtering (Save/Load) for persistens, samt API-integrasjon via HTTP i MusicBrainzService, hvor JSON-responser parses med Gson. Dette viser anvendelse av eksterne biblioteker og serialisering/deserialisering, som også er en del av pensum.

Selv om arv ikke er sentralt i domenelogikken, brukes JavaFX sin klassehierarki indirekte gjennom ListCell i SongCell, som overstyrer updateItem() for å tilpasse UI-rendering.

2. Pensum som ikke er fullt utnyttet

Noen deler av pensum er ikke eksplisitt utnyttet i prosjektet. For eksempel kunne arv og polymorfisme vært brukt mer aktivt i domenemodellen, for eksempel ved å ha ulike typer media (Song, Podcast, LiveRecording) som arver fra en felles abstrakt klasse AudioItem.

Videre kunne interfaces vært brukt for å definere kontrakter som SearchService eller Persistable, noe som ville gjort systemet mer fleksibelt og testbart.

Et annet uutnyttet område er design patterns som Factory eller Strategy. For eksempel kunne søkelogikken i MusicBrainzService vært implementert som ulike strategier for forskjellige API-typer eller søkefilter.

3. MVC-prinsippet i koden

Prosjektet følger MVC-prinsippet delvis. Song, LibraryManager, User og SaveLoad fungerer som Model, hvor all data og forretningslogikk er samlet. AppController og LoginController fungerer som Controller, og håndterer brukerinput og koordinerer mellom modell og visning.

App.fxml og Login.fxml representerer View, som kun beskriver UI-struktur uten forretningslogikk. Dette gir en relativt god separasjon mellom lagene.

Likevel finnes det svakheter. For eksempel inneholder SongCell noe logikk for å endre modell (legge til/fjerne sanger fra biblioteket). Dette bryter noe med streng MVC, siden view-komponenten direkte manipulerer modellen. I en mer strikt arkitektur kunne denne logikken vært flyttet til controller eller en egen service.

I tillegg er AppController fortsatt relativt “tykk”, siden den håndterer både UI-logikk, feilhåndtering og koordinering mellom flere tjenester.

4. Testing og teststrategi

Testingen i prosjektet har fokusert på kjernefunksjonalitet i modellen, spesielt LibraryManager og Song. Dette inkluderer tester for å legge til og fjerne sanger, unngå duplikater, sortering og beregning av total varighet. Disse delene er valgt fordi de representerer forretningslogikk som er kritisk for applikasjonens korrekthet.

Videre er persistens testet gjennom SaveLoad, hvor vi verifiserer at data faktisk lagres og lastes korrekt fra fil. Dette er viktig fordi brukeren forventer at biblioteket er stabilt mellom økter.

UI-laget og API-integrasjon er i mindre grad testet automatisk. Dette skyldes at JavaFX og eksterne API-kall er vanskeligere å teste enhetlig uten mock-rammeverk. I stedet er disse delene testet manuelt gjennom bruk av applikasjonen.

Teststrategien har derfor prioritert deterministisk logikk i modellen fremfor UI og nettverkskall. Dette gir høy testdekning på de mest kritiske og stabile delene av systemet, samtidig som mer dynamiske komponenter håndteres gjennom integrasjonstesting.


## KI-bruk
Kunstig intelligens har vært brukt i prosjektet. Jeg har brukt ChatGPT og gitt tilgang til kodebasen for å forbedre kvaliteten og riktigheten på svarene jeg får. ChatGPT har ikke blitt brukt til å generere fullstendige kodesnutter, men heller for å feilsøke og spille inn til arkitekturrelaterte idéer, som MVC-adherence og hvordan de forskjellige managere skulle kontrollere hverandre og klassene. I hovedsak var bruken av KI tidsbesparende, og informasjonen som ligger ellers på nettet *hadde* vært tilstrekkelig, men det å ha en samtalepartner som har den fulle konteksten av kodebasen gir svar som kan påpeke ting man ikke tenker over med tunnelsynet av å jobbe alene. Jeg brukte kun ChatGPTs modeller, mest av praktiske hensyn, pluss at svarene er tilstrekkelige. Jeg har også brukt andre modeller tidligere, som f.eks. Googles Gemini, og erfart at til programmeringsrelaterte spørsmål fungerer ChatGPT bedre. Jeg har ikke enda eksperimentert med IDE-integrerte LLMer, dog det virker som det ville vært enda mer effektivt enn web-ChatGPT. 