@echo off
cd /d "%~dp0"
set M2=%USERPROFILE%\.m2\repository
set JFX=%M2%\org\openjfx\javafx-base\13\javafx-base-13-win.jar;%M2%\org\openjfx\javafx-controls\13\javafx-controls-13-win.jar;%M2%\org\openjfx\javafx-fxml\13\javafx-fxml-13-win.jar;%M2%\org\openjfx\javafx-graphics\13\javafx-graphics-13-win.jar
set UCAN=%M2%\net\sf\ucanaccess\ucanaccess\5.0.1\ucanaccess-5.0.1.jar;%M2%\com\healthmarketscience\jackcess\jackcess\3.0.1\jackcess-3.0.1.jar;%M2%\org\hsqldb\hsqldb\2.5.0\hsqldb-2.5.0.jar;%M2%\org\apache\commons\commons-lang3\3.8.1\commons-lang3-3.8.1.jar;%M2%\commons-logging\commons-logging\1.2\commons-logging-1.2.jar;%M2%\org\slf4j\slf4j-api\2.0.6\slf4j-api-2.0.6.jar

java --enable-native-access=javafx.graphics --module-path "%JFX%;%UCAN%;target\classes" -m Principal.SistemaBibliotecaFIT/Principal.SistemaBibliotecaFIT.Ejecutor
pause
