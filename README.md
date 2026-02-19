# Spuštění projektu v IDE
Naklonujte si repozitář:

git clone https://github.com/Lnevrela/SDC.git

Otevřete projekt ve vašem IDE jako maven projekt a nastavte SDK na verzi 21+. 

Před spuštěním je potřeba nastavit argument, který obsahuje cestu k .xlsx souboru.

Projekt spustíte pomocí App.java třídy.

# Vytvoření jar souboru a jeho spuštění

V kořenové složce projektu spusťte:

mvn clean package

Toto vytvoří Prvocisla-1.0-SNAPSHOT.jar soubor ve složce target.

Tento soubor spusťte pomocí příkazu:

java -jar Prvocisla-1.0-SNAPSHOT.jar <cesta_k_souboru>
